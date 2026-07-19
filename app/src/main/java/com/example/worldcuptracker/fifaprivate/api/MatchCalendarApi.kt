package com.example.worldcuptracker.fifaprivate.api

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

enum class MatchStatus(val value: Int) {
    Finished(0),
    Upcoming(1),
    Live(3);

    companion object {
        fun fromInt(value: Int?) = if (value != null) {
            entries.first { it.value == value }
        } else {
            Upcoming
        }
    }
}

enum class ResultType(val value: Int) {
    NotFinished(0),
    NormalTime(1),
    ExtraTime(3),
    Penalties(2);

    companion object {
        fun fromInt(value: Int?) = if (value != null) {
            entries.first { it.value == value }
        } else {
            NotFinished
        }
    }
}

@Serializable
data class CalendarMatchResponse(
    @SerialName("IdCompetition") val idCompetition: String? = null,
    @SerialName("IdSeason") val idSeason: String? = null,
    @SerialName("IdStage") val idStage: String? = null,
    @SerialName("IdGroup") val idGroup: String? = null,
    @SerialName("IdMatch") val idMatch: String? = null,
    @SerialName("StageName") val stageName: List<LocalizedText>? = null,
    @SerialName("GroupName") val groupName: List<LocalizedText>? = null,
    @SerialName("CompetitionName") val competitionName: List<LocalizedText>? = null,
    @SerialName("SeasonName") val seasonName: List<LocalizedText>? = null,
    @SerialName("Date") val date: String? = null,
    @SerialName("LocalDate") val localDate: String? = null,// localDate is that countrys local
    @SerialName("Home") val home: CalendarTeamDetails? = null,
    @SerialName("Away") val away: CalendarTeamDetails? = null,
    @SerialName("HomeTeamScore") val homeTeamScore: Int? = null,
    @SerialName("AwayTeamScore") val awayTeamScore: Int? = null,
    @SerialName("HomeTeamPenaltyScore") val homeTeamPenaltyScore: Int? = null,
    @SerialName("AwayTeamPenaltyScore") val awayTeamPenaltyScore: Int? = null,
    @SerialName("Stadium") val stadium: Stadium? = null,
    @SerialName("MatchTime") val matchTime: String? = null,
    @SerialName("Winner") val winner: String? = null,
    @SerialName("PlaceHolderA") val placeHolderA: String? = null,
    @SerialName("PlaceHolderB") val placeHolderB: String? = null,
    @SerialName("Officials") val officials: List<MatchOfficial>? = null,
    @SerialName("MatchStatus") val matchStatus: Int? = null,// 0 - finished, 1 - future, 3 - live
    @SerialName("ResultType") val resultType: Int? = null,// 0 - NormalTime, 1 - ExtraTime, 2 - Penalties
    @SerialName("MatchNumber") val matchNumber: Int? = null,
    @SerialName("TimeDefined") val timeDefined: Boolean? = null,
    @SerialName("OfficialityStatus") val officialityStatus: Int? = null
)

@Serializable
data class CalendarTeamDetails(
    @SerialName("IdTeam") val idTeam: String? = null,
    @SerialName("PictureUrl") val pictureUrl: String? = null,
    @SerialName("IdCountry") val idCountry: String? = null,
    @SerialName("Tactics") val tactics: String? = null, // Scheduled tactics (nullable)
    @SerialName("TeamName") val teamName: List<LocalizedText>? = null,
    @SerialName("Abbreviation") val abbreviation: String? = null,
    @SerialName("ShortClubName") val shortClubName: String? = null
)