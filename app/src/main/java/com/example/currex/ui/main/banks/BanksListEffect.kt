package com.example.currex.ui.main.banks

sealed class BanksListEffect {
    data class NavigateToBankBranches(val bankId: Int) : BanksListEffect()
    data class ShowMessage(val message: String) : BanksListEffect()
}
