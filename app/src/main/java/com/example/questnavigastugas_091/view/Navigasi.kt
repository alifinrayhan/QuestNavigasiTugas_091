package com.example.questnavigastugas_091.view

import android.window.SplashScreen
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

data class DataPeserta(
    val namaLengkap: String = "",
    val jenisKelamin: String = "Laki-Laki",
    val statusPerkawinan: String = "Lajang",
    val alamat: String = ""
)

object Destinasi {
    const val SPLASH = "splash"
    const val FORMULIR = "formulir"
    const val DETAIL = "detail"
}
@Composable
fun DataApp() {
    val navController = rememberNavController()
    var pesertaData by remember {mutableStateOf(DataPeserta())}

    NavHost(
        navController = navController,
        startDestination = Destinasi.SPLASH
    ) {
        composable(Destinasi.SPLASH) {
            SplashScreenUI(
                onNavigate = {
                    navController.navigate(Destinasi.FORMULIR) {
                        popUpTo(Destinasi.SPLASH) {inclusive = true}

                    }

                }
            )
        }
    }   composable(Destinasi.FORMULIR) {
        FormulirIsian(
            onDataSubmitted = {data ->
                pesertaData = data
                navController.navigate(Destinasi.DETAIL)
            }
        )
    }
    composable(Destinasi.DETAIL) {
        TampilData(
            data = pesertaData,
            onNavigasiBeranda = {
                navController.popBackStack(Destinasi.SPLASH, inclusive = true)
                navController.navigate(Destinasi.SPLASH)
            },
            onNavigasiFormulir = {
                navController.popBackStack()
            }
        )
    }
}
