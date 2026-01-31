package com.example.revisiucp2.room

import androidx.room.Dao
import androidx.room.Query

@Dao
interface EksemplarDao {

    @Query("""
        SELECT COUNT(*) FROM eksemplar e
        INNER JOIN buku b ON e.idBuku = b.idBuku
        WHERE b.idKategori = :kategoriId
        AND e.status = 'dipinjam'
    """)
    suspend fun jumlahDipinjam(kategoriId: Long): Int
}