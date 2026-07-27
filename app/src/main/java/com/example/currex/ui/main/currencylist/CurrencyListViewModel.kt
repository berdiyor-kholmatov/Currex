package com.example.currex.ui.main.currencylist

import android.util.Log
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currex.repository.CurrencyRepositoryInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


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


    }
    fun onIntent(intent: CurrencyListIntent) {

    }

}
