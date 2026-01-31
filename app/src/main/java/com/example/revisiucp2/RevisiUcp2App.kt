package com.example.revisiucp2

import android.app.Application
import com.example.revisiucp2.repositori.ContainerApp
import com.example.revisiucp2.viewmodel.provider.PenyediaViewModelProvider

class RevisiUcp2App : Application() {

    override fun onCreate() {
        super.onCreate()

        PenyediaViewModelProvider.container =
            ContainerApp(this)
    }
}