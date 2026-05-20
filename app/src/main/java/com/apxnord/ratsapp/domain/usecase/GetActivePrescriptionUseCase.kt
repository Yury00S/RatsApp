// файл: domain/usecase/GetActivePrescriptionsUseCase.kt

package com.apxnord.ratsapp.domain.usecase

import com.apxnord.ratsapp.domain.model.TreatmentPrescription
import com.apxnord.ratsapp.domain.repository.TreatmentPrescriptionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetActivePrescriptionsUseCase @Inject constructor(
    private val repository: TreatmentPrescriptionRepository
) {
    operator fun invoke(ratId: Int): Flow<List<TreatmentPrescription>> =
        repository.getActivePrescriptions(ratId)
}