package com.example.revisiucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pengarang")
data class Pengarang(
    @PrimaryKey(autoGenerate = true)
    val idPengarang: Long = 0,
    val nama: String
)