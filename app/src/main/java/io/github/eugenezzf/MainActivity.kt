package io.github.eugenezzf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import io.github.eugenezzf.ui.MatchDetailScreen
import io.github.eugenezzf.ui.MatchListScreen
import io.github.eugenezzf.ui.MatchViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: MatchViewModel by viewModels {
        MatchViewModel.Factory(application)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    background = Color(0xFF121212),
                    surface = Color(0xFF1E1E1E),
                    primary = Color(0xFF00E676)
                )
            ) {
                val uiState by viewModel.uiState.collectAsState()

                Crossfade(targetState = uiState.selectedMatch, label = "") { selectedMatch ->
                    if (selectedMatch != null) {
                        MatchDetailScreen(
                            match = selectedMatch,
                            onBackClick = { viewModel.selectMatch(null) }
                        )
                    } else {
                        MatchListScreen(
                            uiState = uiState,
                            onSearchQueryChange = { query -> viewModel.onSearchQueryChanged(query) },
                            onMatchClick = { match -> viewModel.selectMatch(match) },
                            onRefresh = { viewModel.loadData() }
                        )
                    }
                }
            }
        }
    }
}