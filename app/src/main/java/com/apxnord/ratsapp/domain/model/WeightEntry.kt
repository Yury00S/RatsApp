package com.apxnord.ratsapp.domain.model

data class WeightEntry(
    val id: Int,
    val ratId: Int,
    val date: Long,
    val weight: Float,
    val notes: String?
)
