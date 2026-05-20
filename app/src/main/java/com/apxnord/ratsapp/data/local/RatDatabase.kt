package com.apxnord.ratsapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.apxnord.ratsapp.data.local.dao.MedicationDao
import com.apxnord.ratsapp.data.local.dao.RatDao
import com.apxnord.ratsapp.data.local.dao.TreatmentPrescriptionDao
import com.apxnord.ratsapp.data.local.dao.WeightDao
import com.apxnord.ratsapp.data.local.entity.MedicationEntity
import com.apxnord.ratsapp.data.local.entity.RatEntity
import com.apxnord.ratsapp.data.local.entity.TreatmentPrescriptionEntity
import com.apxnord.ratsapp.data.local.entity.WeightEntryEntity

@Database(
    entities = [
        RatEntity::class,
        WeightEntryEntity::class,
        MedicationEntity::class,
        TreatmentPrescriptionEntity::class
    ],
    version = 5,
    exportSchema = false
)
abstract class RatDatabase : RoomDatabase() {
    abstract fun ratDao(): RatDao
    abstract fun weightDao(): WeightDao
    abstract fun medicationDao(): MedicationDao
    abstract fun treatmentPrescriptionDao(): TreatmentPrescriptionDao
}