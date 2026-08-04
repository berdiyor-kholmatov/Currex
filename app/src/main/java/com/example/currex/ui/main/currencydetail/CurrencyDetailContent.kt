package com.example.currex.ui.main.currencydetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.currex.domain.models.BankExchangeOffer
import com.example.currex.domain.models.Currency
import com.example.currex.domain.models.TopBankExchangeRate
import com.example.currex.ui.theme.AppTheme
import java.util.Locale

@Composable
fun CurrencyDetailContent(
    modifier: Modifier,
    state: CurrencyDetailState,
    onIntent: (CurrencyDetailIntent) -> Unit
) {
    val listState = rememberLazyListState()

    LaunchedEffect(state.currency.currency) {
        listState.scrollToItem(0)
    }

    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        state = listState,
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item {
            CurrencyInfo(
                modifier = Modifier,
                state = state,
            )
        }

        val topBankExchangeRate = state.topBankExchangeRate
        val bestBuy = topBankExchangeRate.bestBuy.takeIf { it.buy > 0.0 }
        val bestSell = topBankExchangeRate.bestSell.takeIf { it.sell > 0.0 }

        if (topBankExchangeRate.hasOffer()) {
            item {
                TopOffersSection(
                    currencyCode = state.currency.currency,
                    bestBuy = bestBuy,
                    bestSell = bestSell,
                )
            }
        }

        if (state.banks.isNotEmpty()) {
            item {
                SectionTitle(text = "Banklar")
            }
            items(
                items = state.banks,
                key = { bank -> bank.bankId },
            ) { bank ->
                BankOfferItem(bank = bank)
            }
        }
    }
}

@Composable
private fun CurrencyInfo(
    modifier: Modifier,
    state: CurrencyDetailState,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        contentColor = MaterialTheme.colorScheme.onSurface,
        shadowElevation = 8.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CurrencyFlag(
                currency = state.currency,
            )
            Text(
                text = "1 ${state.currency.currency}",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = state.currency.displayName(),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = "${state.currency.price.asRateText()} UZS",
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Composable
private fun TopOffersSection(
    currencyCode: String,
    bestBuy: BankExchangeOffer?,
    bestSell: BankExchangeOffer?,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        contentColor = MaterialTheme.colorScheme.onSurface,
        shadowElevation = 8.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            SectionTitle(text = "Eng yaxshi takliflar")

            bestBuy?.let { bank ->
                TopOfferRow(
                    label = "$currencyCode sotish uchun",
                    value = bank.buy.asRateText(),
                    bank = bank,
                )
            }

            if (bestBuy != null && bestSell != null) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            }

            bestSell?.let { bank ->
                TopOfferRow(
                    label = "$currencyCode sotib olish uchun",
                    value = bank.sell.asRateText(),
                    bank = bank,
                )
            }
        }
    }
}

@Composable
private fun TopOfferRow(
    label: String,
    value: String,
    bank: BankExchangeOffer,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BankLogo(bank = bank)
        Spacer(modifier = Modifier.width(12.dp))
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = bank.bankName.ifBlank { "Bank" },
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.End,
        )
    }
}

@Composable
private fun BankOfferItem(
    bank: BankExchangeOffer,
    modifier: Modifier = Modifier,
) {
    ElevatedCard(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            contentColor = MaterialTheme.colorScheme.onSurface,
        ),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                BankLogo(bank = bank)
                Spacer(modifier = Modifier.width(12.dp))
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(
                        text = bank.bankName.ifBlank { "Bank" },
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = bank.address.ifBlank { bank.website.ifBlank { bank.phone } },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                RateColumn(
                    modifier = Modifier.weight(1f),
                    label = "Sotib oladi",
                    value = bank.buy.asRateText(),
                )
                RateColumn(
                    modifier = Modifier.weight(1f),
                    label = "Sotadi",
                    value = bank.sell.asRateText(),
                )
            }
        }
    }
}

@Composable
private fun RateColumn(
    modifier: Modifier,
    label: String,
    value: String,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
        fontWeight = FontWeight.SemiBold,
    )
}

@Composable
private fun BankLogo(
    bank: BankExchangeOffer,
) {
    Surface(
        modifier = Modifier.size(44.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHighest,
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        shape = RoundedCornerShape(8.dp),
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = bank.bankName.initials(),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            AsyncImage(
                model = bank.resolvedLogoUrl(),
                contentDescription = "${bank.bankName} logo",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .matchParentSize()
                    .padding(6.dp)
                    .clip(RoundedCornerShape(6.dp)),
            )
        }
    }
}

@Composable
private fun CurrencyFlag(
    currency: Currency,
) {
    val code = currency.currency

    Surface(
        modifier = Modifier.size(width = 112.dp, height = 88.dp),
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

private fun BankExchangeOffer.resolvedLogoUrl(): String {
    val baseURL = "https://currency.nanosoft.uz"

    return when {
        bankLogo.isBlank() -> ""
        bankLogo.startsWith("http://") || bankLogo.startsWith("https://") -> bankLogo
        bankLogo.startsWith("/") -> baseURL + bankLogo
        else -> "$baseURL/$bankLogo"
    }
}

private fun String.initials(): String {
    val initials = trim()
        .split(" ")
        .filter { it.isNotBlank() }
        .take(2)
        .joinToString("") { word -> word.first().uppercaseChar().toString() }

    return initials.ifBlank { "B" }
}

private fun Double.asRateText(): String {
    return if (this == 0.0) {
        "-"
    } else {
        String.format(Locale.US, "%,.2f", this)
    }
}

private fun TopBankExchangeRate.hasOffer(): Boolean {
    return bestBuy.buy > 0.0 || bestSell.sell > 0.0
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

private fun Currency.displayName(): String {
    if (nameEn.isNotBlank()) return nameEn
    if (nameUz.isNotBlank()) return nameUz
    if (nameRu.isNotBlank()) return nameRu
    if (code.isNotBlank()) return code
    return currency
}

@Preview
@Composable
fun currencyDetailContentPreview() {
    AppTheme {
        CurrencyDetailContent(
            modifier = Modifier,
            state = CurrencyDetailState(
                currency = previewCurrency,
                banks = previewBanks,
                topBankExchangeRate = previewTopBankExchangeRate,
            ),
            onIntent = {}
        )
    }
}

internal val previewCurrency = Currency(
    code = "USD",
    currency = "USD",
    diff = 18.42,
    nameEn = "US Dollar",
    nameRu = "US Dollar",
    nameUz = "AQSH dollari",
    price = 12648.77,
)

private val previewBanks = listOf(
    BankExchangeOffer(
        bankId = 1,
        bankName = "Hamkorbank",
        buy = 12635.00,
        sell = 12680.00,
        phone = "+998 78 150 91 25",
        address = "Toshkent shahri",
    ),
    BankExchangeOffer(
        bankId = 2,
        bankName = "Kapitalbank",
        buy = 12648.00,
        sell = 12692.00,
        website = "kapitalbank.uz",
    ),
    BankExchangeOffer(
        bankId = 3,
        bankName = "Ipak Yo'li Bank",
        buy = 12620.00,
        sell = 12675.00,
    ),
)

private val previewTopBankExchangeRate = TopBankExchangeRate(
    currency = "USD",
    bestBuy = previewBanks[1],
    bestSell = previewBanks[2],
)
