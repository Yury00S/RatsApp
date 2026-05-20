// файл: domain/model/TreatmentPrescription.kt

package com.apxnord.ratsapp.domain.model

data class TreatmentPrescription(
    val id: Int,
    val ratId: Int,
    val medicationId: Int,
    val medicationName: String,  // Денормализовано для удобства отображения
    val startDate: Long,  // timestamp начала лечения
    val endDate: Long,  // timestamp окончания
    val dosage: String,  // Рассчитанная доза: "1/25 таб.", "0.2 мл"
    val dosageNote: String? = null,  // Доп. заметка: "2 раза в день"
    val notes: String? = null,  // Общие заметки
    val isActive: Boolean = true,  // Активно ли назначение
    val completed: Boolean = false  // Завершено ли (по дате или вручную)
) {
    // ✅ Helper: активно ли лечение сейчас
    fun isCurrentlyActive(): Boolean {
        val now = System.currentTimeMillis()
        return isActive && !completed && now >= startDate && now <= endDate
    }

    // ✅ Helper: просрочено ли лечение
    fun isOverdue(): Boolean {
        return isActive && !completed && System.currentTimeMillis() > endDate
    }

    // ✅ Helper: дней осталось до конца лечения
    fun daysRemaining(): Int {
        val now = System.currentTimeMillis()
        val diff = endDate - now
        return if (diff > 0) (diff / (1000 * 60 * 60 * 24)).toInt() else 0
    }
}