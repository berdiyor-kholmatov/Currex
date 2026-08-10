package com.example.currex.ui.main.banks

sealed class BanksListIntent {
    data class SearchChanged(val query: String) : BanksListIntent()
    data class RegionChanged(val region: String) : BanksListIntent()
    data class BankChanged(val bank: String) : BanksListIntent()
    data class BankPressed(val bankId: Int) : BanksListIntent()
    data object RefreshPressed : BanksListIntent()
    data object RefreshPulled : BanksListIntent()
    data object RetryPressed : BanksListIntent()
}
