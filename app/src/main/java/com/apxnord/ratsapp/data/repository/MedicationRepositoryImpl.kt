package com.apxnord.ratsapp.data.repository

import com.apxnord.ratsapp.domain.model.Medication
import com.apxnord.ratsapp.data.local.dao.MedicationDao
import com.apxnord.ratsapp.data.local.entity.toDomainModel
import com.apxnord.ratsapp.data.local.entity.toEntity
import com.apxnord.ratsapp.domain.repository.MedicationRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MedicationRepositoryImpl @Inject constructor(
    private val medicationDao: MedicationDao
) : MedicationRepository {

    override fun getAllMedications(): Flow<List<Medication>> =
        medicationDao.getAllMedications().map { entities ->
            entities.map { it.toDomainModel() }
        }

    override fun searchMedications(query: String): Flow<List<Medication>> =
        medicationDao.searchMedications("%$query%").map { entities ->
            entities.map { it.toDomainModel() }
        }

    override suspend fun getMedicationById(id: Int): Medication? =
        medicationDao.getMedicationById(id)?.toDomainModel()

    override suspend fun insertMedication(medication: Medication): Long =
        medicationDao.insertMedication(medication.toEntity())

    override suspend fun insertMedications(medications: List<Medication>) =
        medicationDao.insertMedications(medications.map { it.toEntity() })
}