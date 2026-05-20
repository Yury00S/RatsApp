package com.apxnord.ratsapp.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "weight_entries",
    foreignKeys = [
        ForeignKey(
            entity = RatEntity::class,
            parentColumns = ["id"],
            childColumns = ["ratId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("ratId")]
)
data class WeightEntryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    var ratId: Int,
    val date: Long,
    val weight: Float,
    val notes: String? = null
)