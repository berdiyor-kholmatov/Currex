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

    fun onIntent(intent: BanksListIntent) {
        when (intent) {
            is BanksListIntent.SearchChanged -> {
                _state.update { state -> state.copy(searchQuery = intent.query) }
            }

            is BanksListIntent.RegionChanged -> {
                _state.update { state -> state.copy(selectedRegion = intent.region) }
                loadNearestBanks()
            }

            is BanksListIntent.BankChanged -> {
                _state.update { state -> state.copy(selectedBank = intent.bank) }
                loadNearestBanks()
            }

            is BanksListIntent.BankPressed -> {
                viewModelScope.launch {
                    _effect.emit(BanksListEffect.NavigateToBankBranches(intent.bankId))
                }
            }

            is BanksListIntent.LoadNearest -> {
                _state.update { state ->
                    state.copy(latitude = intent.latitude, longitude = intent.longitude)
                }
                loadNearestBanks()
            }

            is BanksListIntent.LocationError -> {
                _state.update { state ->
                    state.copy(
                        isLoading = false,
                        refreshing = false,
                        errorMessage = intent.message
                    )
                }
            }

            BanksListIntent.LocationLoading -> {
                _state.update { state ->
                    state.copy(
                        isLoading = true,
                        refreshing = false,
                        errorMessage = null
                    )
                }
            }

            BanksListIntent.RefreshPressed,
            BanksListIntent.RetryPressed -> {
                loadNearestBanks()
            }

            BanksListIntent.RefreshPulled -> {
                loadNearestBanks(refreshing = true)
            }
        }
    }

    private fun loadNearestBanks(refreshing: Boolean = false) {
        viewModelScope.launch {
            val latitude = _state.value.latitude
            val longitude = _state.value.longitude
            if (latitude == null || longitude == null) {
                _state.update { state ->
                    state.copy(
                        isLoading = false,
                        refreshing = false,
                        errorMessage = "Allow location access to show nearest banks."
                    )
                }
                return@launch
            }

            _state.update { state ->
                state.copy(
                    isLoading = !refreshing,
                    refreshing = refreshing,
                    errorMessage = null
                )
            }

            runCatching {
                repository.getNearestBranches(latitude, longitude, limit = NEAREST_BANK_LIMIT)
            }.onSuccess { banks ->
                val currentState = _state.value
                val filteredBanks = banks.filter { bank ->
                    val regionMatches = currentState.selectedRegion.isBlank() ||
                        bank.region.contains(currentState.selectedRegion, ignoreCase = true)
                    val bankMatches = currentState.selectedBank.isBlank() ||
                        bank.bankName.contains(currentState.selectedBank, ignoreCase = true)
                    regionMatches && bankMatches
                }
                _state.update { state ->
                    state.copy(
                        banks = filteredBanks,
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

    private companion object {
        const val NEAREST_BANK_LIMIT = 20
    }
}
