package com.apxnord.ratsapp.domain.usecase

import com.apxnord.ratsapp.domain.repository.RatRepository
import javax.inject.Inject

class DeleteRatUseCase @Inject constructor(
    private val repository: RatRepository
) {
    suspend operator fun invoke(ratId: Int): Result<Unit> {
        return try {
            val rat = repository.getRatById(ratId)
            rat?.let { repository.deleteRat(it) }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}