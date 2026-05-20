package com.apxnord.ratsapp.data.repository

import com.apxnord.ratsapp.data.local.dao.WeightDao
import com.apxnord.ratsapp.data.local.entity.toDomainModel
import com.apxnord.ratsapp.data.local.entity.toEntity
import com.apxnord.ratsapp.domain.model.WeightEntry
import com.apxnord.ratsapp.domain.repository.WeightRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WeightRepositoryImpl @Inject constructor(
    private val weightDao: WeightDao
) : WeightRepository {

    override fun getWeightHistory(ratId: Int): Flow<List<WeightEntry>> =
        weightDao.getWeightHistory(ratId).map { entities ->
            entities.map { it.toDomainModel() }
        }

    override suspend fun addWeightEntry(entry: WeightEntry): Long =
        weightDao.insertEntry(entry.toEntity())

    override suspend fun deleteWeightEntry(entry: WeightEntry) =
        weightDao.deleteEntry(entry.toEntity())

    override suspend fun deleteAllForRat(ratId: Int) =
        weightDao.deleteAllForRat(ratId)
}