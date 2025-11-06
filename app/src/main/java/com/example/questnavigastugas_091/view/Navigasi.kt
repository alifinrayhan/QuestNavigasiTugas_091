package com.example.questnavigastugas_091.view

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

data class DataPeserta(
    val namaLengkap: String = "",
    val jenisKelamin: String = "Laki-Laki",
    val statusPerkawinan: String = "Lajang",
    val alamat: String = ""
)

