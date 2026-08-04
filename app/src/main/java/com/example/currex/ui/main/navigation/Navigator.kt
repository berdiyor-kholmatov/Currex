package com.example.currex.ui.main.navigation

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList

object Navigator {
    val backStack: SnapshotStateList<Any> = mutableStateListOf(Route.CurrencyList)

    fun navigateTo(destination: Any){
        backStack.add(destination)
    }
    fun goBack(){
        if (backStack.size != 1) {
            backStack.removeLastOrNull()
        }
    }
}