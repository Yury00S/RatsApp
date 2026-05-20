package com.apxnord.ratsapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "medications")
data class MedicationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val activeIngredient: String,
    val activeIngredientMg: Float,
    val dosePer100g: Float,
    val dosePerKg: Float? = null,
    val unit: String = "таб.",
    val notes: String? = null,
    val category: String,
    val form: String
)
