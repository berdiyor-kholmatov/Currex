package com.example.currex.ui.main.currencydetail

import android.icu.text.CurrencyPluralInfo
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.currex.domain.models.Currency
import com.example.currex.ui.theme.AppTheme
import java.util.Locale

@Composable
fun CurrencyDetailContent(
    modifier : Modifier,
    state : CurrencyDetailState,
    onIntent : (CurrencyDetailIntent) -> Unit
){
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item {
            CurrencyInfo(
                modifier = Modifier,
                state = state,
                onIntent = onIntent
            )
        }
        item {
            Surface(
                modifier = Modifier.fillMaxWidth()
                    .border(
                        width = 2.dp,
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(8.dp)

                    )
                ,
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                contentColor = MaterialTheme.colorScheme.onSurface,
                shadowElevation = 8.dp
            ){Column {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(
                        text = "ENG QIMMAT",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "${state.currency.currency} sotish uchun",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                    )

                }

            }

            }

        }
    }
}
@Composable
private fun CurrencyInfo(
    modifier : Modifier,
    state : CurrencyDetailState,
    onIntent : (CurrencyDetailIntent) -> Unit
){
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        contentColor = MaterialTheme.colorScheme.onSurface,
        shadowElevation = 8.dp
    ){
        Column(
            modifier = Modifier.padding(16.dp)
            ,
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
                text = state.currency.price.toString()+" UZS",
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onSurface,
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
fun currencyDetailContentPreview (){
    AppTheme {
        CurrencyDetailContent(
            modifier = Modifier,
            state = CurrencyDetailState(currency = previewCurrency),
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
