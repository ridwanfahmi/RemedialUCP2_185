package com.example.revisiucp2.viewmodel.provider

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.revisiucp2.repositori.ContainerApp
import com.example.revisiucp2.viewmodel.HomeViewModel
import com.example.revisiucp2.viewmodel.KategoriViewModel

class PenyediaViewModel(
    private val container: ContainerApp
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        when {
            modelClass.isAssignableFrom(HomeViewModel::class.java) ->
                HomeViewModel(container.repositoriBuku) as T

            modelClass.isAssignableFrom(KategoriViewModel::class.java) ->
                KategoriViewModel(container.repositoriKategori) as T

            else ->
                throw IllegalArgumentException(
                    "ViewModel ${modelClass.name} tidak terdaftar"
                )
        }
}

object PenyediaViewModelProvider {

    lateinit var container: ContainerApp

    fun provide(): PenyediaViewModel =
        PenyediaViewModel(container)
}
