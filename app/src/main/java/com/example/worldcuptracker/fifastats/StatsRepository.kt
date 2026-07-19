package com.example.worldcuptracker.fifastats

import com.example.worldcuptracker.fifastats.api.FifaStatsApi
import com.example.worldcuptracker.fifastats.api.MatchRankingsResponse

class StatsRepository(
    private val matchId: String
) {
    suspend fun fetchPlayerRankings(): MatchRankingsResponse {
        return FifaStatsApi.service.getPlayersRanking(matchId)
    }
}