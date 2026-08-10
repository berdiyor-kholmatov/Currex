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

    init {
        loadAtms()
    }

    fun onIntent(intent: AtmsIntent) {
        when (intent) {
            is AtmsIntent.SearchChanged -> {
                _state.update { state -> state.copy(searchQuery = intent.query) }
            }

            is AtmsIntent.BankChanged -> {
                _state.update { state -> state.copy(selectedBankId = intent.bankId) }
                loadAtms()
            }

            is AtmsIntent.AtmPressed -> {
                viewModelScope.launch {
                    _effect.emit(AtmsEffect.NavigateToAtmDetail(intent.atmId))
                }
            }

            AtmsIntent.RefreshPressed,
            AtmsIntent.RetryPressed -> {
                loadAtms()
            }

            AtmsIntent.RefreshPulled -> {
                loadAtms(refreshing = true)
            }
        }
    }

    private fun loadAtms(refreshing: Boolean = false) {
        viewModelScope.launch {
            _state.update { state ->
                state.copy(
                    isLoading = !refreshing,
                    refreshing = refreshing,
                    errorMessage = null
                )
            }

            runCatching {
                val bankId = _state.value.selectedBankId
                if (bankId == null) {
                    repository.getAtms()
                } else {
                    repository.getAtmsByBankId(bankId)
                }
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
}
