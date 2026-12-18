package com.mertalibas.kitapligimcompose.ekranlar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.mertalibas.kitapligimcompose.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EkleEkrani(
    turler: List<String>,
    onGeriDon: () -> Unit,
    onKaydet: (ad: String, yazar: String, tur: String, sayfaSayisi: Int) -> Unit
) {
    var ad by rememberSaveable { mutableStateOf("") }
    var yazar by rememberSaveable { mutableStateOf("") }
    var sayfaSayisiMetni by rememberSaveable { mutableStateOf("") }
    var seciliTur by rememberSaveable { mutableStateOf(turler.firstOrNull().orEmpty()) }
    var sayfaHataVar by rememberSaveable { mutableStateOf(false) }

    val kaydetEtkin = ad.isNotBlank() && yazar.isNotBlank()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.ekle_baslik)) },
                navigationIcon = {
                    TextButton(onClick = onGeriDon) {
                        Text(text = stringResource(R.string.geri_don))
                    }
                }
            )
        }
    ) { icBosluk ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(icBosluk)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = ad,
                onValueChange = { ad = it },
                label = { Text(text = stringResource(R.string.kitap_adi_label)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = yazar,
                onValueChange = { yazar = it },
                label = { Text(text = stringResource(R.string.yazar_label)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = sayfaSayisiMetni,
                onValueChange = { yeni ->
                    sayfaSayisiMetni = yeni
                    sayfaHataVar = false
                },
                label = { Text(text = stringResource(R.string.sayfa_sayisi_label)) },
                isError = sayfaHataVar,
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            if (sayfaHataVar) {
                Text(
                    text = stringResource(R.string.ekle_sayfa_hatasi),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Text(
                text = stringResource(R.string.tur_sec_label),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(top = 4.dp)
            )

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                turler.forEach { tur ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = (tur == seciliTur),
                                onClick = { seciliTur = tur },
                                role = Role.RadioButton
                            )
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = (tur == seciliTur),
                            onClick = null
                        )
                        Text(
                            text = tur,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }

            Button(
                onClick = {
                    val sayfa = sayfaSayisiMetni.trim().toIntOrNull()
                    if (sayfa == null || sayfa !in 1..5000) {
                        sayfaHataVar = true
                    } else {
                        sayfaHataVar = false
                        onKaydet(ad.trim(), yazar.trim(), seciliTur, sayfa)
                    }
                },
                enabled = kaydetEtkin,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Text(text = stringResource(R.string.kaydet))
            }
        }
    }
}
