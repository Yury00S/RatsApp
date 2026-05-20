package com.apxnord.ratsapp.domain.repository

import kotlinx.coroutines.flow.Flow
import com.apxnord.ratsapp.domain.model.Medication

interface MedicationRepository {
    fun getAllMedications(): Flow<List<Medication>>
    fun searchMedications(query: String): Flow<List<Medication>>
    suspend fun getMedicationById(id: Int): Medication?
    suspend fun insertMedication(medication: Medication): Long
    suspend fun insertMedications(medications: List<Medication>)
}