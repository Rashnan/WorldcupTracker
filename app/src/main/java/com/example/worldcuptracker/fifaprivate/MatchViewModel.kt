package com.example.worldcuptracker.fifaprivate

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.worldcuptracker.fifaprivate.api.MatchTimelineResponse
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import kotlinx.serialization.Serializable

@Serializable
data class MatchData(
    val lastUpdated: Long,
    val liveMatch: LiveMatchResponse,
    val timeline: MatchTimelineResponse
)

sealed interface MatchUiState {
    object Loading : MatchUiState
    data class Success(val data: MatchData) : MatchUiState
    data class Error(val message: String) : MatchUiState
}

class MatchViewModel(
    private val repository: MatchRepo
) : ViewModel() {
    companion object {
        fun provideFactory(
            idMatch: String
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return MatchViewModel(MatchRepo(idMatch)) as T
            }
        }
    }

    var isRefreshing by mutableStateOf(false)
        private set
    var uiState: MatchUiState by mutableStateOf(MatchUiState.Loading)
        private set

    init {
        loadMatchData()
    }

    /**
     * Concurrently loads the initial live match and timeline data from the repository.
     */
    fun loadMatchData() {
        viewModelScope.launch {
            isRefreshing = true

            try {
                supervisorScope {
                    // Fetch both endpoints concurrently using async
                    val liveMatchDeferred = async { repository.fetchLiveMatch() }
                    val timelineDeferred = async { repository.fetchMatchTimeline() }

                    val liveMatch = liveMatchDeferred.await()
                    val timeline = timelineDeferred.await()

                    uiState = MatchUiState.Success(
                        MatchData(
                            lastUpdated = System.currentTimeMillis(),
                            liveMatch = liveMatch,
                            timeline = timeline
                        )
                    )
                }
            } catch (e: Exception) {
                uiState = MatchUiState.Error(
                    message = e.localizedMessage ?: "An unexpected network error occurred."
                )
            } finally {
                isRefreshing = false
            }
        }
    }

    /**
     * Safely updates only the match timeline while retaining existing live match data.
     */
    fun refreshMatchTimeline() {
        viewModelScope.launch {
            val currentState = uiState
            if (currentState is MatchUiState.Success) {
//                isRefreshing = true
                try {
                    val newTimeline = repository.fetchMatchTimeline()

                    uiState = MatchUiState.Success(
                        currentState.data.copy(
                            timeline = newTimeline,
                            lastUpdated = System.currentTimeMillis()
                        )
                    )
                } catch (e: Exception) {
                    println("An error occurred updating timeline: ${e.message}")
                    // Retain the existing success state rather than reverting to an error screen
                } finally {
//                    isRefreshing = false
                }
            } else {
                loadMatchData()
            }
        }
    }

    /**
     * Safely updates only the live match details while retaining existing timeline data.
     */
    fun refreshLiveMatch() {
        viewModelScope.launch {
            val currentState = uiState
            if (currentState is MatchUiState.Success) {
                isRefreshing = true
                try {
                    val newLiveMatch = repository.fetchLiveMatch()

                    uiState = MatchUiState.Success(
                        currentState.data.copy(
                            liveMatch = newLiveMatch,
                            lastUpdated = System.currentTimeMillis()
                        )
                    )
                } catch (e: Exception) {
                    println("An error occurred updating live match: ${e.message}")
                    // Retain the existing success state rather than reverting to an error screen
                } finally {
                    isRefreshing = false
                }
            } else {
                loadMatchData()
            }
        }
    }
}