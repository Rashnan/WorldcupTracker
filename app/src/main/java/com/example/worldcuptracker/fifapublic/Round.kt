package com.example.worldcuptracker.fifapublic

import kotlinx.serialization.Serializable


//{
//    "id": 1,
//    "status": "playing" | "scheduled",
//    "startDate": "2026-06-11T20:00:00+01:00",
//    "endDate": "2026-06-18T05:00:00+01:00",
//    "tournaments": [...],
//    "stage": "GROUP"
//}

//{
//    "id": 1,
//    "period": "full_time",
//    "minutes": 98,
//    "extraMinutes": 0,
//    "venueName": "Estadio Banorte",
//    "venueCity": "Mexico City",
//    "venueNameTranslationKey": null,
//    "venueCityTranslationKey": null,
//    "venueId": 1,
//    "date": "2026-06-11T20:00:00+01:00",
//    "status": "complete",
//    "isSuspended": false,
//    "homeSquadId": 28,
//    "awaySquadId": 40,
//    "homeSquadName": "Mexico",
//    "awaySquadName": "South Africa",
//    "homeSquadAbbr": "MEX",
//    "awaySquadAbbr": "RSA",
//    "homeScore": 2,
//    "homePenaltyScore": 0,
//    "homeGoalScorersAssists": [
//    {
//        "playerId": 750,
//        "assistId": 759
//    },
//    {
//        "playerId": 748,
//        "assistId": 752
//    }
//    ],
//    "awayScore": 0,
//    "awayPenaltyScore": 0,
//    "awayGoalScorersAssists": null
//},

@Serializable
data class GoalScorerAssist(
    val playerId: Int,
    val assistId: Int?,
)

@Serializable
data class Fixture(
    val id: Int,
    val period: String?,
    val minutes: Int?,
    val extraMinutes: Int?,
    val venueName: String?,
    val venueCity: String?,
    val venueNameTranslationKey: String?,
    val venueCityTranslationKey: String?,
    val venueId: Int?,
    val date: String,
    val status: String,
    val isSuspended: Boolean,
    val homeSquadId: Int,
    val awaySquadId: Int,
    val homeSquadName: String,
    val awaySquadName: String,
    val homeSquadAbbr: String,
    val awaySquadAbbr: String,
    val homeScore: Int?,
    val homePenaltyScore: Int?,
    val homeGoalScorersAssists: List<GoalScorerAssist>?,
    val awayScore: Int?,
    val awayPenaltyScore: Int?,
    val awayGoalScorersAssists: List<GoalScorerAssist>?,
)

@Serializable
data class Round(
    val id: Int,
    val status: String,
    val startDate: String,
    val endDate: String,
    val tournaments: List<Fixture>,
    val stage: String,
)