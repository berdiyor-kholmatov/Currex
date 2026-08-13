package com.example.currex.ui.main.atms

sealed class AtmsIntent {
    data class SearchChanged(val query: String) : AtmsIntent()
    data class BankChanged(val bankId: Int?) : AtmsIntent()
    data class AtmPressed(val atmId: Int) : AtmsIntent()
    data class LoadNearest(val latitude: Double, val longitude: Double) : AtmsIntent()
    data class LocationError(val message: String) : AtmsIntent()
    data object LocationLoading : AtmsIntent()
    data object RefreshPressed : AtmsIntent()
    data object RefreshPulled : AtmsIntent()
    data object RetryPressed : AtmsIntent()
}
