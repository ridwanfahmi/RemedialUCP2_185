package com.example.revisiucp2.viewmodel.uiState

import com.example.revisiucp2.room.Buku

data class HomeUiState(
    val daftarBuku: List<Buku> = emptyList(),
    val isLoading: Boolean = false,
    val pesanError: String? = null
)