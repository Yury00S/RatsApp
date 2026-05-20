package com.apxnord.ratsapp.domain.model

data class Medication(
    val id: Int,
    val name: String,
    val activeIngredient: String,
    val activeIngredientMg: Float,  // мг в одной единице
    val dosePer100g: Float,  // мг на 100г веса
    val dosePerKg: Float? = null,  // мг на 1кг (опционально)
    val unit: String = "таб.",
    val notes: String? = null,
    val category: String,
    val form: String
)
