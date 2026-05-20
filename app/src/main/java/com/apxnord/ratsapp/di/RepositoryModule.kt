package com.apxnord.ratsapp.di

import com.apxnord.ratsapp.data.repository.MedicationRepositoryImpl
import com.apxnord.ratsapp.data.repository.WeightRepositoryImpl
import com.apxnord.ratsapp.domain.repository.WeightRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

import com.apxnord.ratsapp.data.repository.RatRepository as DataRatRepository
import com.apxnord.ratsapp.domain.repository.RatRepository as DomainRatRepository

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindRatRepository(
        impl: DataRatRepository
    ): DomainRatRepository

    @Binds
    @Singleton
    abstract fun bindWeightRepository(
        impl: WeightRepositoryImpl
    ): WeightRepository

    @Binds
    @Singleton
    abstract fun bindMedicationRepository(
        impl: MedicationRepositoryImpl
    ): com.apxnord.ratsapp.domain.repository.MedicationRepository

    @Binds
    @Singleton
    abstract fun bindTreatmentPrescriptionRepository(
        impl: com.apxnord.ratsapp.data.repository.TreatmentPrescriptionRepositoryImpl
    ): com.apxnord.ratsapp.domain.repository.TreatmentPrescriptionRepository
}