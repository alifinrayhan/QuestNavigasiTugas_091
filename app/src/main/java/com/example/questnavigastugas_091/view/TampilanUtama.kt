package com.example.questnavigastugas_091.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
                Text(
                    text = stringResource(R.string.splash_selamat_datang),
                    fontSize = dimensionResource(R.dimen.text_size_splash_selamat_datang).value.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(spacingBesar))

                Card(
                    modifier = Modifier.wrapContentSize(),
                    shape = RoundedCornerShape(cornerRadius),
                    colors = CardDefaults.cardColors(containerColor = Color.Green.copy(alpha = 0.5f))

                ){
                    Image(
                        painter = painterResource(id = R.drawable.logo),
                        contentDescription = stringResource(R.string.deskripsi_logo),
                        modifier = Modifier.size(200.dp).padding(paddingLayar)

                    )
                }
                Spacer(modifier = Modifier.height(spacingBesar))

                Text(stringResource(R.string.splash_nama), fontSize = dimensionResource(R.dimen.text_size_nama_nim).value.sp)
                Text(stringResource(R.string.splash_nim), fontSize = dimensionResource(R.dimen.text_size_radio_button).value.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_logo_nama_splash)))

                Button(
                    onClick = onNavigate,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(dimensionResource(R.dimen.tinggi_tombol_default)),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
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