package com.example.worldcuptracker.fifastats.api

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

const val FDH_API_V1_URL = "https://fdh-api.fifa.com/v1/"

// Custom JSON configuration to handle dynamic payloads and avoid
// crashes when FIFA updates their internal endpoints with new fields.
val json = Json {
    ignoreUnknownKeys = true
    coerceInputValues = true
    isLenient = true
}

val logging = HttpLoggingInterceptor().apply {
    level = HttpLoggingInterceptor.Level.BODY
}
val client = OkHttpClient.Builder()
    .addInterceptor(logging)
    .build()

private val retrofit = Retrofit.Builder()
    .client(client)
    .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
    .baseUrl(FDH_API_V1_URL)
    .build()


object FifaStatsApi {
    val service: FifaStatsService by lazy {
        retrofit.create(FifaStatsService::class.java)
    }
}

interface FifaStatsService {
    @GET("stats/match/{matchId}/players.json")
    suspend fun getMatchPlayerStatistics(
        @Path("matchId") matchId: String,
        @Query("language") language: String = "en"
    ): MatchPlayerStatsResponse

    @GET("stats/match/{matchId}/team.json")
    suspend fun getMatchTeamStatistics(
        @Path("matchId") matchId: String,
        @Query("language") language: String = "en"
    ): MatchTeamStatsResponse

    @GET("powerranking/match/{matchId}.json")
    suspend fun getPlayersRanking(
        @Path("matchId") matchId: String,
        @Query("language") language: String = "en"
    ): MatchRankingsResponse
}