package com.example.worldcuptracker.fifastats.api

import com.example.worldcuptracker.fifaprivate.api.LocalizedText
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PlayerPicture(
    @SerialName("id") val id: String? = null,
    @SerialName("pictureUrl") val pictureUrl: String? = null
)

@Serializable
data class OutfieldPlayer(
    @SerialName("teamId") val teamId: Int,
    @SerialName("teamName") val teamName: List<LocalizedText>? = null,
    @SerialName("teamFlag") val teamFlag: String? = null,
    @SerialName("playerId") val playerId: Int,
    @SerialName("attackingRank") val attackingRank: Int,
    @SerialName("defensiveRank") val defensiveRank: Int,
    @SerialName("creativityRank") val creativityRank: Int,
    @SerialName("attackingScore") val attackingScore: Double,
    @SerialName("defensiveScore") val defensiveScore: Double,
    @SerialName("creativityScore") val creativityScore: Double,
    @SerialName("attackingRankChange") val attackingRankChange: Int? = null,
    @SerialName("defensiveRankChange") val defensiveRankChange: Int? = null,
    @SerialName("creativityRankChange") val creativityRankChange: Int? = null,
    @SerialName("attackingRankWithinTeam") val attackingRankWithinTeam: Int,
    @SerialName("defensiveRankWithinTeam") val defensiveRankWithinTeam: Int,
    @SerialName("creativityRankWithinTeam") val creativityRankWithinTeam: Int,
    @SerialName("playerName") val playerName: List<LocalizedText>? = null,
    @SerialName("playerPicture") val playerPicture: PlayerPicture? = null
)

@Serializable
data class Goalkeeper(
    @SerialName("teamId") val teamId: Int,
    @SerialName("teamName") val teamName: List<LocalizedText>? = null,
    @SerialName("teamFlag") val teamFlag: String? = null,
    @SerialName("playerId") val playerId: Int,
    @SerialName("inPossessionRank") val inPossessionRank: Int,
    @SerialName("inPossessionScore") val inPossessionScore: Double,
    @SerialName("defendingTheGoalRank") val defendingTheGoalRank: Int,
    @SerialName("defendingTheGoalScore") val defendingTheGoalScore: Double,
    @SerialName("inPossessionRankChange") val inPossessionRankChange: Int? = null,
    @SerialName("defendingTheGoalRankChange") val defendingTheGoalRankChange: Int? = null,
    @SerialName("playerName") val playerName: List<LocalizedText>? = null,
    @SerialName("playerPicture") val playerPicture: PlayerPicture? = null
)

@Serializable
data class MatchRankingsResponse(
    @SerialName("competitionId") val competitionId: Int,
    @SerialName("matchId") val matchId: Int,
    @SerialName("period") val period: Int,
    @SerialName("fullTime") val fullTime: Boolean,
    @SerialName("messageTimeUtc") val messageTimeUtc: String? = null,
    @SerialName("outfieldPlayers") val outfieldPlayers: List<OutfieldPlayer>? = null,
    @SerialName("goalkeepers") val goalkeepers: List<Goalkeeper>? = null
)