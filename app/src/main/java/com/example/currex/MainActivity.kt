package com.example.currex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.currex.ui.main.currencylist.CurrencyList
import com.example.currex.ui.main.currencylist.CurrencyListViewModel
import com.example.currex.ui.theme.CurrexTheme
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.lifecycle.HiltViewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CurrexTheme {
                val currencyListViewModel: CurrencyListViewModel = hiltViewModel()
                val state by currencyListViewModel.state.collectAsStateWithLifecycle()

                CurrencyList(
                    state = state,
                    intent = currencyListViewModel::onIntent
                )

            }
        }
    }
}
