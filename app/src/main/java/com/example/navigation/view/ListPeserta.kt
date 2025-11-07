package com.example.navigation.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navigation.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListPeserta(
    onHomeClick: () -> Unit,
    onFormulirClick: () -> Unit
) {
    val items = listOf(
        Pair(stringResource(id = R.string.label_nama_lengkap), "Asep Kasep"),
        Pair(stringResource(id = R.string.label_jenis_kelamin), "Laki-Laki"),
        Pair(stringResource(id = R.string.label_status), "Lajang"),
        Pair(stringResource(id = R.string.label_alamat), "Bandung")
    )

}
