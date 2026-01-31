package com.example.revisiucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "kategori")
data class Kategori(
    @PrimaryKey(autoGenerate = true)
    val idKategori: Long = 0,
    val nama: String,
    val parentId: Long? = null,
    val deletedAt: Long? = null
)