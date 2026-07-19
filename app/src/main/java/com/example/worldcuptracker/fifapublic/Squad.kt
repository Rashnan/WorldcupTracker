package com.example.worldcuptracker.fifapublic

import kotlinx.serialization.Serializable

//{
//    "id": 1,
//    "name": "Algeria",
//    "group": "j",
//    "abbr": "ALG",
//    "isEliminated": false
//},

@Serializable
data class Squad(
    val id: Int,
    val name: String,
    val group: String,
    val abbr: String,
    val isEliminated: Boolean
)