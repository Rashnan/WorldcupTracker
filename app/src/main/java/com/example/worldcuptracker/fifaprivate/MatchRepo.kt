package com.example.worldcuptracker.fifaprivate

import com.example.worldcuptracker.fifaprivate.api.FifaPrivateApi
import com.example.worldcuptracker.fifaprivate.api.MatchTimelineResponse

class MatchRepo(private val idMatch: String) {
    suspend fun fetchLiveMatch(): LiveMatchResponse {
        return FifaPrivateApi.service.getLiveMatch(idMatch = idMatch)
    }

    suspend fun fetchMatchTimeline(): MatchTimelineResponse {
        return FifaPrivateApi.service.getMatchTimeline(idMatch = idMatch)
    }
}