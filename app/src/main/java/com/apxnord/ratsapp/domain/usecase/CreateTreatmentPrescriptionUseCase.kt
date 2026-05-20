// файл: domain/usecase/CreateTreatmentPrescriptionUseCase.kt

package com.apxnord.ratsapp.domain.usecase

import com.apxnord.ratsapp.domain.model.TreatmentPrescription
import com.apxnord.ratsapp.domain.repository.TreatmentPrescriptionRepository
import javax.inject.Inject

class CreateTreatmentPrescriptionUseCase @Inject constructor(
    private val repository: TreatmentPrescriptionRepository
) {
    suspend operator fun invoke(prescription: TreatmentPrescription): Result<Long> = try {
        val id = repository.insertPrescription(prescription)
        Result.success(id)
    } catch (e: Exception) {
        Result.failure(e)
    }
}