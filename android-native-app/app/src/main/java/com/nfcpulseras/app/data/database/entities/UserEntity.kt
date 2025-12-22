package com.nfcpulseras.app.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val email: String,
    val password: String, // En producción debería estar hasheada
    val name: String,
    val role: String // "admin", "taquilla", "camarero"
)

