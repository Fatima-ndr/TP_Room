package com.example.tp_room.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "utilisateurs")
data class Utilisateur(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val nom: String,
    val email: String
)