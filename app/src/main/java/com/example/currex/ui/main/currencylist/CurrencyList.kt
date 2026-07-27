package com.example.currex.ui.main.currencylist

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun CurrencyList(
    state: CurrencyListState,
    intent: (CurrencyListIntent) -> Unit,
) {

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        items(state.currencies){ currency ->

            Text(currency.currency)
            Text(currency.price.toString())

            HorizontalDivider(
                thickness = 1.dp,
                color = Color(0xFFCBCBD2)
            )
        }
    }


}
