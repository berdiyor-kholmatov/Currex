package com.example.currex.ui.main.gold

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currex.repository.GoldRepositoryInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GoldViewModel @Inject constructor(
    private val repository: GoldRepositoryInterface,
) : ViewModel() {

    private val _state = MutableStateFlow(GoldState())
    val state = _state.asStateFlow()

    init {
        loadGold()
    }

    fun onIntent(intent: GoldIntent) {
        when (intent) {
            GoldIntent.RefreshPressed,
            GoldIntent.RetryPressed -> loadGold()
        }
    }

    private fun loadGold() {
        viewModelScope.launch {
            _state.update { state ->
                state.copy(isLoading = true, errorMessage = null)
            }

            runCatching {
                repository.getGoldInfo()
            }.onSuccess { gold ->
                _state.update { state ->
                    state.copy(
                        gold = gold.sortedBy { item -> item.weightGrams },
                        isLoading = false,
                    )
                }
            }.onFailure { throwable ->
                _state.update { state ->
                    state.copy(
                        isLoading = false,
                        errorMessage = throwable.message ?: "Something went wrong",
                    )
                }
            }
        }
    }
}
