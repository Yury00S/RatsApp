package com.apxnord.ratsapp.data.local.entity

import com.apxnord.ratsapp.domain.model.WeightEntry

fun WeightEntryEntity.toDomainModel(): WeightEntry {
    return WeightEntry(
        id = this.id,
        ratId = this.ratId,
        date = this.date,
        weight = this.weight,
        notes = this.notes
    )
}

fun WeightEntry.toEntity(): WeightEntryEntity {
    return WeightEntryEntity(
        id = this.id,
        ratId = this.ratId,
        date = this.date,
        weight = this.weight,
        notes = this.notes
    )
}