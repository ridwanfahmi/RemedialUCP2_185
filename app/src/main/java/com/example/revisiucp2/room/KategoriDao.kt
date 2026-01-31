package com.example.revisiucp2.room

import androidx.room.Dao
import androidx.room.Query

@Dao
interface KategoriDao {

    @Query("""
        WITH RECURSIVE subkategori(idKategori) AS (
            SELECT idKategori FROM kategori WHERE idKategori = :rootId
            UNION ALL
            SELECT k.idKategori FROM kategori k
            INNER JOIN subkategori s ON k.parentId = s.idKategori
            WHERE k.deletedAt IS NULL
        )
        SELECT * FROM buku 
        WHERE idKategori IN (SELECT idKategori FROM subkategori)
        AND deletedAt IS NULL
    """)
    suspend fun getBukuRecursive(rootId: Long): List<Buku>
}