package com.example.currex.ui.main.banks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currex.repository.BankRepositoryInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BanksListViewModel @Inject constructor(
    private val repository: BankRepositoryInterface
) : ViewModel() {

    private val _state = MutableStateFlow(BanksListState())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<BanksListEffect>()
    val effect = _effect.asSharedFlow()

    init {
        loadBanks()
    }

    fun onIntent(intent: BanksListIntent) {
        when (intent) {
            is BanksListIntent.SearchChanged -> {
                _state.update { state -> state.copy(searchQuery = intent.query) }
            }

            is BanksListIntent.RegionChanged -> {
                _state.update { state -> state.copy(selectedRegion = intent.region) }
                loadBanks()
            }

            is BanksListIntent.BankChanged -> {
                _state.update { state -> state.copy(selectedBank = intent.bank) }
                loadBanks()
            }

            is BanksListIntent.BankPressed -> {
                viewModelScope.launch {
                    _effect.emit(BanksListEffect.NavigateToBankBranches(intent.bankId))
                }
            }

            BanksListIntent.RefreshPressed,
            BanksListIntent.RetryPressed -> {
                loadBanks()
            }

            BanksListIntent.RefreshPulled -> {
                loadBanks(refreshing = true)
            }
        }
    }

    private fun loadBanks(refreshing: Boolean = false) {
        viewModelScope.launch {
            _state.update { state ->
                state.copy(
                    isLoading = !refreshing,
                    refreshing = refreshing,
                    errorMessage = null
                )
            }

            runCatching {
                val currentState = _state.value
                repository.getBranches(
                    region = currentState.selectedRegion,
                    bank = currentState.selectedBank
                )
            }.onSuccess { banks ->
                _state.update { state ->
                    state.copy(
                        banks = banks,
                        isLoading = false,
                        refreshing = false
                    )
                }
            }.onFailure { throwable ->
                val message = throwable.message ?: "Something went wrong"
                _state.update { state ->
                    state.copy(
                        isLoading = false,
                        refreshing = false,
                        errorMessage = message
                    )
                }
                _effect.emit(BanksListEffect.ShowMessage(message))
            }
        }
    }
}
