package com.nfcpulseras.app.data.repository

import com.nfcpulseras.app.data.database.AppDatabase
import com.nfcpulseras.app.data.database.entities.BraceletEntity
import com.nfcpulseras.app.data.database.entities.TransactionEntity
import com.nfcpulseras.app.data.database.entities.UserEntity
import java.util.Calendar

class NfcRepository(private val database: AppDatabase) {

    private val userDao = database.userDao()
    private val braceletDao = database.braceletDao()
    private val transactionDao = database.transactionDao()

    // User operations
    suspend fun login(email: String, password: String): UserEntity? {
        return userDao.login(email, password)
    }

    suspend fun register(email: String, password: String, name: String, role: String): Result<UserEntity> {
        return try {
            val existingCount = userDao.countByEmail(email)
            if (existingCount > 0) {
                Result.failure(Exception("El email ya está registrado"))
            } else {
                val userId = userDao.insertUser(
                    UserEntity(email = email, password = password, name = name, role = role)
                )
                val user = userDao.getUserById(userId)
                if (user != null) {
                    Result.success(user)
                } else {
                    Result.failure(Exception("Error al crear usuario"))
                }
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Bracelet operations
    suspend fun getBracelet(nfcId: String): BraceletEntity? {
        return braceletDao.getBraceletByNfcId(nfcId)
    }

    suspend fun createBracelet(nfcId: String, initialBalance: Double = 0.0): Result<BraceletEntity> {
        return try {
            val existing = braceletDao.getBraceletByNfcId(nfcId)
            if (existing != null) {
                Result.failure(Exception("Esta pulsera ya existe"))
            } else {
                val bracelet = BraceletEntity(
                    nfcId = nfcId,
                    balance = initialBalance,
                    isActive = true
                )
                braceletDao.insertBracelet(bracelet)
                Result.success(bracelet)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun rechargeBracelet(nfcId: String, amount: Double, userId: Long): Result<BraceletEntity> {
        return try {
            val bracelet = braceletDao.getBraceletByNfcId(nfcId)
                ?: return Result.failure(Exception("Pulsera no encontrada"))

            val updatedBracelet = bracelet.copy(
                balance = bracelet.balance + amount,
                updatedAt = System.currentTimeMillis()
            )
            braceletDao.updateBracelet(updatedBracelet)

            transactionDao.insertTransaction(
                TransactionEntity(
                    braceletId = nfcId,
                    type = "deposit",
                    amount = amount,
                    userId = userId,
                    description = "Recarga"
                )
            )

            Result.success(updatedBracelet)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun chargeBracelet(nfcId: String, amount: Double, userId: Long): Result<BraceletEntity> {
        return try {
            val bracelet = braceletDao.getBraceletByNfcId(nfcId)
                ?: return Result.failure(Exception("Pulsera no encontrada"))

            if (bracelet.balance < amount) {
                return Result.failure(Exception("Saldo insuficiente"))
            }

            val updatedBracelet = bracelet.copy(
                balance = bracelet.balance - amount,
                updatedAt = System.currentTimeMillis()
            )
            braceletDao.updateBracelet(updatedBracelet)

            transactionDao.insertTransaction(
                TransactionEntity(
                    braceletId = nfcId,
                    type = "charge",
                    amount = amount,
                    userId = userId,
                    description = "Cobro"
                )
            )

            Result.success(updatedBracelet)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Statistics
    suspend fun getStatistics(): Statistics {
        val totalBracelets = braceletDao.getTotalBracelets()
        val activeBracelets = braceletDao.getActiveBracelets()
        val totalBalance = braceletDao.getTotalBalance() ?: 0.0

        val startOfToday = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

        val transactionsToday = transactionDao.getTransactionsCountSince(startOfToday)
        val depositsToday = transactionDao.getDepositsSince(startOfToday) ?: 0.0
        val chargesToday = transactionDao.getChargesSince(startOfToday) ?: 0.0

        return Statistics(
            totalBracelets = totalBracelets,
            activeBracelets = activeBracelets,
            totalBalance = totalBalance,
            transactionsToday = transactionsToday,
            depositsToday = depositsToday,
            chargesToday = chargesToday
        )
    }

    suspend fun getTransactionsByBracelet(nfcId: String): List<TransactionEntity> {
        return transactionDao.getTransactionsByBracelet(nfcId)
    }
}

data class Statistics(
    val totalBracelets: Int,
    val activeBracelets: Int,
    val totalBalance: Double,
    val transactionsToday: Int,
    val depositsToday: Double,
    val chargesToday: Double
)

