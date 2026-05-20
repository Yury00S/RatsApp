package com.apxnord.ratsapp.data.local.entity

import com.apxnord.ratsapp.domain.model.Medication
import kotlin.String

fun MedicationEntity.toDomainModel(): Medication {
    return Medication(
        id = this.id,
        name = this.name,
        activeIngredient = this.activeIngredient,
        activeIngredientMg = this.activeIngredientMg,
        dosePer100g = this.dosePer100g,
        dosePerKg = this.dosePerKg,
        unit = this.unit,
        notes = this.notes,
        category = this.category,
        form = this.form
    )
}

fun Medication.toEntity(): MedicationEntity {
    return MedicationEntity(
        id = this.id,
        name = this.name,
        activeIngredient = this.activeIngredient,
        activeIngredientMg = this.activeIngredientMg,
        dosePer100g = this.dosePer100g,
        dosePerKg = this.dosePerKg,
        unit = this.unit,
        notes = this.notes,
        category = this.category,
        form = this.form
    )
}