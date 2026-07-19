package com.example.worldcuptracker.fifastats

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.worldcuptracker.fifastats.api.MatchRankingsResponse
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import kotlinx.serialization.Serializable

@Serializable
data class MatchData(
    val lastUpdated: Long,
    val playersRanking: MatchRankingsResponse
){

}
sealed interface StatsUiState {
    object Loading : StatsUiState
    data class Success(val data: MatchData) : StatsUiState
    data class Error(val message: String) : StatsUiState
}

class StatsViewModel(
    private val matchId: String,
    private val matchRepo: StatsRepository,
): ViewModel() {
    companion object {
        fun provideFactory(
            matchId: String
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return StatsViewModel(matchId, StatsRepository(matchId)) as T
            }
        }
    }

    var isRefreshing by mutableStateOf(false)
        private set
    var uiState: StatsUiState by mutableStateOf(StatsUiState.Loading)
        private set

    init {
        require(matchId.isNotBlank()) { "A valid matchId is needed" }

        loadMatchData()
    }

    fun loadMatchData() {
        viewModelScope.launch {
            isRefreshing = true
            try {
                supervisorScope {
                    val playersRankingsDef = async { matchRepo.fetchPlayerRankings() }

                    val playersRanking = playersRankingsDef.await()

                    uiState = StatsUiState.Success(
                        MatchData(
                            lastUpdated = System.currentTimeMillis(),
                            playersRanking = playersRanking
                        )
                    )
                }
            }
            catch (e: Exception) {
                uiState = StatsUiState.Error(message = e.localizedMessage ?: "An unexpected error occured")
            } finally {
                isRefreshing = false
            }

        }
    }

    fun loadTeamsStats() {

    }

    fun loadPlayersStats() {

    }

    fun loadPlayerRankings() {

    }
}