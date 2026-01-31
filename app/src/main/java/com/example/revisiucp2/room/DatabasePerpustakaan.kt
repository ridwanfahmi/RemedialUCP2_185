package com.example.revisiucp2.room

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.Transaction

@Database(
    entities = [
        Buku::class,
        Eksemplar::class,
        Kategori::class,
        Pengarang::class,
        BukuPengarangCrossRef::class,
        AuditLog::class
    ],
    version = 1
)
abstract class DatabasePerpustakaan : RoomDatabase() {

    abstract fun bukuDao(): BukuDao
    abstract fun eksemplarDao(): EksemplarDao
    abstract fun kategoriDao(): KategoriDao

    @Transaction
    open suspend fun hapusKategori(
        kategoriId: Long,
        hapusBuku: Boolean
    ) {
        val dipinjam = eksemplarDao().jumlahDipinjam(kategoriId)

        if (dipinjam > 0) {
            throw IllegalStateException("Masih ada buku dipinjam")
        }

        if (hapusBuku) {
            bukuDao().softDeleteByKategori(
                kategoriId,
                System.currentTimeMillis()
            )
        } else {
            bukuDao().pindahkanTanpaKategori(kategoriId)
        }
    }
}