package com.example.worldcuptracker.fifaprivate

import com.example.worldcuptracker.fifaprivate.api.CalendarMatchResponse
import com.example.worldcuptracker.fifaprivate.api.FifaPrivateApi
import com.example.worldcuptracker.fifaprivate.api.LocalizedText
import com.example.worldcuptracker.fifaprivate.api.StandingResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.ZoneId
import java.time.ZonedDateTime

val List<LocalizedText>?.text: String
    get() = this?.firstOrNull()?.description.orEmpty().trim()

enum class WorldCupStages(val stageId: String) {
    GROUP_STAGE("289273"),
    ROUND_OF_32("289287"),
    ROUND_OF_16("289288"),
    QUARTER_FINAL("289289"),
    SEMI_FINAL("289290"),
    THIRD_PLACE_PLAYOFF("289291"),
    FINAL("289292")
}

class TournamentRepository {
    companion object {
        private const val COMPETITION_ID = "17"// FIFA World Cup
        private const val SEASON_ID = "285023"// 2026
//        private val STAGE_ID = WorldCupStages.GROUP_STAGE// group stage
    }

    /**
     * Fetches only standings and parses them into group tables.
     */
    suspend fun fetchStandings(): Map<String, List<StandingResult>> = withContext(Dispatchers.IO) {
        val response = FifaPrivateApi.service.getCalendarStandings(
            idCompetition = COMPETITION_ID,
            idSeason = SEASON_ID,
            idStage = WorldCupStages.GROUP_STAGE.stageId
        )
        val standingResults = response.results ?: emptyList()

        standingResults
            .groupBy { it.group.text.ifBlank { "Unknown Group" } }
            .mapValues { (_, groupTeams) -> groupTeams.sortedBy { it.position ?: Int.MAX_VALUE } }
    }

    /**
     * Fetches only scheduled matches.
     */
    suspend fun fetchSchedule(stage: WorldCupStages? = null): Map<String, List<CalendarMatchResponse>> = withContext(Dispatchers.IO) {
        val response = FifaPrivateApi.service.getCalendarMatches(
            idCompetition = COMPETITION_ID,
            idSeason = SEASON_ID,
            idStage = stage?.stageId,
//            idStage = STAGE_ID,// no need here
        )

        response.results
            .filter { it.date != null }
            .groupBy {
                ZonedDateTime.parse(it.date)
                    .withZoneSameInstant(ZoneId.systemDefault())
                    .toLocalDate()
                    .toString()
            }
    }
}