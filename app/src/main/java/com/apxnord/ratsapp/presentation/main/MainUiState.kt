package com.apxnord.ratsapp.presentation.main

import com.apxnord.ratsapp.domain.model.Rat

data class MainUiState(
    val totalRats: Int = 0,
    val sumWeight: Float = 0f,
    val nextBirthday: NextBirthdayInfo? = null,
    val rats: List<Rat> = emptyList(),
    val isLoading: Boolean = true
)

data class NextBirthdayInfo(
    val ratName: String,
    val daysUntil: Int,
    val age: Int
)