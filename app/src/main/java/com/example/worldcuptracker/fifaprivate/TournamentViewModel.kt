package com.example.worldcuptracker.fifaprivate

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.worldcuptracker.fifaprivate.api.CalendarMatchResponse
import com.example.worldcuptracker.fifaprivate.api.StandingResult
import com.example.worldcuptracker.fifaprivate.api.StandingTeamMetadata
import com.example.worldcuptracker.fifastats.api.MatchRankingsResponse
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import kotlinx.serialization.Serializable
import java.time.LocalDate

@Serializable
data class Fifa2026TournamentData(
    val lastUpdated: Long,
    val standings: Map<String, List<StandingResult>>, // Group tables sorted by position
    val teams: List<StandingTeamMetadata>,          // Unique list of all 48 teams
    val schedule: Map<String, List<CalendarMatchResponse>>         // Map of dates -> list of scheduled matches
){
}

sealed interface TournamentUiState {
    object Loading : TournamentUiState
    data class Success(val data: Fifa2026TournamentData) : TournamentUiState
    data class Error(val message: String) : TournamentUiState
}

class TournamentViewModel(
    private val repository: TournamentRepository = TournamentRepository()
) : ViewModel() {
    var isRefreshing by mutableStateOf(false)
        private set
    var uiState: TournamentUiState by mutableStateOf(TournamentUiState.Loading)
        private set

    var selectedMatch: CalendarMatchResponse? by mutableStateOf(null)
        private set

    private val _scrollToDateEvent = MutableSharedFlow<LocalDate>()
    val scrollToDateEvent = _scrollToDateEvent.asSharedFlow()

    init {
        loadTournamentData()
    }

    /**
     * Pulls the latest standings, teams, and match schedule from the repository.
     */
    fun loadTournamentData() {
        viewModelScope.launch {
            isRefreshing = true

            try {
                supervisorScope {
                    // Fetch concurrently using async
                    val standingsDeferred = async { repository.fetchStandings() }
                    val scheduleDeferred = async { repository.fetchSchedule() }

                    val standings = standingsDeferred.await()
                    val schedule = scheduleDeferred.await()

                    // Extract teams list from standings safely
                    val teams = standings.values.flatten().mapNotNull { it.team }.distinctBy { it.idTeam }

                    uiState = TournamentUiState.Success(
                        Fifa2026TournamentData(
                            lastUpdated = System.currentTimeMillis(),
                            standings = standings,
                            teams = teams,
                            schedule = schedule
                        )
                    )
                }
            } catch (e: Exception) {
                uiState = TournamentUiState.Error(
                    message = e.localizedMessage ?: "An unexpected network error occurred."
                )
            } finally {
                isRefreshing = false
            }
        }
    }

    fun refreshStandings() {
        viewModelScope.launch {
            if (uiState is TournamentUiState.Success) {
                isRefreshing = true

                try {
                    val newStandings = repository.fetchStandings()
                    val newTeams = newStandings.values.flatten().mapNotNull { it.team }
                        .distinctBy { it.idTeam }

                    // Update only the standings and teams while retaining the loaded schedule list
                    uiState = TournamentUiState.Success(
                        (uiState as TournamentUiState.Success).data.copy(
                            standings = newStandings,
                            teams = newTeams,
                            lastUpdated = System.currentTimeMillis()
                        )
                    )
                }
                catch (e: Exception) {
                    println("An error occurred: ${e.message}")
                    // don't save to uiState = Error(...) just show prev values
                } finally {
                    isRefreshing = false
                }
            }
            else {
                loadTournamentData()
            }
        }
    }

    fun refreshMatches() {
        viewModelScope.launch {
            if (uiState is TournamentUiState.Success) {
                isRefreshing = true

                try {
                    val newStandings = repository.fetchSchedule()

                    // Update only the standings and teams while retaining the loaded schedule list
                    uiState = TournamentUiState.Success(
                        (uiState as TournamentUiState.Success).data.copy(
                            schedule = newStandings,
                            lastUpdated = System.currentTimeMillis()
                        )
                    )
                } catch (e: Exception) {
                    println("An error occurred: ${e.message}")
                    // don't save to uiState = Error(...) just show prev values
                } finally {
                    isRefreshing = false
                }

            }
            else {
                loadTournamentData()
            }
        }
    }

    fun triggerScrollToDate(date: LocalDate) {
        viewModelScope.launch {
            _scrollToDateEvent.emit(date)
        }
    }

    fun selectMatch(match: CalendarMatchResponse) {
        selectedMatch = match
    }
}