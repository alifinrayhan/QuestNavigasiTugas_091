package com.example.questnavigastugas_091.view


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.questnavigastugas_091.R
import kotlinx.coroutines.launch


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
                Text(stringResource(R.string.label_nama_lengkap), fontWeight = FontWeight.Bold, fontSize = textSizeLabel.value.sp)
                Spacer(Modifier.height(spacingKecil))
                TextField(
                    value = namaLengkap,
                    onValueChange = { namaLengkap = it },
                    placeholder = { Text(stringResource(R.string.hint_nama_lengkap), color = Color.LightGray) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedIndicatorColor = Color.Black,
                        unfocusedIndicatorColor = Color.LightGray,
                        cursorColor = Color.Black
                    ),
                )
                Spacer(Modifier.height(spacingMedium))

                
                Text(stringResource(R.string.label_jenis_kelamin), fontWeight = FontWeight.Bold, fontSize = textSizeLabel.value.sp)
                Spacer(Modifier.height(spacingKecil))
                Column(Modifier.fillMaxWidth()) {
                    jenisKelaminOptions.forEach { text ->
                        RadioOptionItem(
                            text = text,
                            selected = (text == jenisKelamin),
                            onSelect = { jenisKelamin = text },
                            primaryColor = Color.Red,
                            fontSize = dimensionResource(R.dimen.text_size_radio_button).value.sp
                        )
                    }
                }
                Spacer(Modifier.height(spacingMedium))

                // --- STATUS PERKAWINAN ---
                Text(stringResource(R.string.label_status_perkawinan), fontWeight = FontWeight.Bold, fontSize = textSizeLabel.value.sp)
                Spacer(Modifier.height(spacingKecil))
                Column(Modifier.fillMaxWidth()) {
                    statusPerkawinanOptions.forEach { text ->
                        RadioOptionItem(
                            text = text,
                            selected = (text == statusPerkawinan),
                            onSelect = { statusPerkawinan = text },
                            primaryColor = Color.Red,
                            fontSize = dimensionResource(R.dimen.text_size_radio_button).value.sp
                        )
                    }
                }
                Spacer(Modifier.height(spacingMedium))


                Text(stringResource(R.string.label_alamat), fontWeight = FontWeight.Bold, fontSize = textSizeLabel.value.sp)
                Spacer(Modifier.height(spacingKecil))
                TextField(
                    value = alamat,
                    onValueChange = { alamat = it },
                    placeholder = { Text(stringResource(R.string.hint_alamat), color = Color.LightGray) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedIndicatorColor = Color.Black,
                        unfocusedIndicatorColor = Color.LightGray,
                        cursorColor = Color.Red
                    )
                )
                Spacer(Modifier.height(spacingMedium)) // Tambahkan spasi 20dp


                Button(
                    onClick = {
                        if (namaLengkap.isBlank() || alamat.isBlank()) {
                            scope.launch {
                                snackbarHostState.showSnackbar(stringResource(R.string.validasi_semua_kolom_harus_diisi))
                            }
                        } else {
                            val data = DataPeserta(
                                namaLengkap = namaLengkap,
                                jenisKelamin = jenisKelamin,
                                statusPerkawinan = statusPerkawinan,
                                alamat = alamat
                            )
                            onDataSubmitted(data)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(dimensionResource(R.dimen.tinggi_tombol_default)),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Blue),
                    shape = RoundedCornerShape(cornerRadius)
                ) {
                    Text(
                        stringResource(R.string.button_submit),
                        fontSize = dimensionResource(R.dimen.text_size_tombol).value.sp,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    )
}

@Composable
fun RadioOptionItem(text: String, selected: Boolean, onSelect: () -> Unit, primaryColor: Color, fontSize: androidx.compose.ui.unit.TextUnit) {
    Row(
        Modifier
            .fillMaxWidth()
            .selectable(
                selected = selected,
                onClick = onSelect
            )
            .padding(vertical = dimensionResource(R.dimen.spacing_antar_item_kecil)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = onSelect,
            colors = RadioButtonDefaults.colors(selectedColor = primaryColor)
        )
        Text(text = text, fontSize = fontSize)
    }
}

