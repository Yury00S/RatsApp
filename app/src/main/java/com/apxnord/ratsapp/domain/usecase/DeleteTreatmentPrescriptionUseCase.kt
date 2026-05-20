// файл: domain/usecase/DeleteTreatmentPrescriptionUseCase.kt

package com.apxnord.ratsapp.domain.usecase

import com.apxnord.ratsapp.domain.repository.TreatmentPrescriptionRepository
import javax.inject.Inject

class DeleteTreatmentPrescriptionUseCase @Inject constructor(
    private val repository: TreatmentPrescriptionRepository
) {
    suspend operator fun invoke(prescriptionId: Int): Result<Unit> = try {
        // Сначала получаем назначение, чтобы удалить
        val prescription = repository.getPrescriptionById(prescriptionId)
        if (prescription != null) {
            repository.deletePrescription(prescription)
        }
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }
}