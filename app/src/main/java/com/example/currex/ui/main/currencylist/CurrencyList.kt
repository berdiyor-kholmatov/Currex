package com.example.currex.ui.main.currencylist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.currex.domain.models.Currency
import com.example.currex.ui.theme.AppTheme
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.Flow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrencyList(
    effect: Flow<CurrencyListEffect>,
    state: CurrencyListState,
    onIntent: (CurrencyListIntent) -> Unit,
    onCurrencyClick: (currency: String) -> Unit,
) {
    LaunchedEffect(Unit) {
        effect.collect {
            when (it) {
                is CurrencyListEffect.NavigateToCurrencyDetail -> {
                    onCurrencyClick(it.currency)
                }
            }
        }
    }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CurrencyListTopBar(
                searchQuery = state.searchQuery,
                onSearchChanged = { query ->
                    onIntent(CurrencyListIntent.SearchChanged(query))
                },
                onRefreshClick = {
                    onIntent(CurrencyListIntent.RefreshPressed)
                },
            )
        },
    ) { paddingValues ->
        when {
            state.isLoading -> {
                CurrencyListLoading(
                    modifier = Modifier.padding(paddingValues),
                )
            }

            state.errorMessage != null -> {
                CurrencyListError(
                    message = state.errorMessage,
                    onRetryClick = {
                        onIntent(CurrencyListIntent.RetryPressed)
                    },
                    modifier = Modifier.padding(paddingValues),
                )
            }

            state.filteredCurrencies.isEmpty() -> {
                CurrencyListEmpty(
                    searchQuery = state.searchQuery,
                    modifier = Modifier.padding(paddingValues),
                )
            }

            else -> {
                PullToRefreshBox(
                    modifier = Modifier.padding(paddingValues),
                    onRefresh = { onIntent(CurrencyListIntent.RefreshPulled)},
                    isRefreshing = state.isLoading,
                ) {
                    CurrencyListContent(
                        modifier = Modifier,
                        state = state,
                        onIntent = onIntent
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CurrencyListTopBar(
    searchQuery: String,
    onSearchChanged: (String) -> Unit,
    onRefreshClick: () -> Unit,
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp,
    ) {
        Column {
            TopAppBar(
                title = {
                    Text(
                        text = "Currencies",
                        style = MaterialTheme.typography.titleLarge,
                    )
                },
                actions = {
                    TextButton(onClick = onRefreshClick) {
                        Text(text = "Refresh")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                    actionIconContentColor = MaterialTheme.colorScheme.primary,
                ),
            )
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchChanged,
                placeholder = {
                    Text(text = "Search by code or name")
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, bottom = 12.dp),
            )
        }
    }
}

@Composable
private fun CurrencyListLoading(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            text = "Loading currencies",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 12.dp),
        )
    }
}

@Composable
private fun CurrencyListError(
    message: String,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Unable to load currencies",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.error,
            textAlign = TextAlign.Center,
        )
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp),
        )
        Button(
            onClick = onRetryClick,
            modifier = Modifier.padding(top = 16.dp),
        ) {
            Text(text = "Retry")
        }
    }
}

@Composable
private fun CurrencyListEmpty(
    searchQuery: String,
    modifier: Modifier = Modifier,
) {
    val title = if (searchQuery.isBlank()) "No currencies yet" else "No matches"
    val message = if (searchQuery.isBlank()) {
        "Refresh the list to load currency rates."
    } else {
        "Try another currency code or name."
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 16.dp),
        )
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CurrencyListPreview() {
    AppTheme {
        CurrencyList(
            effect = emptyFlow(),
            state = CurrencyListState(
                currencies = listOf(
                    Currency(
                        code = "USD",
                        currency = "USD",
                        diff = 18.42,
                        nameEn = "US Dollar",
                        price = 12648.77,
                    ),
                    Currency(
                        code = "EUR",
                        currency = "EUR",
                        diff = -32.15,
                        nameEn = "Euro",
                        price = 14721.44,
                    ),
                    Currency(
                        code = "GBP",
                        currency = "GBP",
                        diff = 6.05,
                        nameEn = "Pound Sterling",
                        price = 16880.12,
                    ),
                ),
            ),
            onIntent = {},
            onCurrencyClick = {},
        )
    }
}

