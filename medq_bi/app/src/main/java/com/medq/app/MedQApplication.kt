package com.medq.app

import android.app.Application
import com.medq.app.data.repository.MedQRepository
import com.medq.app.util.NotificationHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MedQApplication : Application() {
    lateinit var repository: MedQRepository
        private set

    override fun onCreate() {
        super.onCreate()
        NotificationHelper.INSTANCE.createNotificationChannels(this)
        repository = MedQRepository.Companion.getInstance(this)
        CoroutineScope(Dispatchers.IO).launch {
            repository.ensureInitialized()
        }
    }
}
