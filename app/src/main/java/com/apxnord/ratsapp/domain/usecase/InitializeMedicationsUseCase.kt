package com.apxnord.ratsapp.domain.usecase

import com.apxnord.ratsapp.data.local.entity.toDomainModel
import com.apxnord.ratsapp.data.seed.MedicationSeedData
import com.apxnord.ratsapp.domain.repository.MedicationRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class InitializeMedicationsUseCase @Inject constructor(
    private val repository: MedicationRepository
) {
    suspend operator fun invoke(): Boolean {
        android.util.Log.d("MedicationInit", "=== START INIT ===")

        return try {
            // ✅ Проверяем, есть ли уже данные
            android.util.Log.d("MedicationInit", "Checking existing medications...")
            val allMeds = repository.getAllMedications().first()  // ✅ first() вместо firstOrNull
            android.util.Log.d("MedicationInit", "Found ${allMeds.size} existing medications")

            if (allMeds.isEmpty()) {
                android.util.Log.d("MedicationInit", "Inserting ${MedicationSeedData.medications.size} medications...")

                repository.insertMedications(MedicationSeedData.medications.map { it.toDomainModel() })

                // ✅ Проверка после вставки
                val afterInsert = repository.getAllMedications().first()
                android.util.Log.d("MedicationInit", "=== SUCCESS: ${afterInsert.size} medications inserted ===")
                true
            } else {
                android.util.Log.d("MedicationInit", "=== SKIP: medications already exist ===")
                false
            }

        } catch (e: Exception) {
            android.util.Log.e("MedicationInit", "=== ERROR: ${e.javaClass.simpleName}: ${e.message} ===", e)
            // ✅ Логируем стектрейс для отладки
            e.printStackTrace()
            false
        }
    }
}