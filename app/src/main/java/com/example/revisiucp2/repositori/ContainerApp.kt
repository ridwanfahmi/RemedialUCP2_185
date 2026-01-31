package com.example.revisiucp2.repositori

import android.content.Context
import androidx.room.Room
import com.example.revisiucp2.room.DatabasePerpustakaan

class ContainerApp(context: Context) {

    private val database: DatabasePerpustakaan =
        Room.databaseBuilder(
            context,
            DatabasePerpustakaan::class.java,
            "perpustakaan_db"
        ).build()

    val repositoriBuku: RepositoriBuku by lazy {
        RepositoriBuku(database)
    }

    val repositoriKategori: RepositoriKategori by lazy {
        RepositoriKategori(database)
    }
}