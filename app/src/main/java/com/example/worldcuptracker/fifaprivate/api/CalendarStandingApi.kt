package com.example.worldcuptracker.fifaprivate.api

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class CalendarStandingsResponse(
    @SerialName("ContinuationToken") val continuationToken: String? = null,
    @SerialName("ContinuationHash") val continuationHash: String? = null,
    @SerialName("Results") val results: List<StandingResult>? = null,
    @SerialName("Properties") val properties: Map<String, JsonElement>? = null,
    @SerialName("IsUpdateable") val isUpdateable: Boolean? = null
)

enum class QualificationStatus {
    ConfirmedQualified, Eliminated,// confirmed correct
    QualifiedNextRound, LiveQualified, LiveEliminated,// these unsure
    Unknown;// idk
}

@Serializable
data class StandingResult(
    @SerialName("MatchDay") val matchDay: Int? = null,
    @SerialName("IdCompetition") val idCompetition: String? = null,
    @SerialName("IdSeason") val idSeason: String? = null,
    @SerialName("IdStage") val idStage: String? = null,
    @SerialName("IdGroup") val idGroup: String? = null,
    @SerialName("IdTeam") val idTeam: String? = null,
    @SerialName("Date") val date: String? = null,
    @SerialName("Group") val group: List<LocalizedText>? = null,
    @SerialName("Won") val won: Int? = null,
    @SerialName("Lost") val lost: Int? = null,
    @SerialName("Drawn") val drawn: Int? = null,
    @SerialName("Played") val played: Int? = null,
    @SerialName("HomeWon") val homeWon: Int? = null,
    @SerialName("HomeLost") val homeLost: Int? = null,
    @SerialName("HomeDrawn") val homeDrawn: Int? = null,
    @SerialName("HomePlayed") val homePlayed: Int? = null,
    @SerialName("AwayWon") val awayWon: Int? = null,
    @SerialName("AwayLost") val awayLost: Int? = null,
    @SerialName("AwayDrawn") val awayDrawn: Int? = null,
    @SerialName("AwayPlayed") val awayPlayed: Int? = null,
    @SerialName("Against") val against: Int? = null,
    @SerialName("For") val forGoals: Int? = null,
    @SerialName("HomeAgainst") val homeAgainst: Int? = null,
    @SerialName("HomeFor") val homeFor: Int? = null,
    @SerialName("AwayAgainst") val awayAgainst: Int? = null,
    @SerialName("AwayFor") val awayFor: Int? = null,
    @SerialName("Position") val position: Int? = null,
    @SerialName("HomePosition") val homePosition: Int? = null,
    @SerialName("AwayPosition") val awayPosition: Int? = null,
    @SerialName("Points") val points: Int? = null,
    @SerialName("HomePoints") val homePoints: Int? = null,
    @SerialName("AwayPoints") val awayPoints: Int? = null,
    @SerialName("PreviousPosition") val previousPosition: Int? = null,
    @SerialName("GoalsDiference") val goalsDifference: Int? = null,
    @SerialName("TeamConductScore") val teamConductScore: Int? = null,
    @SerialName("QualificationStatus") val qualificationStatus: String? = null,// ConfirmedQualified, Eliminated
    @SerialName("IsLive") val isLive: Boolean? = null,
    @SerialName("Team") val team: StandingTeamMetadata? = null,
    @SerialName("StartDate") val startDate: String? = null,
    @SerialName("EndDate") val endDate: String? = null,
    @SerialName("FairPlayCoefficient") val fairPlayCoefficient: Double? = null,
    @SerialName("WinByExtraTime") val winByExtraTime: Int? = null,
    @SerialName("WinByPenalty") val winByPenalty: Int? = null,
    @SerialName("MatchResults") val matchResults: List<StandingMatch>? = null,
    @SerialName("Properties") val properties: Map<String, JsonElement>? = null,
    @SerialName("IsUpdateable") val isUpdateable: Boolean? = null
)

@Serializable
data class StandingTeamMetadata(
    @SerialName("IdTeam") val idTeam: String? = null,
    @SerialName("IdConfederation") val idConfederation: String? = null,
    @SerialName("ActiveStatus") val activeStatus: Int? = null,
    @SerialName("Type") val type: Int? = null,
    @SerialName("AgeType") val ageType: Int? = null,
    @SerialName("FootballType") val footballType: Int? = null,
    @SerialName("Gender") val gender: Int? = null,
    @SerialName("Name") val name: List<LocalizedText>? = null,
    @SerialName("IdAssociation") val idAssociation: String? = null,
    @SerialName("City") val city: String? = null,
    @SerialName("IdCountry") val idCountry: String? = null,
    @SerialName("PostalCode") val postalCode: String? = null,
    @SerialName("ShortClubName") val shortClubName: String? = null,
    @SerialName("Abbreviation") val abbreviation: String? = null,
    @SerialName("Street") val street: String? = null,
    @SerialName("FoundationYear") val foundationYear: Int? = null,
    @SerialName("PictureUrl") val pictureUrl: String? = null,
    @SerialName("DisplayName") val displayName: List<LocalizedText>? = null
)

@Serializable
data class StandingMatch(
    @SerialName("IdMatch") val idMatch: String? = null,
    @SerialName("StartTime") val startTime: String? = null,
    @SerialName("Result") val result: Int? = null,
    @SerialName("IdGroup") val idGroup: String? = null,
    @SerialName("IdStage") val idStage: String? = null,
    @SerialName("HomeTeamScore") val homeTeamScore: Int? = null,
    @SerialName("AwayTeamScore") val awayTeamScore: Int? = null,
    @SerialName("HomeTeamPenaltyScore") val homeTeamPenaltyScore: Int? = null,
    @SerialName("AwayTeamPenaltyScore") val awayTeamPenaltyScore: Int? = null,
    @SerialName("HomeTeamId") val homeTeamId: String? = null,
    @SerialName("AwayTeamId") val awayTeamId: String? = null
)