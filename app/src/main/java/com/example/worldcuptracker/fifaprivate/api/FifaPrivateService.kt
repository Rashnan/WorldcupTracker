package com.example.worldcuptracker.fifaprivate.api

import com.example.worldcuptracker.fifaprivate.LiveMatchResponse
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.HttpException
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import java.io.IOException

const val PRIVATE_API_V3_URL = "https://api.fifa.com/api/v3/"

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
    .baseUrl(PRIVATE_API_V3_URL)
    .build()

object FifaPrivateApi {
    val service: FifaPrivateService by lazy {
        retrofit.create(FifaPrivateService::class.java)
    }

    /**
     * Helper utility to construct country flag URLs for image loading libraries (e.g., Coil or Glide).
     * Example: getFlagUrl("sq", "5", "CAN") -> https://api.fifa.com/api/v3/picture/flags-sq-5/CAN
     */
    fun getFlagUrl(format: String = "sq", size: String = "5", idCountry: String): String {
        return "${PRIVATE_API_V3_URL}picture/flags-$format-$size/${idCountry.uppercase()}"
    }
}

interface FifaPrivateService {
    /**
     * DISCOVERY: Get All Live/Recent Matches
     * Lists all ongoing or recently played matches across all competitions.
     * Use this to discover active match IDs, team IDs, and tournament IDs.
     */
    @GET("live/football")
    suspend fun getLiveMatches(
        @Query("language") language: String = "en"
    ): LiveMatchesResponse

    /**
     * DISCOVERY: Browse Matches by Competition
     * Lists upcoming and scheduled fixtures for a specific competition.
     * E.g., Use idCompetition = "17" for the World Cup to find all associated match and stage IDs.
     */
    @GET("calendar/matches")
    suspend fun getCalendarMatches(
        @Query("idCompetition") idCompetition: String,
        @Query("idSeason") idSeason: String? = null,
        @Query("idStage") idStage: String? = null,
        @Query("count") count: Int? = 500,
        @Query("language") language: String = "en"
    ): CalendarMatchesResponse

    /**
     * 1. Team Form API
     * Retrieves historical records and statistics for a specific team.
     */
    @GET("teamform/{idTeam}")
    suspend fun getTeamForm(
        @Path("idTeam") idTeam: String,
        @Query("idCompetition") idCompetition: String,
        @Query("to") to: String,
        @Query("count") count: Int? = null,
        @Query("language") language: String = "en"
    ): TeamFormResponse

    /**
     * 2. Calendar Standings API (Fetch Groups / Tables)
     * Retrieves standing tables and upcoming matches for a given stage of a tournament.
     */
    @GET("calendar/{idCompetition}/{idSeason}/{idStage}/standing")
    suspend fun getCalendarStandings(
        @Path("idCompetition") idCompetition: String,
        @Path("idSeason") idSeason: String,
        @Path("idStage") idStage: String? = null,
        @Query("language") language: String = "en",
        @Query("count") count: Int? = 500,
        @Query("idGroup") idGroup: String? = null
    ): CalendarStandingsResponse

    /**
     * 3. Match Timelines API
     * Returns a chronological feed of match events (cards, goals, fouls, and breaks).
     */
    @GET("timelines/{idMatch}")
    suspend fun getMatchTimeline(
        @Path("idMatch") idMatch: String,
        @Query("language") language: String = "en"
    ): MatchTimelineResponse

    /**
     * 4. Live Football Match API
     * Retrieves real-time match state, including rosters, lineups, current time, and live cards.
     */
    @GET("live/football/{idMatch}")
    suspend fun getLiveMatch(
        @Path("idMatch") idMatch: String,
        @Query("language") language: String = "en"
    ): LiveMatchResponse

    /**
     * 5. Match Calendar / Fixture API
     * Returns the fixture planning metadata, stadium properties, and official schedules.
     */
    @GET("calendar/{idMatch}")
    suspend fun getCalendarMatch(
        @Path("idMatch") idMatch: String,
        @Query("language") language: String = "en"
    ): CalendarMatchResponse
}