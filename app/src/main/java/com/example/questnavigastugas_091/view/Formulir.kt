package com.example.questnavigastugas_091.view


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.questnavigastugas_091.R


@Composable
fun FormulirIsian(onDataSubmitted: (DataPeserta)-> Unit){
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

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        stringResource(R.string.header_formulir_pendaftaran),
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = dimensionResource(R.dimen.text_size_header_layar).value.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Blue),
            )
        },
        content = { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(paddingLayar)
                    .verticalScroll(androidx.compose.foundation.rememberScrollState())
                    .imePadding()
            ) {


