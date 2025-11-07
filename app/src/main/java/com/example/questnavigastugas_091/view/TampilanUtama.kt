package com.example.questnavigastugas_091.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import com.example.questnavigastugas_091.R

@Composable
fun TampilanUtama(onNavigate: () -> Unit) {
    val paddingLayar = dimensionResource(R.dimen.padding_layar_utama)
    val spacingBesar = dimensionResource(R.dimen.spacing_vertical_besar)
    val spacingKecil = dimensionResource(R.dimen.spacing_antar_item_kecil)
    val cornerRadius = dimensionResource(R.dimen.corner_radius_default)

    Scaffold(
        content = {padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(paddingLayar),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center

            ){

            }
        }
    )
}