package com.example.currex.ui.main.currencydetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.currex.ui.theme.AppTheme

@Composable
fun CurrencyDetail(
    state: CurrencyDetailState,
    onIntent: (CurrencyDetailIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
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
            state = CurrencyDetailState(currency = previewCurrency),
            onIntent = {},
        )
    }
}
