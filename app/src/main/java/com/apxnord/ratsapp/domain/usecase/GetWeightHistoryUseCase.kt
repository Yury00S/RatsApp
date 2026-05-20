package com.apxnord.ratsapp.domain.usecase

import com.apxnord.ratsapp.domain.model.WeightEntry
import com.apxnord.ratsapp.domain.repository.WeightRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetWeightHistoryUseCase @Inject constructor(
    private val repository: WeightRepository
) {
    operator fun invoke(ratId: Int): Flow<List<WeightEntry>> =
        repository.getWeightHistory(ratId)
}