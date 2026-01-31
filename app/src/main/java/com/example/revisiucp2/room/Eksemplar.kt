package com.example.revisiucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "eksemplar")
data class Eksemplar(
    @PrimaryKey(autoGenerate = true)
    val idEksemplar: Long = 0,
    val idBuku: Long,
    val status: String,
    val kodeRak: String
)