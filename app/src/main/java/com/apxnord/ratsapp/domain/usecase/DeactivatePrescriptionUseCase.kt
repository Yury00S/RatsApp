// файл: domain/usecase/DeactivatePrescriptionUseCase.kt

package com.apxnord.ratsapp.domain.usecase

import com.apxnord.ratsapp.domain.repository.TreatmentPrescriptionRepository
import javax.inject.Inject

class DeactivatePrescriptionUseCase @Inject constructor(
    private val repository: TreatmentPrescriptionRepository
) {
    suspend operator fun invoke(prescriptionId: Int): Result<Unit> = try {
        repository.deactivatePrescription(prescriptionId)
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }
}