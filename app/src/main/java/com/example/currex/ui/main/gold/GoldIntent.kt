package com.example.currex.ui.main.gold

sealed class GoldIntent {
    data object RefreshPressed : GoldIntent()
    data object RetryPressed : GoldIntent()
}
