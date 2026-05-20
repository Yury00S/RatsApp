// файл: data/repository/TreatmentPrescriptionRepositoryImpl.kt

package com.apxnord.ratsapp.data.repository

import com.apxnord.ratsapp.data.local.dao.TreatmentPrescriptionDao
import com.apxnord.ratsapp.data.local.entity.toDomainModel
import com.apxnord.ratsapp.data.local.entity.toEntity
import com.apxnord.ratsapp.domain.model.TreatmentPrescription
import com.apxnord.ratsapp.domain.repository.TreatmentPrescriptionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TreatmentPrescriptionRepositoryImpl @Inject constructor(
    private val treatmentPrescriptionDao: TreatmentPrescriptionDao
) : TreatmentPrescriptionRepository {

    override fun getActivePrescriptions(ratId: Int): Flow<List<TreatmentPrescription>> =
        treatmentPrescriptionDao.getActivePrescriptions(ratId)
            .map { entities -> entities.map { it.toDomainModel() } }

    override fun getAllPrescriptions(ratId: Int): Flow<List<TreatmentPrescription>> =
        treatmentPrescriptionDao.getAllPrescriptions(ratId)
            .map { entities -> entities.map { it.toDomainModel() } }

    override suspend fun getPrescriptionById(id: Int): TreatmentPrescription? =
        treatmentPrescriptionDao.getPrescriptionById(id)?.toDomainModel()

    override suspend fun insertPrescription(prescription: TreatmentPrescription): Long =
        treatmentPrescriptionDao.insertPrescription(prescription.toEntity())

    override suspend fun updatePrescription(prescription: TreatmentPrescription) =
        treatmentPrescriptionDao.updatePrescription(prescription.toEntity())

    override suspend fun deletePrescription(prescription: TreatmentPrescription) =
        treatmentPrescriptionDao.deletePrescription(prescription.toEntity())

    override suspend fun markCompletedByDate(ratId: Int, now: Long) =
        treatmentPrescriptionDao.markCompletedByDate(ratId, now)

    override suspend fun deactivatePrescription(id: Int) =
        treatmentPrescriptionDao.deactivatePrescription(id)
}