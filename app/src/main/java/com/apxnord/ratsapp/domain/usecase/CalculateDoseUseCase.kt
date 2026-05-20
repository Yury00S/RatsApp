package com.apxnord.ratsapp.domain.usecase

import com.apxnord.ratsapp.domain.model.Medication
import javax.inject.Inject
import kotlin.math.abs
import kotlin.math.roundToInt

class CalculateDoseUseCase @Inject constructor() {

    /**
     * Рассчитывает дозу лекарства для питомца
     * @param petWeightGrams Вес питомца в граммах
     * @param medication Лекарство с параметрами дозировки
     * @return Результат расчёта с удобной строкой для отображения
     */
    operator fun invoke(petWeightGrams: Float, medication: Medication): DoseCalculationResult {
        // 1. Рассчитываем необходимую массу действующего вещества (мг)
        val requiredActiveMg = if (medication.dosePerKg != null) {
            // Если есть доза на кг: (вес в кг) * (доза на кг)
            (petWeightGrams / 1000f) * medication.dosePerKg
        } else {
            // Иначе используем дозу на 100г: (вес / 100) * (доза на 100г)
            (petWeightGrams / 100f) * medication.dosePer100g
        }

        // 2. Рассчитываем количество единиц лекарства (таблеток/мл)
        val unitsNeeded = requiredActiveMg / medication.activeIngredientMg

        // 3. Форматируем результат в удобную строку
        val displayText = formatDose(unitsNeeded, medication.unit)

        return DoseCalculationResult(
            medicationName = medication.name,
            petWeight = petWeightGrams,
            requiredActiveMg = requiredActiveMg,
            unitsNeeded = unitsNeeded,
            unit = medication.unit,
            displayText = displayText,
            notes = medication.notes
        )
    }

    /**
     * Форматирует число в удобную строку: дробь, десятичная или целое
     */
    private fun formatDose(value: Float, unit: String): String {
        return when {
            value < 0.01f -> "< 0.01 $unit"  // Очень малая доза
            value >= 10f -> "%.1f $unit".format(value)  // Крупная доза
            value >= 1f -> {
                // Проверяем, можно ли представить как простую дробь
                val fraction = toSimpleFraction(value)
                if (fraction != null) "$fraction $unit" else "%.2f $unit".format(value)
            }
            else -> {
                // Малые дозы: пробуем представить как 1/N
                val denominator = (1f / value).roundToInt()
                if (denominator <= 100 && abs(1f / denominator - value) < 0.01f) {
                    "1/$denominator $unit"
                } else {
                    "%.3f $unit".format(value)
                }
            }
        }
    }

    /**
     * Пытается представить десятичную дробь как простую (1/2, 1/4, 3/4 и т.д.)
     */
    private fun toSimpleFraction(value: Float): String? {
        val commonFractions = listOf(
            0.25f to "1/4", 0.33f to "1/3", 0.5f to "1/2",
            0.66f to "2/3", 0.75f to "3/4", 0.125f to "1/8"
        )
        for ((decimal, fraction) in commonFractions) {
            if (abs(value - decimal) < 0.02f) return fraction
        }
        return null
    }
}

/**
 * Результат расчёта дозы
 */
data class DoseCalculationResult(
    val medicationName: String,
    val petWeight: Float,
    val requiredActiveMg: Float,  // Сколько мг действующего вещества нужно
    val unitsNeeded: Float,  // Сколько таблеток/мл нужно
    val unit: String,  // Единица измерения
    val displayText: String,  // Удобная строка для UI: "1/20 таб."
    val notes: String?  // Дополнительные заметки
)