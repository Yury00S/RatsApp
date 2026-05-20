// файл: domain/usecase/CalculateDosageForFormUseCase.kt

package com.apxnord.ratsapp.domain.usecase

import com.apxnord.ratsapp.domain.model.Medication
import com.apxnord.ratsapp.domain.model.MedicationForm
import javax.inject.Inject
import kotlin.math.abs
import kotlin.math.roundToInt

class CalculateDosageForFormUseCase @Inject constructor() {

    data class DosageResult(
        val displayText: String,  // "1/25 таб.", "0.2 мл"
        val rawValue: Float,  // 0.04 для "1/25", 0.2 для "0.2 мл"
        val unit: String,  // "таб.", "мл"
        val note: String? = null  // "2 раза в день"
    )

    operator fun invoke(petWeightGrams: Float, medication: Medication): DosageResult {
        // 1. Рассчитываем необходимую массу действующего вещества
        val requiredActiveMg = if (medication.dosePerKg != null) {
            (petWeightGrams / 1000f) * medication.dosePerKg
        } else {
            (petWeightGrams / 100f) * medication.dosePer100g
        }

        // 2. Определяем форму и считаем дозу
        return when (medication.form) {
            MedicationForm.TABLET.name -> {
                // Таблетка: сколько частей таблетки нужно
                val tabletsNeeded = requiredActiveMg / medication.activeIngredientMg
                val displayText = formatFraction(tabletsNeeded, "таб.")
                DosageResult(displayText, tabletsNeeded, "таб.")
            }
            MedicationForm.SUSPENSION.name, MedicationForm.DROP.name -> {
                // Суспензия/капли: если dosePer100g — это мл на 100г
                val mlNeeded = if (medication.dosePer100g > 0 && medication.unit == "мл") {
                    (petWeightGrams / 100f) * medication.dosePer100g
                } else {
                    // Иначе: мг / (мг/мл) = мл
                    requiredActiveMg / medication.activeIngredientMg
                }
                DosageResult("%.2f мл".format(mlNeeded).replace(".00", ""), mlNeeded, "мл")
            }
            MedicationForm.INJECTION.name -> {
                // Инъекция: аналогично суспензии
                val mlNeeded = requiredActiveMg / medication.activeIngredientMg
                DosageResult("%.2f мл".format(mlNeeded).replace(".00", ""), mlNeeded, "мл")
            }
            else -> {
                // По умолчанию: показываем мг
                DosageResult("${requiredActiveMg.toInt()} мг", requiredActiveMg, "мг")
            }
        }
    }

    // Форматирует дробь: 0.5 → "1/2", 0.25 → "1/4", 0.04 → "1/25"
    private fun formatFraction(value: Float, unit: String): String {
        return when {
            value >= 1f -> "%.1f $unit".format(value).replace(".0", "")
            value >= 0.1f -> {
                // Пробуем представить как 1/N
                val denominator = (1f / value).roundToInt()
                if (denominator <= 100 && abs(1f / denominator - value) < 0.02f) {
                    "1/$denominator $unit"
                } else {
                    "%.2f $unit".format(value).replace(".00", "")
                }
            }
            else -> {
                // Очень малые доли
                val denominator = (1f / value).roundToInt()
                "1/$denominator $unit"
            }
        }
    }
}