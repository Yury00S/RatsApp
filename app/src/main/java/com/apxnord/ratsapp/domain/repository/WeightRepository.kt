package com.apxnord.ratsapp.domain.repository

import com.apxnord.ratsapp.domain.model.WeightEntry
import kotlinx.coroutines.flow.Flow

interface WeightRepository {
    fun getWeightHistory(ratId: Int): Flow<List<WeightEntry>>
    suspend fun addWeightEntry(entry: WeightEntry): Long
    suspend fun deleteWeightEntry(entry: WeightEntry)
    suspend fun deleteAllForRat(ratId: Int)
}