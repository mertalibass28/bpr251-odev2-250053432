package com.mertalibas.kitapligimcompose.bilesenler

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mertalibas.kitapligimcompose.R
import com.mertalibas.kitapligimcompose.ui.theme.KitapligimComposeTheme

@Composable
fun PuanSecici(
    seciliPuan: Int?,
    etkin: Boolean,
    onPuanSecildi: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = stringResource(R.string.puan_baslik),
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            for (puan in 1..5) {
                val seciliMi = seciliPuan == puan
                if (seciliMi && etkin) {
                    Button(
                        onClick = { onPuanSecildi(puan) },
                        enabled = etkin,
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(text = "$puan ★")
                    }
                } else {
                    OutlinedButton(
                        onClick = { onPuanSecildi(puan) },
                        enabled = etkin,
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(text = "$puan")
                    }
                }
            }
        }
        if (!etkin) {
            Text(
                text = stringResource(R.string.puan_bilgi),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PuanSeciciEtkinPreview() {
    KitapligimComposeTheme {
        PuanSecici(
            seciliPuan = 4,
            etkin = true,
            onPuanSecildi = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun PuanSeciciPasifPreview() {
    KitapligimComposeTheme(darkTheme = true) {
        PuanSecici(
            seciliPuan = null,
            etkin = false,
            onPuanSecildi = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}
