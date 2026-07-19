package com.example.worldcuptracker.fifapublic

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
//import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.http.GET


// squads.json, players.json, reounds.json
private const val API_FANTASY_URL = "https://play.fifa.com/json/fantasy/"

//private const val API_LIVE_URL = "https://api.fifa.com/api/v3/live/football"
//https://api.fifa.com/api/v3/picture/flags-sq-5/CAN
// sq=format, 5=size

// historical?
//GET
//	https://api.fifa.com/api/v3/teamform/43922?idCompetition=17&to=2026-06-12T23:59:59Z&count=5&language=en
//  https://api.fifa.com/api/v3/calendar/17/285023/289273/standing?language=en&count=200

private val retrofit = Retrofit.Builder()
    .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
    .baseUrl(API_FANTASY_URL)
    .build()

object FifaApi {
    val service: FifaService by lazy {
        retrofit.create(FifaService::class.java)
    }
}

interface FifaService {
    @GET("squads.json")
    suspend fun getTeams(): List<Squad>

    @GET("players.json")
    suspend fun getPlayers(): List<Player>

    @GET("rounds.json")
    suspend fun getRounds(): List<Round>
}
