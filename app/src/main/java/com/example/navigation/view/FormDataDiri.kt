package com.example.navigation.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navigation.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormDataDiri(
    onSubmitClick: () -> Unit
) {
    var textNama by remember { mutableStateOf("") }
    var textAlamat by remember { mutableStateOf("") }
    var textJK by remember { mutableStateOf("") }
    var textStatus by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }

    val genderList = listOf(
        stringResource(R.string.pilih_jk_laki),
        stringResource(R.string.pilih_jk_perempuan)
    )

    val statusList = listOf(
        stringResource(R.string.status_janda),
        stringResource(R.string.status_lajang),
        stringResource(R.string.status_duda)
    )

    val blueApp = Color(0xFF2196F3)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.judul_formulir),
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = blueApp
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(dimensionResource(id = R.dimen.padding_medium)),
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = textNama,
                onValueChange = { textNama = it },
                label = { Text(stringResource(R.string.label_nama_lengkap)) },
                placeholder = { Text(stringResource(R.string.hint_nama)) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                stringResource(R.string.label_jenis_kelamin),
                fontWeight = FontWeight.Bold
            )
            genderList.forEach { item ->
                Row(
                    Modifier
                        .selectable(
                            selected = textJK == item,
                            onClick = { textJK = item }
                        )
                        .padding(4.dp)
                ) {
                    RadioButton(selected = textJK == item, onClick = { textJK = item })
                    Text(item)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                stringResource(R.string.label_status),
                fontWeight = FontWeight.Bold
            )
            statusList.forEach { item ->
                Row(
                    Modifier
                        .selectable(
                            selected = textStatus == item,
                            onClick = { textStatus = item }
                        )
                        .padding(4.dp)
                ) {
                    RadioButton(selected = textStatus == item, onClick = { textStatus = item })
                    Text(item)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = textAlamat,
                onValueChange = { textAlamat = it },
                label = { Text(stringResource(R.string.label_alamat)) },
                placeholder = { Text(stringResource(R.string.hint_alamat)) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = blueApp),
                onClick = { showDialog = true }
            ) {
                Text(
                    stringResource(R.string.submit),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        // 🟦 Pop-up Dialog
        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = {
                    Text(
                        text = "Data Pendaftaran",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                },
                text = {
                    Column {
                        Text("Nama : $textNama")
                        Text("Gender : $textJK")
                        Text("Status : $textStatus")
                        Text("Alamat : $textAlamat")
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            onSubmitClick()
                            showDialog = false
                        }
                    ) {
                        Text(
                            text = "OK",
                            color = blueApp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                containerColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            )
        }
    }
}
