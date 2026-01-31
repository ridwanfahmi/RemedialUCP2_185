package com.example.revisiucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "buku")
data class Buku(
    @PrimaryKey(autoGenerate = true)
    val idBuku: Long = 0,
    val isbn: String,
    val judul: String,
    val tahunTerbit: Int,
    val idKategori: Long? = null,
    val deletedAt: Long? = null
)