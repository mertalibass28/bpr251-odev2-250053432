package com.mertalibas.kitapligimcompose.ekranlar

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.mertalibas.kitapligimcompose.Kitap
import com.mertalibas.kitapligimcompose.R
import com.mertalibas.kitapligimcompose.bilesenler.PuanSecici

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetayEkrani(
    kitap: Kitap?,
    onGeriDon: () -> Unit,
    onSayfaGuncelle: (Int) -> Unit,
    onPuanSecildi: (Int) -> Unit,
    onSilTiklandi: () -> Unit
) {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.detay_baslik)) },
                navigationIcon = {
                    TextButton(onClick = onGeriDon) {
                        Text(text = stringResource(R.string.geri_don))
                    }
                }
            )
        }
    ) { icBosluk ->
        if (kitap == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(icBosluk)
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.kitap_bulunamadi),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.error
                )
            }
            return@Scaffold
        }

        val yuzde = kitap.okumaYuzdesi
        val durumMesaji = when {
            kitap.okunanSayfa == 0 -> stringResource(R.string.durum_basla)
            yuzde < 50 -> stringResource(R.string.durum_guzel)
            yuzde < 100 -> stringResource(R.string.durum_yari)
            else -> stringResource(R.string.durum_bitti)
        }

        var girilenSayfa by rememberSaveable(kitap.id) {
            mutableStateOf(kitap.okunanSayfa.toString())
        }
        var sayfaHataVar by rememberSaveable(kitap.id) { mutableStateOf(false) }

        val paylasMetni = stringResource(R.string.paylas_metni, kitap.ad, kitap.yazar)
        val paylasSeciciBaslik = stringResource(R.string.paylas_secici)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(icBosluk)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = kitap.ad,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = stringResource(R.string.yazar_etiketi, kitap.yazar),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = stringResource(R.string.tur_etiketi, kitap.tur),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = stringResource(R.string.toplam_sayfa_etiketi, kitap.sayfaSayisi),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = stringResource(
                            R.string.sayfa_durumu,
                            kitap.okunanSayfa,
                            kitap.sayfaSayisi,
                            yuzde
                        ),
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = durumMesaji,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = girilenSayfa,
                    onValueChange = { yeni ->
                        girilenSayfa = yeni
                        sayfaHataVar = false
                    },
                    label = { Text(text = stringResource(R.string.okunan_sayfa_label)) },
                    isError = sayfaHataVar,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
                if (sayfaHataVar) {
                    Text(
                        text = stringResource(R.string.sayfa_guncelleme_hatasi, kitap.sayfaSayisi),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }
                Button(
                    onClick = {
                        val sayi = girilenSayfa.trim().toIntOrNull()
                        if (sayi == null || sayi !in 0..kitap.sayfaSayisi) {
                            sayfaHataVar = true
                        } else {
                            sayfaHataVar = false
                            onSayfaGuncelle(sayi)
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = stringResource(R.string.guncelle))
                }
            }

            PuanSecici(
                seciliPuan = kitap.puan,
                etkin = kitap.okunduMu,
                onPuanSecildi = onPuanSecildi
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        val sendIntent = Intent(Intent.ACTION_SEND).apply {
                            putExtra(Intent.EXTRA_TEXT, paylasMetni)
                            type = "text/plain"
                        }
                        val chooser = Intent.createChooser(sendIntent, paylasSeciciBaslik)
                        context.startActivity(chooser)
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = stringResource(R.string.paylas))
                }
                Button(
                    onClick = onSilTiklandi,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = stringResource(R.string.sil))
                }
            }
        }
    }
}
