package com.mertalibas.kitapligimcompose.bilesenler

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mertalibas.kitapligimcompose.Kitap
import com.mertalibas.kitapligimcompose.R
import com.mertalibas.kitapligimcompose.ui.theme.KitapligimComposeTheme

@Composable
fun KitapKarti(
    kitap: Kitap,
    onTiklandi: () -> Unit,
    modifier: Modifier = Modifier
) {
    val durumMetni = when {
        kitap.okunduMu -> {
            val puan = kitap.puan
            if (puan != null && puan > 0) {
                val yildizlar = "★".repeat(puan)
                stringResource(R.string.okundu_puanli, yildizlar)
            } else {
                stringResource(R.string.okundu_etiketi)
            }
        }
        kitap.okunanSayfa == 0 -> stringResource(R.string.henuz_baslanmadi)
        else -> stringResource(
            R.string.sayfa_durumu,
            kitap.okunanSayfa,
            kitap.sayfaSayisi,
            kitap.okumaYuzdesi
        )
    }

    Card(
        onClick = onTiklandi,
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = kitap.ad,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = kitap.tur,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Text(
                text = kitap.yazar,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = durumMetni,
                style = MaterialTheme.typography.bodySmall,
                color = if (kitap.okunduMu) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun KitapKartiYarimPreview() {
    KitapligimComposeTheme {
        KitapKarti(
            kitap = Kitap(
                id = 2,
                ad = "Suç ve Ceza",
                yazar = "Fyodor Dostoyevski",
                tur = "Roman",
                sayfaSayisi = 687,
                okunanSayfa = 240
            ),
            onTiklandi = {},
            modifier = Modifier.padding(12.dp)
        )
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun KitapKartiOkunduKaranlikPreview() {
    KitapligimComposeTheme(darkTheme = true) {
        KitapKarti(
            kitap = Kitap(
                id = 1,
                ad = "Kürk Mantolu Madonna",
                yazar = "Sabahattin Ali",
                tur = "Roman",
                sayfaSayisi = 160,
                okunanSayfa = 160,
                puan = 5
            ),
            onTiklandi = {},
            modifier = Modifier.padding(12.dp)
        )
    }
}
