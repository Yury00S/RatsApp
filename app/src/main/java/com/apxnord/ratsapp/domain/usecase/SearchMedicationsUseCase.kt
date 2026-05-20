package com.apxnord.ratsapp.domain.usecase

import com.apxnord.ratsapp.domain.model.Medication
import com.apxnord.ratsapp.domain.repository.MedicationRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchMedicationsUseCase @Inject constructor(
    private val repository: MedicationRepository
) {
    operator fun invoke(query: String): Flow<List<Medication>> {
        return if (query.isBlank()) {
            repository.getAllMedications()
        } else {
            repository.searchMedications("%$query%")
        }
    }
}