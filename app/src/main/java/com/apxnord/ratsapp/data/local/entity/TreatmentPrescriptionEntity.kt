package com.apxnord.ratsapp.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "treatment_prescriptions",
    foreignKeys = [
        ForeignKey(
            entity = RatEntity::class,
            parentColumns = ["id"],
            childColumns = ["ratId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = MedicationEntity::class,
            parentColumns = ["id"],
            childColumns = ["medicationId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("ratId"), Index("medicationId"), Index("endDate")]
)
data class TreatmentPrescriptionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val ratId: Int,
    val medicationId: Int,
    val medicationName: String,
    val startDate: Long,  // timestamp начала лечения
    val endDate: Long,  // timestamp окончания
    val dosage: String,  // Рассчитанная доза: "1/25 таб.", "0.2 мл"
    val dosageNote: String? = null,  // Доп. заметка: "2 раза в день"
    val notes: String? = null,  // Общие заметки
    val isActive: Boolean = true,  // Активно ли назначение (можно вручную остановить)
    val completed: Boolean = false  // Автоматически: прошло ли endDate
)