package com.mertalibas.kitapligimcompose

data class Kitap(
    val id: Int,
    val ad: String,
    val yazar: String,
    val tur: String,
    val sayfaSayisi: Int,
    val okunanSayfa: Int = 0,
    val puan: Int? = null
) {
    val okunduMu: Boolean
        get() = okunanSayfa == sayfaSayisi

    val okumaYuzdesi: Int
        get() = if (sayfaSayisi > 0) okunanSayfa * 100 / sayfaSayisi else 0
}
