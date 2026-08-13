package com.example.currex.ui.main.locations

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.currex.domain.models.BankAtm
import com.example.currex.domain.models.BankBranch
import com.example.currex.ui.main.atms.AtmsEffect
import com.example.currex.ui.main.atms.AtmsIntent
import com.example.currex.ui.main.atms.AtmsState
import com.example.currex.ui.main.banks.BanksListEffect
import com.example.currex.ui.main.banks.BanksListIntent
import com.example.currex.ui.main.banks.BanksListState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collect

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationsScreen(
    banksState: BanksListState,
    banksEffect: Flow<BanksListEffect>,
    onBanksIntent: (BanksListIntent) -> Unit,
    atmsState: AtmsState,
    atmsEffect: Flow<AtmsEffect>,
    onAtmsIntent: (AtmsIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val isBanks = selectedTab == 0
    val searchQuery = if (isBanks) banksState.searchQuery else atmsState.searchQuery

    LaunchedEffect(banksEffect) {
        banksEffect.collect { effect ->
            when (effect) {
                is BanksListEffect.NavigateToBankBranches -> {
                    selectedTab = 1
                    onAtmsIntent(AtmsIntent.BankChanged(effect.bankId))
                }

                is BanksListEffect.ShowMessage -> Unit
            }
        }
    }

    LaunchedEffect(atmsEffect) {
        atmsEffect.collect { effect ->
            when (effect) {
                is AtmsEffect.NavigateToAtmDetail -> Unit
                is AtmsEffect.ShowMessage -> Unit
            }
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 2.dp,
            ) {
                Column {
                    TopAppBar(
                        title = {
                            Text(
                                text = "Locations",
                                style = MaterialTheme.typography.titleLarge,
                            )
                        },
                        actions = {
                            TextButton(
                                onClick = {
                                    if (isBanks) {
                                        onBanksIntent(BanksListIntent.RefreshPressed)
                                    } else {
                                        onAtmsIntent(AtmsIntent.RefreshPressed)
                                    }
                                },
                            ) {
                                Text(text = "Refresh")
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surface,
                            titleContentColor = MaterialTheme.colorScheme.onSurface,
                            actionIconContentColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                    LocationsToggle(
                        selectedTab = selectedTab,
                        onTabSelected = { selectedTab = it },
                        modifier = Modifier.padding(horizontal = 16.dp),
                    )
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { query ->
                            if (isBanks) {
                                onBanksIntent(BanksListIntent.SearchChanged(query))
                            } else {
                                onAtmsIntent(AtmsIntent.SearchChanged(query))
                            }
                        },
                        placeholder = {
                            Text(text = if (isBanks) "Search banks" else "Search ATMs")
                        },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, top = 10.dp, end = 16.dp, bottom = 12.dp),
                    )
                }
            }
        },
    ) { paddingValues ->
        if (isBanks) {
            BanksPane(
                state = banksState,
                onIntent = onBanksIntent,
                onBankSelected = { bankId ->
                    selectedTab = 1
                    onAtmsIntent(AtmsIntent.BankChanged(bankId))
                },
                modifier = Modifier.padding(paddingValues),
            )
        } else {
            AtmsPane(
                state = atmsState,
                onIntent = onAtmsIntent,
                modifier = Modifier.padding(paddingValues),
            )
        }
    }
}

@Composable
private fun LocationsToggle(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
    ) {
        Row(
            modifier = Modifier.padding(3.dp),
            horizontalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            ToggleItem(
                text = "Banks",
                selected = selectedTab == 0,
                onClick = { onTabSelected(0) },
                modifier = Modifier.weight(1f),
            )
            ToggleItem(
                text = "ATMs",
                selected = selectedTab == 1,
                onClick = { onTabSelected(1) },
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun ToggleItem(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(6.dp),
        color = if (selected) {
            MaterialTheme.colorScheme.surface
        } else {
            MaterialTheme.colorScheme.surfaceContainerHigh
        },
        contentColor = if (selected) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        },
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(vertical = 9.dp),
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BanksPane(
    state: BanksListState,
    onIntent: (BanksListIntent) -> Unit,
    onBankSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    when {
        state.isLoading -> LoadingState("Loading banks", modifier)
        state.errorMessage != null -> ErrorState(
            title = "Unable to load banks",
            message = state.errorMessage,
            onRetryClick = { onIntent(BanksListIntent.RetryPressed) },
            modifier = modifier,
        )

        state.filteredBanks.isEmpty() -> EmptyState(
            text = if (state.searchQuery.isBlank()) "No banks yet" else "No matches",
            modifier = modifier,
        )

        else -> PullToRefreshBox(
            modifier = modifier,
            isRefreshing = state.refreshing,
            onRefresh = { onIntent(BanksListIntent.RefreshPulled) },
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            ) {
                items(
                    items = state.filteredBanks,
                    key = { bank -> "${bank.bankId}-${bank.id}" },
                ) { bank ->
                    BankRow(
                        bank = bank,
                        onClick = { onBankSelected(bank.bankId) },
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AtmsPane(
    state: AtmsState,
    onIntent: (AtmsIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    when {
        state.isLoading -> LoadingState("Loading ATMs", modifier)
        state.errorMessage != null -> ErrorState(
            title = "Unable to load ATMs",
            message = state.errorMessage,
            onRetryClick = { onIntent(AtmsIntent.RetryPressed) },
            modifier = modifier,
        )

        state.filteredAtms.isEmpty() -> EmptyState(
            text = if (state.searchQuery.isBlank()) "No ATMs yet" else "No matches",
            modifier = modifier,
        )

        else -> PullToRefreshBox(
            modifier = modifier,
            isRefreshing = state.refreshing,
            onRefresh = { onIntent(AtmsIntent.RefreshPulled) },
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            ) {
                items(
                    items = state.filteredAtms,
                    key = { atm -> atm.id },
                ) { atm ->
                    AtmRow(atm = atm)
                }
            }
        }
    }
}

@Composable
private fun BankRow(
    bank: BankBranch,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(3.dp),
    ) {
        Text(
            text = bank.bankName.ifBlank { bank.name.ifBlank { "Bank" } },
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = bank.address.ifBlank { bank.region },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        HorizontalDivider(
            modifier = Modifier.padding(top = 8.dp),
            color = MaterialTheme.colorScheme.outlineVariant,
        )
    }
}

@Composable
private fun AtmRow(atm: BankAtm) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(3.dp),
    ) {
        Text(
            text = atm.bankName.ifBlank { "ATM" },
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = atm.address.ifBlank { atm.branchName.ifBlank { atm.region } },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = atm.terminalCode.ifBlank { atm.paymentSystems },
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        HorizontalDivider(
            modifier = Modifier.padding(top = 8.dp),
            color = MaterialTheme.colorScheme.outlineVariant,
        )
    }
}

@Composable
private fun LoadingState(
    text: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 12.dp),
        )
    }
}

@Composable
private fun ErrorState(
    title: String,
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
            text = title,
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
private fun EmptyState(
    text: String,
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
            text = text,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
        )
    }
}
