package com.apxnord.ratsapp.domain.usecase

import com.apxnord.ratsapp.domain.model.WeightEntry
import com.apxnord.ratsapp.domain.repository.WeightRepository
import javax.inject.Inject

class AddWeightEntryUseCase @Inject constructor(
    private val repository: WeightRepository
) {
    suspend operator fun invoke(entry: WeightEntry): Result<Long> = try {
        val id = repository.addWeightEntry(entry)
        Result.success(id)
    } catch (e: Exception) {
        Result.failure(e)
    }
}