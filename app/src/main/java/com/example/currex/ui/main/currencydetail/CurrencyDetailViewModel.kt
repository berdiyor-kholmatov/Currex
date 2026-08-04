package com.example.currex.ui.main.currencydetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currex.repository.CurrencyRepositoryInterface
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel(assistedFactory = CurrencyDetailViewModel.Factory::class)
class CurrencyDetailViewModel @AssistedInject constructor(
    private val repository: CurrencyRepositoryInterface,
    @Assisted val currency: String,
) : ViewModel() {

    private val _state = MutableStateFlow<CurrencyDetailState>(CurrencyDetailState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
//            repository.observeCurrencyDetail(currency).collect {currencyDetail ->
            repository.observeCurrencyDetail("USD").collect {currencyDetail ->
                _state.update {state ->
                    state.copy(
                        currency = currencyDetail.currency,
                        chart = currencyDetail.chart,
                        banks = currencyDetail.banks
                    )
                }
            }
        }
    }

    fun onIntent(intent: CurrencyDetailIntent) {

    }

    @AssistedFactory
    interface Factory {
        fun create(currency: String): CurrencyDetailViewModel
    }

}