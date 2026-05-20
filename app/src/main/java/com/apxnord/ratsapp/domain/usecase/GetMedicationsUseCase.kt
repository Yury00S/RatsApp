package com.apxnord.ratsapp.domain.usecase

import com.apxnord.ratsapp.domain.model.Medication
import com.apxnord.ratsapp.domain.repository.MedicationRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMedicationsUseCase @Inject constructor(
    private val repository: MedicationRepository
) {
    operator fun invoke(): Flow<List<Medication>> =
        repository.getAllMedications()
}