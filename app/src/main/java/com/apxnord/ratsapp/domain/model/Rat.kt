package com.apxnord.ratsapp.domain.model

data class Rat(
    val id: Int,
    val name: String,
    val birthDate: Long,
    val weight: Float,
    val color: String,
    val description: String,
    val photoUri: String?
)