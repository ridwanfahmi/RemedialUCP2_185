package com.example.revisiucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.revisiucp2.repositori.RepositoriBuku
import com.example.revisiucp2.viewmodel.uiState.HomeUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repositoriBuku: RepositoriBuku
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    fun muatBuku(kategoriId: Long) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                val buku =
                    repositoriBuku.getBukuByKategoriRecursive(kategoriId)

                _uiState.value = HomeUiState(
                    daftarBuku = buku,
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = HomeUiState(
                    isLoading = false,
                    pesanError = e.message
                )
            }
        }
    }
}