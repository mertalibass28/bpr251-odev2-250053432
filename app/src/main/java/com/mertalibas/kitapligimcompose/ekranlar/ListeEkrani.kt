package com.mertalibas.kitapligimcompose.ekranlar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mertalibas.kitapligimcompose.Kitap
import com.mertalibas.kitapligimcompose.R
import com.mertalibas.kitapligimcompose.bilesenler.KitapKarti

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListeEkrani(
    kitaplar: List<Kitap>,
    turler: List<String>,
    seciliTur: String?,
    onTurSecildi: (String?) -> Unit,
    onKitapSecildi: (Int) -> Unit,
    onEkleTiklandi: () -> Unit
) {
    val okunduSayisi = kitaplar.count { it.okunduMu }
    val toplamOkunanSayfa = kitaplar.sumOf { it.okunanSayfa }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.liste_baslik)) }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onEkleTiklandi) {
                Text(
                    text = stringResource(R.string.kitap_ekle),
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        },
        bottomBar = {
            Surface(
                tonalElevation = 3.dp,
                color = MaterialTheme.colorScheme.surfaceContainer
            ) {
                Text(
                    text = stringResource(R.string.kimlik_satiri),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(vertical = 10.dp, horizontal = 16.dp)
                )
            }
        }
    ) { icBosluk ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(icBosluk)
        ) {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    TurFiltreDugmesi(
                        etiket = stringResource(R.string.tur_tumu),
                        seciliMi = seciliTur == null,
                        onTiklandi = { onTurSecildi(null) }
                    )
                }
                items(turler) { tur ->
                    TurFiltreDugmesi(
                        etiket = tur,
                        seciliMi = seciliTur == tur,
                        onTiklandi = { onTurSecildi(tur) }
                    )
                }
            }

            Text(
                text = stringResource(
                    R.string.ozet_satiri,
                    kitaplar.size,
                    okunduSayisi,
                    toplamOkunanSayfa
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            )

            if (kitaplar.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.bos_liste),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(
                        start = 16.dp,
                        end = 16.dp,
                        top = 8.dp,
                        bottom = 88.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(
                        items = kitaplar,
                        key = { it.id }
                    ) { kitap ->
                        KitapKarti(
                            kitap = kitap,
                            onTiklandi = { onKitapSecildi(kitap.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TurFiltreDugmesi(
    etiket: String,
    seciliMi: Boolean,
    onTiklandi: () -> Unit
) {
    if (seciliMi) {
        Button(onClick = onTiklandi) {
            Text(text = etiket)
        }
    } else {
        OutlinedButton(onClick = onTiklandi) {
            Text(text = etiket)
        }
    }
}
