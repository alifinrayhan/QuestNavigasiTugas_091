package com.example.questnavigastugas_091.view

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.questnavigastugas_091.R

@Composable
fun FormulirIsian(onDataSubmitted: (DataPeserta)-> Unit) {
    var namaLengkap by remember { mutableStateOf("") }
    var jenisKelamin by remember { mutableStateOf(stringResource(R.string.radio_laki_laki)) }
    val jenisKelaminOptions = listOf(stringResource(R.string.radio_laki_laki), stringResource(R.string.radio_perempuan))
    var statusPerkawinan by remember { mutableStateOf(stringResource(R.string.radio_lajang)) }
    val statusPerkawinanOptions = listOf(stringResource(R.string.radio_janda), stringResource(R.string.radio_lajang), stringResource(R.string.radio_duda))
    var alamat by remember { mutableStateOf("") }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val paddingLayar = dimensionResource(R.dimen.padding_layar_utama)
    val spacingMedium = dimensionResource(R.dimen.spacing_antar_item_medium)
    val spacingKecil = dimensionResource(R.dimen.spacing_antar_item_kecil)
    val cornerRadius = dimensionResource(R.dimen.corner_radius_default)
    val textSizeLabel = dimensionResource(R.dimen.text_size_label_input)
}