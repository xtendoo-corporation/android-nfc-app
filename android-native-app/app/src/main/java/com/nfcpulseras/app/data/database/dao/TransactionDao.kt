package com.nfcpulseras.app.data.database.dao

import androidx.room.*
import com.nfcpulseras.app.data.database.entities.TransactionEntity

@Dao
interface TransactionDao {
    @Insert
    suspend fun insertTransaction(transaction: TransactionEntity): Long

    @Query("SELECT * FROM transactions WHERE braceletId = :braceletId ORDER BY timestamp DESC")
    suspend fun getTransactionsByBracelet(braceletId: String): List<TransactionEntity>

    @Query("SELECT * FROM transactions ORDER BY timestamp DESC LIMIT :limit")
    suspend fun getRecentTransactions(limit: Int = 50): List<TransactionEntity>

    @Query("SELECT COUNT(*) FROM transactions WHERE timestamp >= :startTime")
    suspend fun getTransactionsCountSince(startTime: Long): Int

    @Query("SELECT SUM(amount) FROM transactions WHERE type = 'deposit' AND timestamp >= :startTime")
    suspend fun getDepositsSince(startTime: Long): Double?

    @Query("SELECT SUM(amount) FROM transactions WHERE type = 'charge' AND timestamp >= :startTime")
    suspend fun getChargesSince(startTime: Long): Double?
}

