package com.nfcpulseras.app.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val braceletId: String,
    val type: String, // "deposit", "charge", "refund"
    val amount: Double,
    val userId: Long, // Usuario que realizó la transacción
    val timestamp: Long = System.currentTimeMillis(),
    val description: String = ""
)

