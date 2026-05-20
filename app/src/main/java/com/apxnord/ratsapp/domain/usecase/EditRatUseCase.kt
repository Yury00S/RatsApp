package com.apxnord.ratsapp.domain.usecase

import com.apxnord.ratsapp.domain.model.Rat
import com.apxnord.ratsapp.domain.repository.RatRepository
import javax.inject.Inject

class EditRatUseCase @Inject constructor(
    private val repository: RatRepository
) {
    suspend operator fun invoke(rat: Rat): Result<Unit> {
        return try {
            repository.updateRat(rat)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}