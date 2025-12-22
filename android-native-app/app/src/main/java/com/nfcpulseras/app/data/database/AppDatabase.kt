package com.nfcpulseras.app.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.nfcpulseras.app.data.database.dao.BraceletDao
import com.nfcpulseras.app.data.database.dao.TransactionDao
import com.nfcpulseras.app.data.database.dao.UserDao
import com.nfcpulseras.app.data.database.entities.BraceletEntity
import com.nfcpulseras.app.data.database.entities.TransactionEntity
import com.nfcpulseras.app.data.database.entities.UserEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [UserEntity::class, BraceletEntity::class, TransactionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun braceletDao(): BraceletDao
    abstract fun transactionDao(): TransactionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "nfc_pulseras_database"
                )
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        populateDatabase(database)
                    }
                }
            }
        }

        private suspend fun populateDatabase(database: AppDatabase) {
            val userDao = database.userDao()
            val braceletDao = database.braceletDao()
            val transactionDao = database.transactionDao()

            // Usuarios de prueba
            val adminId = userDao.insertUser(
                UserEntity(
                    email = "admin@nfc.com",
                    password = "admin123",
                    name = "Administrador",
                    role = "admin"
                )
            )

            val taquillaId = userDao.insertUser(
                UserEntity(
                    email = "taquilla@nfc.com",
                    password = "taquilla123",
                    name = "Taquilla 1",
                    role = "taquilla"
                )
            )

            val taquilla2Id = userDao.insertUser(
                UserEntity(
                    email = "taquilla2@nfc.com",
                    password = "taquilla123",
                    name = "Taquilla 2",
                    role = "taquilla"
                )
            )

            val camareroId = userDao.insertUser(
                UserEntity(
                    email = "camarero@nfc.com",
                    password = "camarero123",
                    name = "Camarero 1",
                    role = "camarero"
                )
            )

            val camarero2Id = userDao.insertUser(
                UserEntity(
                    email = "camarero2@nfc.com",
                    password = "camarero123",
                    name = "Camarero 2",
                    role = "camarero"
                )
            )

            // Pulseras de prueba con diferentes saldos
            val testBracelets = listOf(
                BraceletEntity(nfcId = "AAAA11111111", userId = null, balance = 50.0, isActive = true),
                BraceletEntity(nfcId = "BBBB22222222", userId = null, balance = 25.50, isActive = true),
                BraceletEntity(nfcId = "CCCC33333333", userId = null, balance = 100.0, isActive = true),
                BraceletEntity(nfcId = "DDDD44444444", userId = null, balance = 0.0, isActive = true),
                BraceletEntity(nfcId = "EEEE55555555", userId = null, balance = 75.25, isActive = true),
                BraceletEntity(nfcId = "FFFF66666666", userId = null, balance = 15.0, isActive = false),
            )

            testBracelets.forEach { braceletDao.insertBracelet(it) }

            // Transacciones de prueba
            val now = System.currentTimeMillis()
            val oneDayAgo = now - (24 * 60 * 60 * 1000)
            val twoDaysAgo = now - (2 * 24 * 60 * 60 * 1000)

            // Transacciones de hoy
            transactionDao.insertTransaction(
                TransactionEntity(
                    braceletId = "AAAA11111111",
                    type = "deposit",
                    amount = 50.0,
                    userId = taquillaId,
                    timestamp = now - (2 * 60 * 60 * 1000),
                    description = "Recarga inicial"
                )
            )

            transactionDao.insertTransaction(
                TransactionEntity(
                    braceletId = "BBBB22222222",
                    type = "deposit",
                    amount = 30.0,
                    userId = taquillaId,
                    timestamp = now - (3 * 60 * 60 * 1000),
                    description = "Recarga inicial"
                )
            )

            transactionDao.insertTransaction(
                TransactionEntity(
                    braceletId = "BBBB22222222",
                    type = "charge",
                    amount = 4.50,
                    userId = camareroId,
                    timestamp = now - (1 * 60 * 60 * 1000),
                    description = "Consumición"
                )
            )

            transactionDao.insertTransaction(
                TransactionEntity(
                    braceletId = "CCCC33333333",
                    type = "deposit",
                    amount = 100.0,
                    userId = taquilla2Id,
                    timestamp = now - (4 * 60 * 60 * 1000),
                    description = "Recarga inicial"
                )
            )

            // Transacciones de ayer
            transactionDao.insertTransaction(
                TransactionEntity(
                    braceletId = "EEEE55555555",
                    type = "deposit",
                    amount = 80.0,
                    userId = taquillaId,
                    timestamp = oneDayAgo,
                    description = "Recarga inicial"
                )
            )

            transactionDao.insertTransaction(
                TransactionEntity(
                    braceletId = "EEEE55555555",
                    type = "charge",
                    amount = 4.75,
                    userId = camarero2Id,
                    timestamp = oneDayAgo + (2 * 60 * 60 * 1000),
                    description = "Consumición"
                )
            )
        }
    }
}

