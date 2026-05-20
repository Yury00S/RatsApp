// файл: data/local/dao/TreatmentPrescriptionDao.kt

package com.apxnord.ratsapp.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.apxnord.ratsapp.data.local.entity.TreatmentPrescriptionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TreatmentPrescriptionDao {

    // Все активные назначения для питомца
    @Query("""
        SELECT * FROM treatment_prescriptions 
        WHERE ratId = :ratId AND isActive = 1 AND completed = 0 
        ORDER BY startDate DESC
    """)
    fun getActivePrescriptions(ratId: Int): Flow<List<TreatmentPrescriptionEntity>>

    // Все назначения (включая завершённые)
    @Query("SELECT * FROM treatment_prescriptions WHERE ratId = :ratId ORDER BY startDate DESC")
    fun getAllPrescriptions(ratId: Int): Flow<List<TreatmentPrescriptionEntity>>

    // Назначение по ID
    @Query("SELECT * FROM treatment_prescriptions WHERE id = :id")
    suspend fun getPrescriptionById(id: Int): TreatmentPrescriptionEntity?

    // Создание нового назначения
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPrescription(prescription: TreatmentPrescriptionEntity): Long

    // Обновление назначения
    @Update
    suspend fun updatePrescription(prescription: TreatmentPrescriptionEntity)

    // Удаление назначения
    @Delete
    suspend fun deletePrescription(prescription: TreatmentPrescriptionEntity)

    // Пометить как завершённое (по endDate)
    @Query("""
        UPDATE treatment_prescriptions 
        SET completed = 1 
        WHERE ratId = :ratId AND endDate < :now AND completed = 0
    """)
    suspend fun markCompletedByDate(ratId: Int, now: Long)

    // Остановить назначение вручную
    @Query("UPDATE treatment_prescriptions SET isActive = 0 WHERE id = :id")
    suspend fun deactivatePrescription(id: Int)
}