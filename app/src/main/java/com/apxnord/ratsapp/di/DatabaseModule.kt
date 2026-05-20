package com.apxnord.ratsapp.di

import android.content.Context
import androidx.room.Room
import com.apxnord.ratsapp.data.local.RatDatabase
import com.apxnord.ratsapp.data.local.dao.MedicationDao
import com.apxnord.ratsapp.data.local.dao.RatDao
import com.apxnord.ratsapp.data.local.dao.TreatmentPrescriptionDao
import com.apxnord.ratsapp.data.local.dao.WeightDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): RatDatabase {
        return Room.databaseBuilder(
            context,
            RatDatabase::class.java,
            "rat_database"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    @Singleton
    fun provideRatDao(database: RatDatabase): RatDao {
        return database.ratDao()
    }

    @Provides
    @Singleton
    fun provideWeightDao(database: RatDatabase): WeightDao {
        return database.weightDao()  // Вызываем абстрактный метод из RatDatabase
    }

    @Provides
    @Singleton
    fun provideMedicationDao(database: RatDatabase): MedicationDao {
        return database.medicationDao()
    }

    @Provides
    @Singleton
    fun provideTreatmentPrescriptionDao(database: RatDatabase): TreatmentPrescriptionDao =
        database.treatmentPrescriptionDao()
}