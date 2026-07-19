package com.example.worldcuptracker.fifapublic

import kotlinx.serialization.Serializable

//{
//    "id": 1,
//    "firstName": "Rayan",
//    "lastName": "A\u00eft-Nouri",
//    "knownName": null,
//    "squadId": 1,
//    "position": "DEF",
//    "price": 4.9,
//    "status": "playing",
//    "matchStatus": null,
//    "percentSelected": 1.2,
//    "roundsSelected": {
//    "1": 1.1,
//    "2": 1.2
//},
//    "stats": {
//    "totalPoints": 0,
//    "avgPoints": 0,
//    "form": 0,
//    "lastRoundPoints": 0,
//    "roundPoints": [],
//    "nextFixtureFromActiveRound": 19,
//    "nextFixtureFromScheduledRound": 44
//},
//    "oneToWatch": false,
//    "oneToWatchText": null,
//    "qualificationRoundIds": [],
//    "fifaId": null
//},

@Serializable
data class PlayerStats(
    val totalPoints: Int,
    val avgPoints: Float,
    val form: Float,
    val lastRoundPoints: Int,
    val roundPoints: List<Int>,
    val nextFixtureFromActiveRound: Int?,
    val nextFixtureFromScheduledRound: Int?,
)

@Serializable
data class Player(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val knownName: String?,
    val squadId: Int,
    val position: String,
    val price: Float,
    val status: String,
    val matchStatus: String?,
    val percentSelected: Float,
    val roundsSelected: Map<String, Float>,
    val stats: PlayerStats,
    val oneToWatch: Boolean,
    val oneToWatchText: String?,
    val qualificationRoundIds: List<Int>,
    val fifaId: String?,
)