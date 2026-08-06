package com.example.currex.ui.main.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.currex.ui.main.currencydetail.CurrencyDetail
import com.example.currex.ui.main.currencydetail.CurrencyDetailViewModel
import com.example.currex.ui.main.currencylist.CurrencyList
import com.example.currex.ui.main.currencylist.CurrencyListViewModel
import kotlin.collections.listOf

@Composable
fun NavigationRoot(modifier: Modifier = Modifier) {

    val navigator = Navigator

    NavDisplay(
        backStack = navigator.backStack,
        onBack = {navigator.goBack()},
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = {key ->
            when (key) {
                is Route.CurrencyList -> {
                    NavEntry(key = key){
                        val viewModel: CurrencyListViewModel = hiltViewModel()
                        val state by viewModel.state.collectAsStateWithLifecycle()
                        CurrencyList(
                            state = state,
                            onIntent = viewModel::onIntent,
                            onCurrencyClick = { currency ->
                                navigator.navigateTo(Route.CurrencyDetail(currency))
                            }
                        )

                    }
                }
                is Route.CurrencyDetail -> {
                    NavEntry(key = key){
                        val viewModel: CurrencyDetailViewModel = hiltViewModel<CurrencyDetailViewModel, CurrencyDetailViewModel.Factory>(
                            creationCallback = {factory ->
                                factory.create(key.currency)
                            }
                        )
                        val state by viewModel.state.collectAsStateWithLifecycle()
                        val effect = viewModel.effect
                        CurrencyDetail(
                            state = state,
                            effect = effect,
                            onIntent = viewModel::onIntent,
                            onNavigateBack = {
                                navigator.goBack()
                            }
                        )
                    }
                }
                is Route.BankList -> {
                    NavEntry(key = key){

                    }
                }
                is Route.ATMList -> {
                    NavEntry(key = key){

                    }
                }
                else -> TODO()

            }
        }

    )



}
