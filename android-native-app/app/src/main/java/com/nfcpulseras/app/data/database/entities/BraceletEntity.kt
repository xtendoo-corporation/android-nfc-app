package com.nfcpulseras.app.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bracelets")
data class BraceletEntity(
    @PrimaryKey
    val nfcId: String,
    val userId: Long? = null,
    val balance: Double = 0.0,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

