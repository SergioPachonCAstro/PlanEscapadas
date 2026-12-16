package com.example.planescapadas

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "planes")
data class Plan(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titulo: String,
    val ciudad: String,
    val favorito: Boolean = false,
    val fotoUrl: String? = null,
    val userId: String
)
