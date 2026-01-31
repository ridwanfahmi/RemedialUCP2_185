package com.example.revisiucp2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.revisiucp2.ui.theme.Revisiucp2Theme
import com.example.revisiucp2.view.uicontroller.PetaNavigasi

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            Revisiucp2Theme {
                PetaNavigasi()
            }
        }
    }
}
