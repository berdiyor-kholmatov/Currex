package com.example.currex.ui.main.atms

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kotlinx.coroutines.flow.Flow

@Composable
fun Atms(
    state: AtmsState,
    effect: Flow<AtmsEffect>,
    onIntent: (AtmsIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
    ) {
        items(state.atms.size) {

        }
    }
}