package com.apxnord.ratsapp

import android.app.Application
import com.apxnord.ratsapp.domain.usecase.InitializeMedicationsUseCase
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltAndroidApp
class RatApp : Application() {
    @Inject
    lateinit var initializeMedications: InitializeMedicationsUseCase

    override fun onCreate() {
        super.onCreate()

        // Инициализируем в фоне, чтобы не блокировать запуск
        CoroutineScope(Dispatchers.IO).launch {
            initializeMedications()
        }
    }
}
