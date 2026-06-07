package com.example.carecollar_mobile

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import com.example.carecollar_mobile.di.dataModule
import com.example.carecollar_mobile.di.networkModule
import com.example.carecollar_mobile.di.repositoryModule
import com.example.carecollar_mobile.di.viewModelModule
import com.example.carecollar_mobile.service.CareCollarFirebaseMessagingService
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.osmdroid.config.Configuration

class CareCollarApp : Application() {
    override fun onCreate() {
        super.onCreate()
        Configuration.getInstance().load(this, getSharedPreferences("osm_prefs", MODE_PRIVATE))
        Configuration.getInstance().userAgentValue = packageName
        startKoin {
            androidContext(this@CareCollarApp)
            modules(networkModule, dataModule, repositoryModule, viewModelModule)
        }
        createNotificationChannel()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CareCollarFirebaseMessagingService.CHANNEL_ID,
                "CareCollar Alerts",
                NotificationManager.IMPORTANCE_HIGH,
            ).apply {
                description = "Pet health alerts from CareCollar"
            }
            getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
        }
    }
}
