package com.mertalibas.kitapligimcompose

import kotlinx.serialization.Serializable

@Serializable
data object ListeRota

@Serializable
data class DetayRota(val kitapId: Int)

@Serializable
data object EkleRota
