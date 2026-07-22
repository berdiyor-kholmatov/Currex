package com.example.currex.ui.main.currencylist

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currex.repository.CurrexRepository
import com.example.currex.repository.CurrexRepositoryInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class CurrencyListViewModel @Inject constructor(
    private val repository: CurrexRepositoryInterface
): ViewModel() {
    private val _state = MutableStateFlow(CurrencyListState()).also {
        viewModelScope.launch {

            val currencies = repository.getCurrencies()
            Log.d("ddd", currencies.toString())
            it.update { currencyList ->
                currencyList.copy(
                    currencies = currencies
                )
            }
        }
    }
    val state = _state.asStateFlow()


    fun onIntent(intent: CurrencyListIntent) {

    }

}