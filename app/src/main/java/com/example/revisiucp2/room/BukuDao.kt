package com.example.revisiucp2.room

import androidx.room.Dao
import androidx.room.Query

@Dao
interface BukuDao {

    @Query("UPDATE buku SET deletedAt = :time WHERE idKategori = :kategoriId")
    suspend fun softDeleteByKategori(kategoriId: Long, time: Long)

    @Query("UPDATE buku SET idKategori = NULL WHERE idKategori = :kategoriId")
    suspend fun pindahkanTanpaKategori(kategoriId: Long)
}