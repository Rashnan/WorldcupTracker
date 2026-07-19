package com.example.worldcuptracker.fifapublic

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import kotlinx.coroutines.launch

sealed interface TeamsUiState {
    data class Success(val teams: List<Squad>, val groups: Map<String, List<Squad>>): TeamsUiState
    object Error: TeamsUiState
    object Loading: TeamsUiState
}

class TeamsViewModel: ViewModel() {
    var teamsListState: TeamsUiState by mutableStateOf(TeamsUiState.Loading)
        private set

    init {
        getTeams()
    }

    private fun getTeams() {
        viewModelScope.launch {
            teamsListState = try {
                val teams = FifaApi.service.getTeams()
                val groups = teams.groupBy { it.group.uppercase() }.toSortedMap()

                TeamsUiState.Success(teams, groups)
            } catch (e: Exception) {
                TeamsUiState.Error
            }
        }
    }
}