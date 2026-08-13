package com.example.currex.ui.main.navigation

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.currex.ui.main.atms.AtmsIntent
import com.example.currex.ui.main.atms.AtmsViewModel
import com.example.currex.ui.main.banks.BanksListViewModel
import com.example.currex.ui.main.currencydetail.CurrencyDetail
import com.example.currex.ui.main.currencydetail.CurrencyDetailViewModel
import com.example.currex.ui.main.currencylist.CurrencyList
import com.example.currex.ui.main.currencylist.CurrencyListViewModel
import com.example.currex.ui.main.gold.GoldScreen
import com.example.currex.ui.main.gold.GoldViewModel
import com.example.currex.ui.main.locations.LocationsScreen
import kotlin.collections.listOf
import kotlinx.coroutines.launch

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
                        MainTabs(
                            onCurrencyClick = { currency ->
                                navigator.navigateTo(Route.CurrencyDetail(currency))
                            },
                            modifier = modifier,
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
                        MainTabs(
                            initialPage = 1,
                            onCurrencyClick = { currency ->
                                navigator.navigateTo(Route.CurrencyDetail(currency))
                            },
                            modifier = modifier,
                        )
                    }
                }
                is Route.ATMList -> {
                    NavEntry(key = key){
                        MainTabs(
                            initialPage = 1,
                            initialBankId = null,
                            onCurrencyClick = { currency ->
                                navigator.navigateTo(Route.CurrencyDetail(currency))
                            },
                            modifier = modifier,
                        )
                    }
                }
                else -> TODO()

            }
        }

    )



}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun MainTabs(
    onCurrencyClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    initialPage: Int = 0,
    initialBankId: Int? = null,
) {
    val pagerState = rememberPagerState(initialPage = initialPage, pageCount = { 3 })
    val scope = rememberCoroutineScope()

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = pagerState.currentPage == 0,
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(0)
                        }
                    },
                    label = { Text(text = "Currencies") },
                    icon = { Text(text = "FX") },
                )
                NavigationBarItem(
                    selected = pagerState.currentPage == 1,
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(1)
                        }
                    },
                    label = { Text(text = "Locations") },
                    icon = { Text(text = "ATM") },
                )
                NavigationBarItem(
                    selected = pagerState.currentPage == 2,
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(2)
                        }
                    },
                    label = { Text(text = "Gold") },
                    icon = { Text(text = "Au") },
                )
            }
        },
    ) { paddingValues ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.padding(paddingValues),
        ) { page ->
            when (page) {
                0 -> {
                    val viewModel: CurrencyListViewModel = hiltViewModel()
                    val state by viewModel.state.collectAsStateWithLifecycle()
                    CurrencyList(
                        state = state,
                        onIntent = viewModel::onIntent,
                        onCurrencyClick = onCurrencyClick,
                    )
                }

                1 -> {
                    val banksViewModel: BanksListViewModel = hiltViewModel()
                    val banksState by banksViewModel.state.collectAsStateWithLifecycle()
                    val atmsViewModel: AtmsViewModel = hiltViewModel()
                    val atmsState by atmsViewModel.state.collectAsStateWithLifecycle()

                    LaunchedEffect(initialBankId) {
                        initialBankId?.let { bankId ->
                            atmsViewModel.onIntent(AtmsIntent.BankChanged(bankId))
                        }
                    }

                    LocationsScreen(
                        banksState = banksState,
                        banksEffect = banksViewModel.effect,
                        onBanksIntent = banksViewModel::onIntent,
                        atmsState = atmsState,
                        atmsEffect = atmsViewModel.effect,
                        onAtmsIntent = atmsViewModel::onIntent,
                    )
                }

                2 -> {
                    val viewModel: GoldViewModel = hiltViewModel()
                    val state by viewModel.state.collectAsStateWithLifecycle()
                    GoldScreen(
                        state = state,
                        onIntent = viewModel::onIntent,
                    )
                }
            }
        }
    }
}
