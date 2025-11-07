package com.example.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navigation.view.FormDataDiri
import com.example.navigation.view.ListPeserta
import com.example.navigation.view.HalamanAwal

enum class Navigasi {
    SelamatDatang,
    ListPeserta,
    Formulir
}

@Composable
fun DataApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    Scaffold { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Navigasi.SelamatDatang.name,
            modifier = modifier.padding(innerPadding)
        ) {

            // Halaman 1: Selamat Datang
            composable(route = Navigasi.SelamatDatang.name) {
                HalamanAwal(
                    onSubmitClick = {
                        navController.navigate(Navigasi.ListPeserta.name)
                    }
                )
            }

            // Halaman 2: List Peserta
            composable(route = Navigasi.ListPeserta.name) {
                ListPeserta(
                    onHomeClick = {
                        navController.navigate(Navigasi.SelamatDatang.name)
                    },
                    onFormulirClick = {
                        navController.navigate(Navigasi.Formulir.name)
                    }
                )
            }

            // Halaman 3: Formulir Pendaftaran
            composable(route = Navigasi.Formulir.name) {
                FormDataDiri(
                    onSubmitClick = {
                        navController.navigate(Navigasi.ListPeserta.name)
                    }
                )
            }
        }
    }
}
