package com.example.currex.ui.main.atms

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
class AtmsViewModel @Inject constructor(
    private val repository: BankRepositoryInterface
) : ViewModel() {

    private val _state = MutableStateFlow(AtmsState())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<AtmsEffect>()
    val effect = _effect.asSharedFlow()

    fun onIntent(intent: AtmsIntent) {
        when (intent) {
            is AtmsIntent.SearchChanged -> {
                _state.update { state -> state.copy(searchQuery = intent.query) }
            }

            is AtmsIntent.BankChanged -> {
                _state.update { state -> state.copy(selectedBankId = intent.bankId) }
                loadNearestAtms()
            }

            is AtmsIntent.AtmPressed -> {
                viewModelScope.launch {
                    _effect.emit(AtmsEffect.NavigateToAtmDetail(intent.atmId))
                }
            }

            is AtmsIntent.LoadNearest -> {
                _state.update { state ->
                    state.copy(latitude = intent.latitude, longitude = intent.longitude)
                }
                loadNearestAtms()
            }

            is AtmsIntent.LocationError -> {
                _state.update { state ->
                    state.copy(
                        isLoading = false,
                        refreshing = false,
                        errorMessage = intent.message
                    )
                }
            }

            AtmsIntent.LocationLoading -> {
                _state.update { state ->
                    state.copy(
                        isLoading = true,
                        refreshing = false,
                        errorMessage = null
                    )
                }
            }

            AtmsIntent.RefreshPressed,
            AtmsIntent.RetryPressed -> {
                loadNearestAtms()
            }

            AtmsIntent.RefreshPulled -> {
                loadNearestAtms(refreshing = true)
            }
        }
    }

    private fun loadNearestAtms(refreshing: Boolean = false) {
        viewModelScope.launch {
            val latitude = _state.value.latitude
            val longitude = _state.value.longitude
            if (latitude == null || longitude == null) {
                _state.update { state ->
                    state.copy(
                        isLoading = false,
                        refreshing = false,
                        errorMessage = "Allow location access to show nearest ATMs."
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
                val bankId = _state.value.selectedBankId
                repository.getAtmsNearest(latitude, longitude, limit = NEAREST_ATM_LIMIT)
                    .filter { atm -> bankId == null || atm.bankId == bankId }
            }.onSuccess { atms ->
                _state.update { state ->
                    state.copy(
                        atms = atms,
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
                _effect.emit(AtmsEffect.ShowMessage(message))
            }
        }
    }

    private companion object {
        const val NEAREST_ATM_LIMIT = 20
    }
}
