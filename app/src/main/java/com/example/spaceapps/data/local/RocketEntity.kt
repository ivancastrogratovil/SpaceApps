package com.example.spaceapps.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class RocketEntity(
    @PrimaryKey val id: String,
    val name: String,
    val active: Boolean,
    val description: String,
    val country: String,
    val image: String?,
    val wikipedia: String?
)
