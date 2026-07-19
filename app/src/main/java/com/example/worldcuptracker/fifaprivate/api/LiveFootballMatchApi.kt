package com.example.worldcuptracker.fifaprivate

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.worldcuptracker.fifaprivate.api.LocalizedText
import com.example.worldcuptracker.fifaprivate.api.MatchOfficial
import com.example.worldcuptracker.fifaprivate.api.Stadium
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName
import kotlinx.serialization.json.JsonElement

enum class PlayerPosition(val value: Int) {
    Goalkeeper(0),
    Defender(1),
    Midfielder(2),
    Attack(3);

    companion object {
        fun fromInt(value: Int?) = if (value != null) {
            entries.first { it.value == value }
        } else {
            Attack
        }
    }
}

enum class PlayerStatus(val value: Int) {
    UNKNOWN(0),
    Starting(1),
    Substitute(2);

    companion object {
        fun fromInt(value: Int?) = if (value != null) {
            entries.first { it.value == value }
        } else {
            UNKNOWN
        }
    }
}

enum class StaffRole(val value: Int) {
    Main(0),
    Secondary(1);

    companion object {
        fun fromInt(value: Int?) = if (value != null) {
            entries.first { it.value == value }
        } else {
            Main
        }
    }
}

@Serializable
data class LiveMatchResponse(
    @SerialName("IdMatch") val idMatch: String? = null,
    @SerialName("IdStage") val idStage: String? = null,
    @SerialName("IdGroup") val idGroup: String? = null,
    @SerialName("IdSeason") val idSeason: String? = null,
    @SerialName("CoverageLevel") val coverageLevel: Int? = null,
    @SerialName("IdCompetition") val idCompetition: String? = null,
    @SerialName("CompetitionName") val competitionName: List<LocalizedText>? = null,
    @SerialName("SeasonName") val seasonName: List<LocalizedText>? = null,
    @SerialName("SeasonShortName") val seasonShortName: List<LocalizedText>? = null,
    @SerialName("Stadium") val stadium: Stadium? = null,
    @SerialName("ResultType") val resultType: Int? = null,
    @SerialName("MatchDay") val matchDay: Int? = null,
    @SerialName("MatchNumber") val matchNumber: Int? = null,
    @SerialName("HomeTeamPenaltyScore") val homeTeamPenaltyScore: Int? = null,
    @SerialName("AwayTeamPenaltyScore") val awayTeamPenaltyScore: Int? = null,
    @SerialName("AggregateHomeTeamScore") val aggregateHomeTeamScore: Int? = null,
    @SerialName("AggregateAwayTeamScore") val aggregateAwayTeamScore: Int? = null,
    @SerialName("Weather") val weather: LiveWeather? = null,
    @SerialName("Attendance") val attendance: String? = null,
    @SerialName("Date") val date: String? = null,
    @SerialName("LocalDate") val localDate: String? = null,
    @SerialName("MatchTime") val matchTime: String? = null,
    @SerialName("SecondHalfTime") val secondHalfTime: String? = null,
    @SerialName("FirstHalfTime") val firstHalfTime: String? = null,
    @SerialName("FirstHalfExtraTime") val firstHalfExtraTime: String? = null,
    @SerialName("SecondHalfExtraTime") val secondHalfExtraTime: String? = null,
    @SerialName("Winner") val winner: String? = null,
    @SerialName("Period") val period: Int? = null,
    @SerialName("HomeTeam") val homeTeam: LiveTeamDetails? = null,
    @SerialName("AwayTeam") val awayTeam: LiveTeamDetails? = null,
    @SerialName("BallPossession") val ballPossession: JsonElement? = null,
    @SerialName("TerritorialPossesion") val territorialPossesion: JsonElement? = null,
    @SerialName("TerritorialThirdPossesion") val territorialThirdPossesion: JsonElement? = null,
    @SerialName("Officials") val officials: List<MatchOfficial>? = null,
    @SerialName("MatchStatus") val matchStatus: Int? = null,
    @SerialName("GroupName") val groupName: List<LocalizedText>? = null,
    @SerialName("StageName") val stageName: List<LocalizedText>? = null,
    @SerialName("OfficialityStatus") val officialityStatus: Int? = null,
    @SerialName("TimeDefined") val timeDefined: Boolean? = null,
    @SerialName("Properties") val properties: MatchProperties? = null,
    @SerialName("IsUpdateable") val isUpdateable: Boolean? = null
)

@Serializable
data class LiveWeather(
    @SerialName("Humidity") val humidity: String? = null,
    @SerialName("Temperature") val temperature: String? = null,
    @SerialName("WindSpeed") val windSpeed: String? = null,
    @SerialName("Type") val type: Int? = null,
    @SerialName("TypeLocalized") val typeLocalized: List<LocalizedText>? = null
)

@Serializable
data class MatchProperties(
    @SerialName("IdIFES") val idIfes: String? = null
)

@Serializable
data class LiveTeamDetails(
    @SerialName("Score") val score: Int? = null,
    @SerialName("Side") val side: Int? = null,
    @SerialName("IdTeam") val idTeam: String? = null,
    @SerialName("PictureUrl") val pictureUrl: String? = null,
    @SerialName("IdCountry") val idCountry: String? = null,
    @SerialName("TeamType") val teamType: Int? = null,
    @SerialName("AgeType") val ageType: Int? = null,
    @SerialName("Tactics") val tactics: String? = null,
    @SerialName("TeamName") val teamName: List<LocalizedText>? = null,
    @SerialName("Abbreviation") val abbreviation: String? = null,
    @SerialName("Coaches") val coaches: List<LiveCoach>? = null,
    @SerialName("Players") val players: List<LivePlayer>? = null,
    @SerialName("Bookings") val bookings: List<LiveBooking>? = null,
    @SerialName("Goals") val goals: List<LiveGoal>? = null,
    @SerialName("Substitutions") val substitutions: List<Substitution>? = null,
    @SerialName("Staffs") val staffs: List<LiveStaff>? = null,
    @SerialName("FootballType") val footballType: Int? = null,
    @SerialName("Gender") val gender: Int? = null,
    @SerialName("IdAssociation") val idAssociation: String? = null,
    @SerialName("ShortClubName") val shortClubName: String? = null
)

@Serializable
data class LiveGoal(
    @SerialName("Type") val type: Int? = null,
    @SerialName("IdPlayer") val idPlayer: String? = null,
    @SerialName("Minute") val minute: String? = null,
    @SerialName("IdAssistPlayer") val idAssistPlayer: String? = null,
    @SerialName("Period") val period: Int? = null,
    @SerialName("IdGoal") val idGoal: String? = null,
    @SerialName("IdTeam") val idTeam: String? = null
)

@Serializable
data class Substitution(
    @SerialName("IdEvent") val idEvent: String? = null,
    @SerialName("Period") val period: Int? = null,
    @SerialName("Reason") val reason: Int? = null,
    @SerialName("SubstitutePosition") val substitutePosition: Int? = null,
    @SerialName("IdPlayerOff") val idPlayerOff: String? = null,
    @SerialName("IdPlayerOn") val idPlayerOn: String? = null,
    @SerialName("PlayerOffName") val playerOffName: List<LocalizedText>? = null,
    @SerialName("PlayerOnName") val playerOnName: List<LocalizedText>? = null,
    @SerialName("Minute") val minute: String? = null,
    @SerialName("IdTeam") val idTeam: String? = null
)

@Serializable
data class LiveCoach(
    @SerialName("IdCoach") val idCoach: String? = null,
    @SerialName("IdCountry") val idCountry: String? = null,
    @SerialName("PictureUrl") val pictureUrl: String? = null,
    @SerialName("Name") val name: List<LocalizedText>? = null,
    @SerialName("Alias") val alias: List<LocalizedText>? = null,
    @SerialName("Role") val role: Int? = null,
    @SerialName("SpecialStatus") val specialStatus: Int? = null
)

@Serializable
data class LivePlayer(
    @SerialName("IdPlayer") val idPlayer: String? = null,
    @SerialName("IdTeam") val idTeam: String? = null,
    @SerialName("ShirtNumber") val shirtNumber: Int? = null,
    @SerialName("Status") val status: Int? = null,
    @SerialName("SpecialStatus") val specialStatus: Int? = null,
    @SerialName("Captain") val captain: Boolean? = null,
    @SerialName("PlayerName") val playerName: List<LocalizedText>? = null,
    @SerialName("ShortName") val shortName: List<LocalizedText>? = null,
    @SerialName("Position") var position: Int? = null,
    @SerialName("PlayerPicture") val playerPicture: PlayerPictureInfo? = null,
    @SerialName("FieldStatus") val fieldStatus: Int? = null,
    @SerialName("LineupX") val lineupX: Int? = null,
    @SerialName("LineupY") val lineupY: Int? = null
)

@Serializable
data class PlayerPictureInfo(
    @SerialName("Id") val id: String? = null,
    @SerialName("PictureUrl") val pictureUrl: String? = null
)

@Serializable
data class LiveBooking(
    @SerialName("Card") val card: Int? = null,
    @SerialName("Period") val period: Int? = null,
    @SerialName("IdPlayer") val idPlayer: String? = null,
    @SerialName("IdTeam") val idTeam: String? = null,
    @SerialName("Minute") val minute: String? = null
)

@Serializable
data class LiveStaff(
    @SerialName("IdStaff") val idStaff: String? = null,
    @SerialName("IdCountry") val idCountry: String? = null,
    @SerialName("Role") val role: Int? = null,
    @SerialName("Name") val name: List<LocalizedText>? = null,
    @SerialName("Alias") val alias: List<LocalizedText>? = null
)