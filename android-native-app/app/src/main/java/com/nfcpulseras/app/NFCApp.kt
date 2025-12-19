package com.nfcpulseras.app

import android.app.Application
import com.nfcpulseras.app.data.PreferencesManager
import com.nfcpulseras.app.data.database.AppDatabase
import com.nfcpulseras.app.data.repository.NfcRepository

class NFCApp : Application() {

    lateinit var preferencesManager: PreferencesManager
        private set

    lateinit var database: AppDatabase
        private set

    lateinit var repository: NfcRepository
        private set

    override fun onCreate() {
        super.onCreate()
        instance = this
        preferencesManager = PreferencesManager(this)

        // Inicializar la base de datos local
        database = AppDatabase.getDatabase(this)
        repository = NfcRepository(database)
    }

    companion object {
        lateinit var instance: NFCApp
            private set
    }
}
