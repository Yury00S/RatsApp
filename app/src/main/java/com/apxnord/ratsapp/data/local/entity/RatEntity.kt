package com.apxnord.ratsapp.data.local.entity

import android.net.Uri
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.apxnord.ratsapp.domain.model.Rat

@Entity(tableName = "rats")
data class RatEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val birthDate: Long,
    val weight: Float,
    val color: String,
    val description: String,
    val photoUri: String?
)

fun RatEntity.toDomainModel(): Rat {
    return Rat(
        id = this.id,
        name = this.name,
        birthDate = this.birthDate,
        weight = this.weight,
        color = this.color,
        description = this.description,
        photoUri = this.photoUri
    )
}
