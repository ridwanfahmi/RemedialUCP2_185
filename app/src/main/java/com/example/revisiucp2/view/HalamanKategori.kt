package com.example.revisiucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.revisiucp2.view.dialog.DialogKonfirmasiHapus
import com.example.revisiucp2.viewmodel.KategoriViewModel
import com.example.revisiucp2.viewmodel.provider.PenyediaViewModelProvider

@Composable
fun HalamanKategori(
    kembali: () -> Unit,
    viewModel: KategoriViewModel = viewModel(
        factory = PenyediaViewModelProvider.provide()
    )
) {
    var tampilDialog by remember { mutableStateOf(false) }
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            AppBar(
                judul = "Kategori",
                onBack = kembali
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Button(
                onClick = { tampilDialog = true }
            ) {
                Text("Hapus Kategori")
            }

            Spacer(modifier = Modifier.height(16.dp))

            uiState.pesan?.let { pesan ->
                Text(
                    text = pesan,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }

    if (tampilDialog) {
        DialogKonfirmasiHapus(
            onHapus = {
                viewModel.hapusKategori(
                    kategoriId = 1L,
                    hapusBuku = true
                )
                tampilDialog = false
            },
            onBatal = { tampilDialog = false }
        )
    }
}
