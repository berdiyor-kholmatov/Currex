package com.example.currex.ui.main.currencylist

import android.util.Log
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currex.repository.CurrencyRepositoryInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.minutes


@HiltViewModel
class CurrencyListViewModel @Inject constructor(
    private val repository: CurrencyRepositoryInterface
): ViewModel() {
    private val _state = MutableStateFlow(CurrencyListState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeCurrencies().collect { currencies ->
                _state.update {
                    it.copy(currencies = currencies)
                }
            }

        }
        refresh()
    }
    fun onIntent(intent: CurrencyListIntent) {

    }
    fun refresh(){
        viewModelScope.launch {
            while(isActive){
                delay(5.minutes)
                repository.refreshCurrencyList()
            }
        }
    }

}
