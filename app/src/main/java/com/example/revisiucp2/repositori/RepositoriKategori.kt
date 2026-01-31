package com.example.revisiucp2.repositori

import com.example.revisiucp2.room.DatabasePerpustakaan

class RepositoriKategori(
    private val db: DatabasePerpustakaan
) {

    suspend fun hapusKategori(
        kategoriId: Long,
        hapusBuku: Boolean
    ): Result<Unit> {
        return try {
            db.hapusKategori(kategoriId, hapusBuku)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun cekKategoriAmanDihapus(kategoriId: Long): Boolean {
        val jumlahDipinjam =
            db.eksemplarDao().jumlahDipinjam(kategoriId)

        return jumlahDipinjam == 0
    }
}