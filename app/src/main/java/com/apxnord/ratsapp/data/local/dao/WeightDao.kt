package com.apxnord.ratsapp.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.apxnord.ratsapp.data.local.entity.WeightEntryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WeightDao {
    @Query("SELECT * FROM weight_entries WHERE ratId = :ratId ORDER BY date ASC")
    fun getWeightHistory(ratId: Int): Flow<List<WeightEntryEntity>>

    @Query("SELECT * FROM weight_entries WHERE id = :entryId")
    suspend fun getEntryById(entryId: Int): WeightEntryEntity?

    @Insert
    suspend fun insertEntry(entry: WeightEntryEntity): Long  // Возвращает ID

    @Delete
    suspend fun deleteEntry(entry: WeightEntryEntity)

    @Query("DELETE FROM weight_entries WHERE ratId = :ratId")
    suspend fun deleteAllForRat(ratId: Int)
}