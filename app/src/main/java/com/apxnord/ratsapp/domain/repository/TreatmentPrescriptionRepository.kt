// файл: domain/repository/TreatmentPrescriptionRepository.kt

package com.apxnord.ratsapp.domain.repository

import com.apxnord.ratsapp.domain.model.TreatmentPrescription
import kotlinx.coroutines.flow.Flow

interface TreatmentPrescriptionRepository {

    // Получить все активные назначения для питомца
    fun getActivePrescriptions(ratId: Int): Flow<List<TreatmentPrescription>>

    // Получить все назначения (включая завершённые)
    fun getAllPrescriptions(ratId: Int): Flow<List<TreatmentPrescription>>

    // Получить назначение по ID
    suspend fun getPrescriptionById(id: Int): TreatmentPrescription?

    // Создать новое назначение
    suspend fun insertPrescription(prescription: TreatmentPrescription): Long

    // Обновить назначение
    suspend fun updatePrescription(prescription: TreatmentPrescription)

    // Удалить назначение
    suspend fun deletePrescription(prescription: TreatmentPrescription)

    // Пометить как завершённое (по дате)
    suspend fun markCompletedByDate(ratId: Int, now: Long)

    // Деактивировать назначение вручную
    suspend fun deactivatePrescription(id: Int)
}