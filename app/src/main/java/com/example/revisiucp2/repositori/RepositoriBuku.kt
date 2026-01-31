package com.example.revisiucp2.repositori

import com.example.revisiucp2.room.Buku
import com.example.revisiucp2.room.DatabasePerpustakaan

class RepositoriBuku(
    private val db: DatabasePerpustakaan
) {

    suspend fun getBukuByKategoriRecursive(kategoriId: Long): List<Buku> {
        return db.kategoriDao().getBukuRecursive(kategoriId)
    }

    suspend fun softDeleteBukuByKategori(kategoriId: Long) {
        db.bukuDao().softDeleteByKategori(
            kategoriId,
            System.currentTimeMillis()
        )
    }

    suspend fun pindahkanBukuTanpaKategori(kategoriId: Long) {
        db.bukuDao().pindahkanTanpaKategori(kategoriId)
    }
}