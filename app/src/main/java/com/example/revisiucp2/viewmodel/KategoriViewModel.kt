package com.example.revisiucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.revisiucp2.repositori.RepositoriKategori
import com.example.revisiucp2.viewmodel.uiState.KategoriUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class KategoriViewModel(
    private val repositoriKategori: RepositoriKategori
) : ViewModel() {

    private val _uiState = MutableStateFlow(KategoriUiState())
    val uiState: StateFlow<KategoriUiState> = _uiState

    fun hapusKategori(
        kategoriId: Long,
        hapusBuku: Boolean
    ) {
        viewModelScope.launch {
            _uiState.value = KategoriUiState(isLoading = true)

            val hasil =
                repositoriKategori.hapusKategori(kategoriId, hapusBuku)

            _uiState.value =
                if (hasil.isSuccess) {
                    KategoriUiState(
                        pesan = "Kategori berhasil dihapus"
                    )
                } else {
                    KategoriUiState(
                        pesan = hasil.exceptionOrNull()?.message
                    )
                }
        }
    }
}