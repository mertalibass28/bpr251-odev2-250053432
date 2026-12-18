package com.mertalibas.kitapligimcompose

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.mertalibas.kitapligimcompose.ekranlar.DetayEkrani
import com.mertalibas.kitapligimcompose.ekranlar.EkleEkrani
import com.mertalibas.kitapligimcompose.ekranlar.ListeEkrani

@Composable
fun KitapligimNavHost(
    viewModel: KitapViewModel = viewModel()
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ListeRota
    ) {
        composable<ListeRota> {
            ListeEkrani(
                kitaplar = viewModel.filtrelenmisKitaplar,
                turler = viewModel.turler,
                seciliTur = viewModel.seciliTur.value,
                onTurSecildi = { tur -> viewModel.turSec(tur) },
                onKitapSecildi = { kitapId ->
                    navController.navigate(DetayRota(kitapId = kitapId))
                },
                onEkleTiklandi = {
                    navController.navigate(EkleRota)
                }
            )
        }

        composable<DetayRota> { backStackEntry ->
            val rota = backStackEntry.toRoute<DetayRota>()
            val kitap = viewModel.kitapBul(rota.kitapId)
            DetayEkrani(
                kitap = kitap,
                onGeriDon = { navController.popBackStack() },
                onSayfaGuncelle = { yeniSayfa ->
                    viewModel.okunanSayfayiGuncelle(rota.kitapId, yeniSayfa)
                },
                onPuanSecildi = { puan ->
                    viewModel.puanVer(rota.kitapId, puan)
                },
                onSilTiklandi = {
                    viewModel.kitapSil(rota.kitapId)
                    navController.popBackStack()
                }
            )
        }

        composable<EkleRota> {
            EkleEkrani(
                turler = viewModel.turler,
                onGeriDon = { navController.popBackStack() },
                onKaydet = { ad, yazar, tur, sayfaSayisi ->
                    val yeniId = viewModel.kitapEkle(
                        ad = ad,
                        yazar = yazar,
                        tur = tur,
                        sayfaSayisi = sayfaSayisi
                    )
                    navController.navigate(DetayRota(kitapId = yeniId)) {
                        popUpTo<EkleRota> { inclusive = true }
                    }
                }
            )
        }
    }
}
