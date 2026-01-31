package com.example.revisiucp2.view.dialog

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun DialogKonfirmasiHapus(
    onHapus: () -> Unit,
    onBatal: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onBatal,
        title = { Text("Konfirmasi") },
        text = {
            Text("Apakah buku dalam kategori akan ikut dihapus?")
        },
        confirmButton = {
            Button(onClick = onHapus) {
                Text("Hapus")
            }
        },
        dismissButton = {
            TextButton(onClick = onBatal) {
                Text("Batal")
            }
        }
    )
}