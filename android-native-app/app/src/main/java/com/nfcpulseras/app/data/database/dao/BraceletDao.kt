package com.nfcpulseras.app.data.database.dao

import androidx.room.*
import com.nfcpulseras.app.data.database.entities.BraceletEntity

@Dao
interface BraceletDao {
    @Query("SELECT * FROM bracelets WHERE nfcId = :nfcId LIMIT 1")
    suspend fun getBraceletByNfcId(nfcId: String): BraceletEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBracelet(bracelet: BraceletEntity)

    @Update
    suspend fun updateBracelet(bracelet: BraceletEntity)

    @Query("SELECT * FROM bracelets WHERE isActive = 1")
    suspend fun getAllActiveBracelets(): List<BraceletEntity>

    @Query("SELECT COUNT(*) FROM bracelets")
    suspend fun getTotalBracelets(): Int

    @Query("SELECT COUNT(*) FROM bracelets WHERE isActive = 1")
    suspend fun getActiveBracelets(): Int

    @Query("SELECT SUM(balance) FROM bracelets")
    suspend fun getTotalBalance(): Double?
}

