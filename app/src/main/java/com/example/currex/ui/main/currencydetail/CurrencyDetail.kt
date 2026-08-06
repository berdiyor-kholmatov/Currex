package com.example.currex.ui.main.currencydetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.R
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.currex.domain.models.Currency
import com.example.currex.ui.theme.AppTheme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.compose
import kotlinx.coroutines.flow.flowOf

@Composable
fun CurrencyDetail(
    state: CurrencyDetailState,
    effect: Flow<CurrencyDetailEffect>,
    onIntent: (CurrencyDetailIntent) -> Unit,
    modifier: Modifier = Modifier,
    onNavigateBack: () -> Unit
) {
    LaunchedEffect(Unit) {
        effect.collect{
            effect ->
            when (effect){
                CurrencyDetailEffect.NavigateBack -> {
                    onNavigateBack()
                }
            }
        }
    }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CurrencyDetailTopBar(
                currency = state.currency,
                onBackClick = {
                    onIntent(CurrencyDetailIntent.PressedBack)
                },
                onRefreshClick = {
                    onIntent(CurrencyDetailIntent.PressedRefresh)
                },
            )
        }
        ) {paddingValues ->
        when {
            state.isLoading -> {
                CurrencyDetailLoading(
                    modifier = Modifier.padding(paddingValues),
                )
            }

            state.errorMessage != null -> {
                CurrencyDetailError(
                    message = state.errorMessage,
                    onRetryClick = {
                        onIntent(CurrencyDetailIntent.RetryPressed)
                    },
                    modifier = Modifier.padding(paddingValues),
                )
            }

            else -> {
                CurrencyDetailContent(
                    modifier = Modifier.padding(paddingValues),
                    state = state,
                    onIntent = onIntent
                )
            }
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrencyDetailTopBar(
    currency: Currency,
    onBackClick: () -> Unit,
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
                        text = currency.nameEn,
                        style = MaterialTheme.typography.titleLarge,
                    )
                },
                actions = {
                    TextButton(onClick = onRefreshClick) {
                        Text(text = "Refresh")
                    }
                },
                navigationIcon = @androidx.compose.runtime.Composable {
                    TextButton(onClick = onBackClick) {
                        Text(text = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                    actionIconContentColor = MaterialTheme.colorScheme.primary,
                ),
            )
        }
    }}

@Composable
fun CurrencyDetailError(message: String, onRetryClick: () -> Unit, modifier: Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Unable to load currency",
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
fun CurrencyDetailLoading(modifier: Modifier) {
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
            text = "Loading currency",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 12.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CurrencyDetailPreview() {
    AppTheme {
        CurrencyDetail(
            effect = flowOf(CurrencyDetailEffect.NavigateBack),
            state = CurrencyDetailState(currency = previewCurrency),
            onIntent = {},
            onNavigateBack = {}
        )
    }
}
