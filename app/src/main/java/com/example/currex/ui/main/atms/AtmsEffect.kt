package com.example.currex.ui.main.atms

sealed class AtmsEffect {
    data class NavigateToAtmDetail(val atmId: Int) : AtmsEffect()
    data class ShowMessage(val message: String) : AtmsEffect()
}
