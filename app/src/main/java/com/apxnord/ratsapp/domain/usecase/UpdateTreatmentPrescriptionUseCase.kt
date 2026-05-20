// файл: domain/usecase/UpdateTreatmentPrescriptionUseCase.kt

package com.apxnord.ratsapp.domain.usecase

import com.apxnord.ratsapp.domain.model.TreatmentPrescription
import com.apxnord.ratsapp.domain.repository.TreatmentPrescriptionRepository
import javax.inject.Inject

class UpdateTreatmentPrescriptionUseCase @Inject constructor(
    private val repository: TreatmentPrescriptionRepository
) {
    suspend operator fun invoke(prescription: TreatmentPrescription): Result<Unit> = try {
        repository.updatePrescription(prescription)
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }
}