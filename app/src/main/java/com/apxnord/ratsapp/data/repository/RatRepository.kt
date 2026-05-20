package com.apxnord.ratsapp.data.repository

import com.apxnord.ratsapp.data.local.dao.RatDao
import com.apxnord.ratsapp.data.local.entity.RatEntity
import com.apxnord.ratsapp.data.local.entity.toDomainModel
import com.apxnord.ratsapp.domain.model.Rat
import com.apxnord.ratsapp.domain.repository.RatRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RatRepository @Inject constructor(
    private val ratDao: RatDao
) : RatRepository{
    override val allRats: Flow<List<Rat>> = ratDao.getAllRats().map { entities ->
        entities.map { it.toDomainModel() }
    }

    override suspend fun getRatById(id: Int): Rat? =
        ratDao.getRatById(id)?.toDomainModel()
    override suspend fun insertRat(rat: Rat) = ratDao.insertRat(rat.toEntity())
    override suspend fun updateRat(rat: Rat) = ratDao.updateRat(rat.toEntity())
    override suspend fun deleteRat(rat: Rat) = ratDao.deleteRat(rat.toEntity())
}

fun Rat.toEntity(): RatEntity {
    return RatEntity(
        id = this.id,
        name = this.name,
        birthDate = this.birthDate,
        weight = this.weight,
        color = this.color,
        description = this.description,
        photoUri = this.photoUri
    )
}