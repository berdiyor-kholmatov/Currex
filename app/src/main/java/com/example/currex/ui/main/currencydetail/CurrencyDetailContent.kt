package com.example.currex.ui.main.currencydetail

import android.view.Surface
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.currex.domain.models.Currency
import java.util.Locale

@Composable
fun CurrencyDetailContent(
    modifier : Modifier,
    state : CurrencyDetailState,
    onIntent : (CurrencyDetailIntent) -> Unit
){
    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item {
            Surface(){
                Column() {
                    CurrencyFlag(
                        currency = state.currency,
                    )
                    Text(
                        text = "1 ${state.currency.currency}",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = state.currency.displayName(),
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = state.currency.price.toString(),
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )

                }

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
    CurrencyDetailContent(
        modifier = Modifier,
        state = CurrencyDetailState(),
        onIntent = {}
    )
}