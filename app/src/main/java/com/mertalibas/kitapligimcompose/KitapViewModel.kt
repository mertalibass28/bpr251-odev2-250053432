package com.mertalibas.kitapligimcompose

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class KitapViewModel : ViewModel() {

    val turler: List<String> = listOf(
        "Roman",
        "Bilim Kurgu",
        "Tarih",
        "Felsefe"
    )

    private val _kitaplar = mutableStateListOf(
        Kitap(
            id = 1,
            ad = "Kürk Mantolu Madonna",
            yazar = "Sabahattin Ali",
            tur = "Roman",
            sayfaSayisi = 160,
            okunanSayfa = 160,
            puan = 5
        ),
        Kitap(
            id = 2,
            ad = "Suç ve Ceza",
            yazar = "Fyodor Dostoyevski",
            tur = "Roman",
            sayfaSayisi = 687,
            okunanSayfa = 240,
            puan = null
        ),
        Kitap(
            id = 3,
            ad = "Dune",
            yazar = "Frank Herbert",
            tur = "Bilim Kurgu",
            sayfaSayisi = 712,
            okunanSayfa = 0,
            puan = null
        ),
        Kitap(
            id = 4,
            ad = "Vakıf",
            yazar = "Isaac Asimov",
            tur = "Bilim Kurgu",
            sayfaSayisi = 296,
            okunanSayfa = 120,
            puan = null
        ),
        Kitap(
            id = 5,
            ad = "Sapiens",
            yazar = "Yuval Noah Harari",
            tur = "Tarih",
            sayfaSayisi = 412,
            okunanSayfa = 412,
            puan = 4
        ),
        Kitap(
            id = 6,
            ad = "Nutuk",
            yazar = "Mustafa Kemal Atatürk",
            tur = "Tarih",
            sayfaSayisi = 543,
            okunanSayfa = 300,
            puan = null
        ),
        Kitap(
            id = 7,
            ad = "Sofie'nin Dünyası",
            yazar = "Jostein Gaarder",
            tur = "Felsefe",
            sayfaSayisi = 592,
            okunanSayfa = 0,
            puan = null
        ),
        Kitap(
            id = 8,
            ad = "Meditasyonlar",
            yazar = "Marcus Aurelius",
            tur = "Felsefe",
            sayfaSayisi = 224,
            okunanSayfa = 224,
            puan = 5
        )
    )
    val kitaplar: List<Kitap>
        get() = _kitaplar

    private var sonrakiId: Int = 9

    private val _seciliTur = mutableStateOf<String?>(null)
    val seciliTur: State<String?> = _seciliTur

    val filtrelenmisKitaplar: List<Kitap>
        get() {
            val tur = _seciliTur.value
            return if (tur == null) {
                _kitaplar
            } else {
                _kitaplar.filter { it.tur == tur }
            }
        }

    fun turSec(tur: String?) {
        _seciliTur.value = tur
    }

    fun kitapBul(id: Int): Kitap? {
        return _kitaplar.find { it.id == id }
    }

    fun kitapEkle(
        ad: String,
        yazar: String,
        tur: String,
        sayfaSayisi: Int
    ): Int {
        val yeniId = sonrakiId
        sonrakiId += 1
        val yeniKitap = Kitap(
            id = yeniId,
            ad = ad.trim(),
            yazar = yazar.trim(),
            tur = tur,
            sayfaSayisi = sayfaSayisi,
            okunanSayfa = 0,
            puan = null
        )
        _kitaplar.add(yeniKitap)
        return yeniId
    }

    fun okunanSayfayiGuncelle(id: Int, yeniSayfa: Int) {
        val sira = _kitaplar.indexOfFirst { it.id == id }
        if (sira == -1) return
        val eski = _kitaplar[sira]
        val sinirliSayfa = yeniSayfa.coerceIn(0, eski.sayfaSayisi)
        val guncelPuan = if (sinirliSayfa < eski.sayfaSayisi) null else eski.puan
        _kitaplar[sira] = eski.copy(
            okunanSayfa = sinirliSayfa,
            puan = guncelPuan
        )
    }

    fun puanVer(id: Int, puan: Int) {
        val sira = _kitaplar.indexOfFirst { it.id == id }
        if (sira == -1) return
        val eski = _kitaplar[sira]
        if (!eski.okunduMu) return
        val sinirliPuan = puan.coerceIn(1, 5)
        _kitaplar[sira] = eski.copy(puan = sinirliPuan)
    }

    fun kitapSil(id: Int) {
        val sira = _kitaplar.indexOfFirst { it.id == id }
        if (sira != -1) {
            _kitaplar.removeAt(sira)
        }
    }
}
