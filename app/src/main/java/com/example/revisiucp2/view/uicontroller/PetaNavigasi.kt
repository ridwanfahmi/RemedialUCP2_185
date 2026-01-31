package com.example.revisiucp2.view.uicontroller

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.revisiucp2.view.HalamanHome
import com.example.revisiucp2.view.HalamanKategori
import com.example.revisiucp2.view.route.DestinasiHome
import com.example.revisiucp2.view.route.DestinasiKategori

@Composable
fun PetaNavigasi() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route
    ) {
        composable(DestinasiHome.route) {
            HalamanHome(
                keKategori = {
                    navController.navigate(DestinasiKategori.route)
                }
            )
        }

        composable(DestinasiKategori.route) {
            HalamanKategori(
                kembali = { navController.popBackStack() }
            )
        }
    }
}