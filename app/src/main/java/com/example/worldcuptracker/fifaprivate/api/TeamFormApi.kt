package com.example.worldcuptracker.fifaprivate.api

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class TeamFormResponse(
    @SerialName("IdTeam") val idTeam: String? = null,
    @SerialName("TeamName") val teamName: List<LocalizedText>? = null,
    @SerialName("IdCountry") val idCountry: String? = null,
    @SerialName("ShortClubName") val shortClubName: String? = null,
    @SerialName("Abbreviation") val abbreviation: String? = null,
    @SerialName("PictureUrl") val pictureUrl: String? = null,
    @SerialName("MatchesPlayed") val matchesPlayed: Int? = null,
    @SerialName("Wins") val wins: Int? = null,
    @SerialName("Losses") val losses: Int? = null,
    @SerialName("Draws") val draws: Int? = null,
    @SerialName("GoalsScored") val goalsScored: Int? = null,
    @SerialName("GoalsAgainst") val goalsAgainst: Int? = null,
    @SerialName("MatchesList") val matchesList: List<TeamFormMatch>? = null,
    @SerialName("Properties") val properties: Map<String, JsonElement>? = null,
    @SerialName("IsUpdateable") val isUpdateable: Boolean? = null
)

@Serializable
data class TeamFormMatch(
    @SerialName("IdCompetition") val idCompetition: String? = null,
    @SerialName("IdSeason") val idSeason: String? = null,
    @SerialName("IdStage") val idStage: String? = null,
    @SerialName("IdGroup") val idGroup: String? = null,
    @SerialName("IdMatch") val idMatch: String? = null,
    @SerialName("MatchDay") val matchDay: String? = null,
    @SerialName("StageName") val stageName: List<LocalizedText>? = null,
    @SerialName("GroupName") val groupName: List<LocalizedText>? = null,
    @SerialName("CompetitionName") val competitionName: List<LocalizedText>? = null,
    @SerialName("Date") val date: String? = null,
    @SerialName("LocalDate") val localDate: String? = null,
    @SerialName("Home") val home: FormTeamDetails? = null,
    @SerialName("Away") val away: FormTeamDetails? = null,
    @SerialName("HomeTeamScore") val homeTeamScore: Int? = null,
    @SerialName("AwayTeamScore") val awayTeamScore: Int? = null,
    @SerialName("AggregateHomeTeamScore") val aggregateHomeTeamScore: Int? = null,
    @SerialName("AggregateAwayTeamScore") val aggregateAwayTeamScore: Int? = null,
    @SerialName("HomeTeamPenaltyScore") val homeTeamPenaltyScore: Int? = null,
    @SerialName("AwayTeamPenaltyScore") val awayTeamPenaltyScore: Int? = null,
    @SerialName("LastPeriodUpdate") val lastPeriodUpdate: String? = null,
    @SerialName("IsHomeMatch") val isHomeMatch: Boolean? = null,
    @SerialName("Stadium") val stadium: Stadium? = null,
    @SerialName("MatchTime") val matchTime: String? = null,
    @SerialName("SecondHalfTime") val secondHalfTime: String? = null,
    @SerialName("FirstHalfTime") val firstHalfTime: String? = null,
    @SerialName("FirstHalfExtraTime") val firstHalfExtraTime: String? = null,
    @SerialName("SecondHalfExtraTime") val secondHalfExtraTime: String? = null,
    @SerialName("Winner") val winner: String? = null,
    @SerialName("PlaceHolderA") val placeHolderA: String? = null,
    @SerialName("PlaceHolderB") val placeHolderB: String? = null,
    @SerialName("MatchStatus") val matchStatus: Int? = null,
    @SerialName("ResultType") val resultType: Int? = null,
    @SerialName("MatchNumber") val matchNumber: Int? = null,
    @SerialName("OfficialityStatus") val officialityStatus: Int? = null
)

@Serializable
data class FormTeamDetails(
    @SerialName("Score") val score: Int? = null,
    @SerialName("Side") val side: String? = null,
    @SerialName("IdTeam") val idTeam: String? = null,
    @SerialName("PictureUrl") val pictureUrl: String? = null,
    @SerialName("IdCountry") val idCountry: String? = null,
    @SerialName("Tactics") val tactics: String? = null, // Matches tactics (nullable)
    @SerialName("TeamType") val teamType: Int? = null,
    @SerialName("AgeType") val ageType: Int? = null,
    @SerialName("TeamName") val teamName: List<LocalizedText>? = null,
    @SerialName("Abbreviation") val abbreviation: String? = null,
    @SerialName("ShortClubName") val shortClubName: String? = null,
    @SerialName("FootballType") val footballType: Int? = null,
    @SerialName("Gender") val gender: Int? = null,
    @SerialName("IdAssociation") val idAssociation: String? = null
)