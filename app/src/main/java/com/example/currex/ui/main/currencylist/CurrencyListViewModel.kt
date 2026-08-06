package com.example.currex.ui.main.currencylist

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
) : ViewModel() {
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
        viewModelScope.launch {
            repository.observeLastSyncTime().collect { lastRefresh ->
                _state.update {
                    it.copy(lastRefresh = lastRefresh)
                }
            }
        }
        refresh()
    }

    fun onIntent(intent: CurrencyListIntent) {
        when (intent) {
            is CurrencyListIntent.SearchChanged -> {
                _state.update { state ->
                    state.copy(searchQuery = intent.query)
                }
            }

            is CurrencyListIntent.RefreshPulled -> {
                viewModelScope.launch {
                    _state.update { state ->
                        state.copy(refreshing = true)
                    }
                    refreshOnce()
                    _state.update { state ->
                        state.copy(refreshing = false)
                    }
                }
            }

            CurrencyListIntent.RefreshPressed,
            CurrencyListIntent.RetryPressed -> {
                refreshOnce()
            }
        }
    }

    fun refresh() {
        viewModelScope.launch {
            while (isActive) {
                delay(5.minutes)
                repository.refreshCurrencyList()
            }
        }
    }

    private fun refreshOnce() {
        viewModelScope.launch {
            _state.update { state ->
                state.copy(isLoading = true, errorMessage = null)
            }
            runCatching {
                repository.refreshCurrencyListManual()
            }.onFailure { throwable ->
                _state.update { state ->
                    state.copy(errorMessage = throwable.message ?: "Something went wrong")
                }
            }
            _state.update { state ->
                state.copy(isLoading = false)
            }
        }
    }
}
