// файл: data/local/entity/TreatmentPrescriptionMappers.kt

package com.apxnord.ratsapp.data.local.entity

import com.apxnord.ratsapp.domain.model.TreatmentPrescription

fun TreatmentPrescriptionEntity.toDomainModel(): TreatmentPrescription {
    return TreatmentPrescription(
        id = this.id,
        ratId = this.ratId,
        medicationId = this.medicationId,
        medicationName = "",  // ⚠️ Нужно загрузить из MedicationEntity через JOIN или отдельным запросом
        startDate = this.startDate,
        endDate = this.endDate,
        dosage = this.dosage,
        dosageNote = this.dosageNote,
        notes = this.notes,
        isActive = this.isActive,
        completed = this.completed
    )
}

fun TreatmentPrescription.toEntity(): TreatmentPrescriptionEntity {
    return TreatmentPrescriptionEntity(
        id = this.id,
        ratId = this.ratId,
        medicationId = this.medicationId,
        medicationName = this.medicationName,
        startDate = this.startDate,
        endDate = this.endDate,
        dosage = this.dosage,
        dosageNote = this.dosageNote,
        notes = this.notes,
        isActive = this.isActive,
        completed = this.completed
    )
}