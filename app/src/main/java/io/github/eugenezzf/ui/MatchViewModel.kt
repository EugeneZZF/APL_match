package io.github.eugenezzf.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import io.github.eugenezzf.data.local.LocalMatchCache
import io.github.eugenezzf.data.remote.RetrofitInstance
import io.github.eugenezzf.data.repository.MatchRepository
import io.github.eugenezzf.domain.model.Match
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MatchViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = MatchRepository(
        RetrofitInstance.api,
        LocalMatchCache(application)
    )

    private val _uiState = MutableStateFlow(MatchListUiState())
    val uiState: StateFlow<MatchListUiState> = _uiState.asStateFlow()

    private var allMatches: List<Match> = emptyList()

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val list = repository.fetchMatches()
            if (list.isEmpty()) {
                _uiState.update { it.copy(isLoading = false, errorMessage = "Failed to load matches") }
            } else {
                allMatches = list
                applyFilter(_uiState.value.searchQuery)
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        applyFilter(query)
    }

    private fun applyFilter(query: String) {
        val filtered = if (query.isEmpty()) {
            allMatches
        } else {
            val q = query.lowercase().trim()
            val list = ArrayList<Match>()
            for (m in allMatches) {
                if (m.homeTeam.lowercase().contains(q) || m.awayTeam.lowercase().contains(q)) {
                    list.add(m)
                }
            }
            list
        }
        _uiState.update { it.copy(matches = filtered, isLoading = false) }
    }

    fun selectMatch(match: Match?) {
        _uiState.update { it.copy(selectedMatch = match) }
    }

    class Factory(private val application: Application) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return MatchViewModel(application) as T
        }
    }
}
