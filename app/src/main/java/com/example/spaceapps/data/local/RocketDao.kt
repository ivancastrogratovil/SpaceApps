package com.example.spaceapps.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface RocketDao {

    @Query("SELECT * FROM RocketEntity")
    suspend fun getAll(): List<RocketEntity>

    @Query("SELECT * FROM RocketEntity WHERE id = :id")
    suspend fun getById(id: String): RocketEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(rockets: List<RocketEntity>)

    @Query("DELETE FROM RocketEntity")
    suspend fun clear()
}
