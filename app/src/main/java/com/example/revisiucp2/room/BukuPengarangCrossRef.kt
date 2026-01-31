package com.example.revisiucp2.room

import androidx.room.Entity

@Entity(
    tableName = "buku_pengarang",
    primaryKeys = ["idBuku", "idPengarang"]
)
data class BukuPengarangCrossRef(
    val idBuku: Long,
    val idPengarang: Long
)