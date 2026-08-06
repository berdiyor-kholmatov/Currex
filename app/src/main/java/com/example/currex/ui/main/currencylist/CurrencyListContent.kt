package com.example.currex.ui.main.currencylist

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Text
import coil3.compose.AsyncImage
import com.example.currex.domain.models.Currency
import com.example.currex.ui.theme.AppTheme
import java.util.Locale

@Composable
fun CurrencyListContent(
    modifier: Modifier,
    state: CurrencyListState,
    onIntent: (CurrencyListIntent) -> Unit,
    onCurrencyClick: (currency: String) -> Unit,
) {
        val listState = rememberLazyListState()

        LazyColumn(
            modifier = modifier.fillMaxWidth(),
            state = listState,
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            item {
                state.lastRefresh?.let { lastRefresh ->
                    val formatter = java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")
                        .withZone(java.time.ZoneId.systemDefault())
                    val text = formatter.format(lastRefresh)
                    Text(
                        text = "Last refreshed: $text",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 4.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }
            items(
                items = state.filteredCurrencies,
                key = { currency -> currency.currency },
            ) { currency ->
                CurrencyListItem(
                    currency = currency,
                    onClick = {
                        onCurrencyClick(currency.currency)
                    },
                )
            }
        }
}

@Composable
fun CurrencyListItem(
    onClick: () -> Unit,
    currency: Currency,
    modifier: Modifier = Modifier,
) {
    ElevatedCard(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            contentColor = MaterialTheme.colorScheme.onSurface,
        ),
        elevation = CardDefaults.elevatedCardElevation(
            defaultElevation = 3.dp,
            pressedElevation = 1.dp,
            focusedElevation = 4.dp,
            hoveredElevation = 4.dp,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            CurrencyFlag(
                currency = currency,
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = currency.displayName(),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = currency.code.ifBlank { currency.currency },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = currency.price.asRateText(),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.End,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = currency.diff.asDiffText(),
                    style = MaterialTheme.typography.bodySmall,
                    color = currency.diff.diffColor(),
                    textAlign = TextAlign.End,
                )
            }
        }
    }
}

@Composable
private fun CurrencyFlag(
    currency: Currency,
) {
    val code = currency.currency

    Surface(
        modifier = Modifier.size(width = 56.dp, height = 44.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHighest,
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        shape = RoundedCornerShape(8.dp),
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = code.take(3).uppercase(Locale.US),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            AsyncImage(
                model = currency.resolvedFlagUrl(),
                contentDescription = "${code.uppercase(Locale.US)} flag",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .matchParentSize()
                    .clip(RoundedCornerShape(8.dp)),
            )
        }
    }
}

private fun Currency.displayName(): String {
    if (nameEn.isNotBlank()) return nameEn
    if (nameUz.isNotBlank()) return nameUz
    if (nameRu.isNotBlank()) return nameRu
    if (code.isNotBlank()) return code
    return currency
}

private fun Currency.resolvedFlagUrl(): String {
    val baseURL = "https://currency.nanosoft.uz"

    val path = flagUrl.ifBlank {
        "/static/flags/${currency.lowercase(Locale.US)}.webp"
    }

    return when {
        path.startsWith("http://") || path.startsWith("https://") -> path
        path.startsWith("/") -> baseURL + path
        else -> "$baseURL/$path"
    }
}

private fun Double.asRateText(): String {
    return if (this == 0.0) {
        "-"
    } else {
        String.format(Locale.US, "%,.2f", this)
    }
}

private fun Double.asDiffText(): String {
    return when {
        this > 0.0 -> "+${String.format(Locale.US, "%.2f", this)}"
        this < 0.0 -> String.format(Locale.US, "%.2f", this)
        else -> "0.00"
    }
}

@Composable
private fun Double.diffColor() = when {
    this > 0.0 -> MaterialTheme.colorScheme.tertiary
    this < 0.0 -> MaterialTheme.colorScheme.error
    else -> MaterialTheme.colorScheme.onSurfaceVariant
}

@Preview(showBackground = true)
@Composable
private fun CurrencyListContentPreview() {
    AppTheme {
        CurrencyListContent(
            modifier = Modifier,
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
