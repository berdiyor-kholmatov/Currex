package com.example.currex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.currex.ui.theme.AppTheme
import com.example.currex.ui.main.currencylist.CurrencyList
import com.example.currex.ui.main.currencylist.CurrencyListViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                val currencyListViewModel: CurrencyListViewModel = hiltViewModel()
                val state by currencyListViewModel.state.collectAsStateWithLifecycle()

                CurrencyList(
                    state = state,
                    onIntent = currencyListViewModel::onIntent
                )

            }
        }
    }
}
