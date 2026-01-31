package com.example.revisiucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.revisiucp2.viewmodel.HomeViewModel
import com.example.revisiucp2.viewmodel.provider.PenyediaViewModel
import com.example.revisiucp2.viewmodel.provider.PenyediaViewModelProvider
import com.example.revisiucp2.viewmodel.uiState.HomeUiState

@Composable
fun HalamanHome(
    keKategori: () -> Unit,
    viewModel: HomeViewModel = viewModel(factory = PenyediaViewModelProvider.provide())
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = { AppBar("Daftar Buku") },
        floatingActionButton = {
            FloatingActionButton(onClick = keKategori) {
                Text("Kategori")
            }
        }
    ) { padding ->
        KontenHome(uiState, Modifier.padding(padding))
    }
}

@Composable
fun KontenHome(
    state: HomeUiState,
    modifier: Modifier = Modifier
) {
    when {
        state.isLoading -> {
            CircularProgressIndicator()
        }

        state.pesanError != null -> {
            Text("Error: ${state.pesanError}")
        }

        else -> {
            LazyColumn(modifier.padding(16.dp)) {
                items(state.daftarBuku) {
                    Text(it.judul)
                    Divider()
                }
            }
        }
    }
}