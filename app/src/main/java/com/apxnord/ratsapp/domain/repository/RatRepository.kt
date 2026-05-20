package com.apxnord.ratsapp.domain.repository

import com.apxnord.ratsapp.domain.model.Rat
import kotlinx.coroutines.flow.Flow

interface RatRepository {
    val allRats: Flow<List<Rat>>
    suspend fun getRatById(id: Int): Rat?
    suspend fun insertRat(rat: Rat)
    suspend fun updateRat(rat: Rat)
    suspend fun deleteRat(rat: Rat)
}