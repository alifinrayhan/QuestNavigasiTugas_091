package com.example.questnavigastugas_091.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


private val Any.spacing_antar_item_medium: Int
private val Any.button_formulir_pendaftaran: Int
private val Any.button_beranda: Int
private val Any.label_alamat: Int
private val Any.label_status_perkawinan: Int
private val Any.label_jenis_kelamin: Int
private val Any.label_nama_lengkap: Int
private val Any.text_size_header_layar: Int
private val Any.header_list_peserta: Int
private val ERROR.string: Any
private val Any.text_size_tombol: Int
private val Any.text_size_label_input: Int
private val Any.spacing_antar_item_kecil: Int
private val Any.corner_radius_default: Int
private val Any.tinggi_tombol_default: Int
private val Any.padding_layar_utama: Int
private val ERROR.dimen: Any

@Composable
fun TampilData(
    data: DataPeserta,
    onNavigasiBeranda: () -> Unit,
    onNavigasiFormulir: () -> Unit
) {
    val paddingLayar = dimensionResource(R.dimen.padding_layar_utama)
    val tinggiTombol = dimensionResource(R.dimen.tinggi_tombol_default)
    val cornerRadius = dimensionResource(R.dimen.corner_radius_default)
    val spacingKecil = dimensionResource(R.dimen.spacing_antar_item_kecil)
    val textSizeLabel = dimensionResource(R.dimen.text_size_label_input)
    val textSizeTombol = dimensionResource(R.dimen.text_size_tombol)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        stringResource(R.string.header_list_peserta),
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = dimensionResource(R.dimen.text_size_header_layar).value.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.LightGray),
            )
        },
        content = { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(paddingLayar),
            ) {
                // Menampilkan Data
                DetailItem(stringResource(R.string.label_nama_lengkap), data.namaLengkap, textSizeLabel)
                DetailItem(stringResource(R.string.label_jenis_kelamin), data.jenisKelamin, textSizeLabel)
                DetailItem(stringResource(R.string.label_status_perkawinan), data.statusPerkawinan, textSizeLabel)
                DetailItem(stringResource(R.string.label_alamat), data.alamat, textSizeLabel)

                Spacer(Modifier.weight(1f)) // Dorong tombol ke bawah

                // --- Tombol Beranda ---
                Button(
                    onClick = onNavigasiBeranda,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(tinggiTombol),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray),
                    shape = RoundedCornerShape(cornerRadius)
                ) {
                    Text(
                        stringResource(R.string.button_beranda),
                        fontSize = textSizeTombol.value.sp,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(Modifier.height(spacingKecil))

                // --- Tombol Formulir Pendaftaran ---
                Button(
                    onClick = onNavigasiFormulir,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(tinggiTombol),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Green.copy(alpha = 0.8f)),
                    shape = RoundedCornerShape(cornerRadius)
                ) {
                    Text(
                        stringResource(R.string.button_formulir_pendaftaran),
                        fontSize = textSizeTombol.value.sp,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    )
}

// Widget Pembantu untuk Item Detail
@Composable
fun DetailItem(label: String, value: String, textSize: androidx.compose.ui.unit.TextUnit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(label, fontWeight = FontWeight.Bold, fontSize = textSize.value.sp)
        Spacer(Modifier.height(dimensionResource(R.dimen.spacing_antar_item_kecil)))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(4.dp))
                .border(1.dp, Color.LightGray.copy(alpha = 0.5f), RoundedCornerShape(4.dp))
                .padding(horizontal = 10.dp, vertical = 10.dp)
        ) {
            Text(value, fontSize = textSize.value.sp, color = Color.Black)
        }
        Spacer(Modifier.height(dimensionResource(R.dimen.spacing_antar_item_medium)))
    }
}