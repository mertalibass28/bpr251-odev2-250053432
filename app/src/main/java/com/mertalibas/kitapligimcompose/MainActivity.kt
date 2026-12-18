package com.mertalibas.kitapligimcompose

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mertalibas.kitapligimcompose.ui.theme.KitapligimComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Log.d("ODEV", getString(R.string.kimlik_satiri))
        setContent {
            KitapligimComposeTheme {
                KitapligimNavHost()
            }
        }
    }
}
