package com.apxnord.ratsapp.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.apxnord.ratsapp.data.local.entity.RatEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RatDao {
    @Query("SELECT * FROM rats ORDER BY birthDate DESC")
    fun getAllRats(): Flow<List<RatEntity>>

    @Query("SELECT * FROM rats WHERE id = :id")
    suspend fun getRatById(id: Int): RatEntity?

    @Insert
    suspend fun insertRat(rat: RatEntity)

    @Update
    suspend fun updateRat(rat: RatEntity)

    @Delete
    suspend fun deleteRat(rat: RatEntity)
}
