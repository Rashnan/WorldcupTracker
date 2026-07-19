package com.example.worldcuptracker.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.worldcuptracker.fifaprivate.Fifa2026TournamentData
import com.example.worldcuptracker.fifaprivate.TournamentUiState
import com.example.worldcuptracker.fifaprivate.api.CalendarMatchResponse
import com.example.worldcuptracker.fifaprivate.api.MatchStatus
import com.example.worldcuptracker.fifaprivate.api.ResultType
import com.example.worldcuptracker.fifaprivate.text
import com.example.worldcuptracker.ui.CountryImage
import kotlinx.coroutines.flow.SharedFlow
import java.time.LocalDate
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

@Composable
fun ScheduleScreen(
    contentPadding: PaddingValues = PaddingValues(0.dp),
    state: TournamentUiState,
    scrollToDateEvent: SharedFlow<LocalDate>,
    goToMatch: (CalendarMatchResponse) -> Unit,
) {
    when (state) {
        is TournamentUiState.Success -> {
            if (state.data.schedule.isEmpty()) {
                return
            }
            MatchSchedule(contentPadding = contentPadding, state.data, scrollToDateEvent, goToMatch)
        }
        is TournamentUiState.Loading -> {
            LoadingScreen()
        }
        is TournamentUiState.Error -> {
            ErrorScreen(errorMessage = "Unknown Error")
        }
    }
}

fun calculateIndexForDate(data: Fifa2026TournamentData, targetDate: LocalDate): Int {
    val sortedDates = data.schedule.keys
        .map { LocalDate.parse(it) }
        .sorted()

    val closestDate = sortedDates.firstOrNull { !it.isBefore(targetDate) }
        ?: sortedDates.lastOrNull()

    return if (closestDate == null) {
        0
    }
    else {
        val closestDateStr = closestDate.toString()

        var itemCounter = 0
        var foundIndex = 0

        for ((date, matches) in data.schedule) {
            if (date == closestDateStr) {
                foundIndex = itemCounter
                break
            }

            itemCounter += 1
//            2x - 1 since we have dividers
            itemCounter += 2 * matches.size - 1
        }

        foundIndex - 1
    }
}

@Composable
fun MatchSchedule(
    contentPadding: PaddingValues,
    data: Fifa2026TournamentData,
    scrollToDateEvent: SharedFlow<LocalDate>,
    goToMatch: (CalendarMatchResponse) -> Unit,
) {
    val listState = rememberLazyListState()

    val nowDateTime = remember { ZonedDateTime.now() }

    val allMatches = remember(data.schedule) {
        data.schedule.values.flatten()
    }

    val featuredMatchId = remember(allMatches, nowDateTime) {
        allMatches.firstOrNull { match ->
            val status = MatchStatus.fromInt(match.matchStatus)
            status == MatchStatus.Live || status == MatchStatus.Upcoming
        }?.idMatch
    }

    LaunchedEffect(data) {
        val initialIndex = calculateIndexForDate(data, LocalDate.now())
        if (initialIndex > 0) {
            listState.scrollToItem(initialIndex)
        }
    }

    LaunchedEffect(scrollToDateEvent) {
        scrollToDateEvent.collect { date ->
            val targetIndex = calculateIndexForDate(data, date)
            listState.animateScrollToItem(targetIndex)
        }
    }

    LazyColumn(
        state = listState,
        contentPadding = contentPadding,
        modifier = Modifier.padding(0.dp, 12.dp)
    ) {
        var lastDate: String? = null

        data.schedule.forEach { (date, matches) ->
            val dt = LocalDate.parse(date)

            if (lastDate == null || date != lastDate) {
                item(key = "Date $date") {
                    Box(
                        modifier = Modifier
                            .padding(12.dp, 0.dp)
                            .clip(RoundedCornerShape(6.dp))
                    ) {
                        Text(
                            text = dt.format(DateTimeFormatter.ofPattern("EEEE, dd MMMM YYYY")),
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surfaceContainer)
                                .padding(4.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }
                lastDate = date
            }

            matches.forEachIndexed { index, match ->
                if (index != 0) {
                    item(key = "Divider ${match.idMatch}") {
                        HorizontalDivider(
                            modifier = Modifier.padding(24.dp, 0.dp),
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.surfaceVariant
                        )
                    }
                }

                val isFeatured = match.idMatch == featuredMatchId

                item(key = "Match-${match.idMatch}") {
                    MatchCard(match, onClick = {
                        goToMatch(match)
                    }, isFeatured = isFeatured)
                }
            }
        }
    }
}

@Composable
fun MatchCard(match: CalendarMatchResponse, onClick: () -> Unit, isFeatured: Boolean = false) {
    Card (
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp, 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isFeatured) MaterialTheme.colorScheme.inverseSurface else MaterialTheme.colorScheme.surface
        ),
        onClick = onClick
    ) {
        Text(
            text = if (!match.groupName.text.isBlank()) { match.groupName.text } else { match.stageName.text },
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier
                .fillMaxWidth()
                .padding(0.dp, 12.dp, 0.dp, 6.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                ColCountryItem(match, MatchTeam.Home)
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.padding(0.dp, 4.dp, 0.dp, 0.dp)
            ) {
                val dt = ZonedDateTime.parse(match.date)
                    .withZoneSameInstant(ZoneId.systemDefault())
                    .format(DateTimeFormatter.ofPattern("HH:mm"))

                Text(text = dt, style = MaterialTheme.typography.bodySmall)

                when (val status = MatchStatus.fromInt(match.matchStatus)) {
                    MatchStatus.Finished,
                    MatchStatus.Live -> {
                        Text(
                            text = "${match.homeTeamScore} - ${match.awayTeamScore}",
                            style = MaterialTheme.typography.headlineSmall,
                            modifier = Modifier.underlineWinner(match),
                        )

                        val resType = ResultType.fromInt(match.resultType)
                        if (resType == ResultType.Penalties) {
                            Text(
                                text = "${match.homeTeamPenaltyScore} - ${match.awayTeamPenaltyScore}",
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(0.dp, 2.dp)
                            )
                        }
                        Row {
//                            println("${match.home!!.teamName.text} - ${match.away!!.teamName.text} : ${match.matchTime!!} and ${match.matchStatus} || ${match}")

                            val timeText = if (status == MatchStatus.Finished) {
                                when (resType) {
                                    ResultType.NormalTime -> "FT - ${match.matchTime}"
                                    ResultType.ExtraTime,
                                    ResultType.Penalties -> "ET - ${match.matchTime}"
                                    else -> ""
                                }
                            } else {
                                if (match.matchTime!!.isBlank()) {
//                                    TEST THIS
                                    when (resType) {
                                        ResultType.NotFinished -> "HT"
                                        ResultType.NormalTime -> "PET"
                                        ResultType.ExtraTime -> "ET HT"
                                        ResultType.Penalties -> ""// shouldnt happen
                                    }
                                }
                                else {
                                    match.matchTime
                                }
                            }
                            Text(text = timeText, style = MaterialTheme.typography.bodySmall)

                            if (status == MatchStatus.Live) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.CenterVertically)
                                        .padding(2.dp)
                                        .size(4.dp)
                                        .clip(CircleShape)
                                        .background(Color.Red)
                                )
                            }
                        }
                    }
                    MatchStatus.Upcoming -> {
                        Text(text = "X - X", style = MaterialTheme.typography.headlineSmall)
                    }
                }
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                ColCountryItem(match, MatchTeam.Away)
            }
        }
    }
}

fun List<Dp>.scaled(factor: Float) = map { it * factor }

enum class MatchTeam {
    Home, Away
}

@Composable
fun ColCountryItem(
    match: CalendarMatchResponse,
    team: MatchTeam,
    scale: Float = 3.0f,
    fullName: Boolean = false,
    textPadding: PaddingValues = PaddingValues(horizontal = 4.dp, vertical = 10.dp)
) {
    val (team, placeholder) = when (team) {
        MatchTeam.Away -> match.away to match.placeHolderA
        MatchTeam.Home -> match.home to match.placeHolderB
    }
    CountryImage(team?.abbreviation, scale = scale)

    Row {
        Text(
            text = if (team != null) { if (fullName) team.teamName!!.text else team.abbreviation!! } else { placeholder!! },
            modifier = Modifier.padding(textPadding),
            style = MaterialTheme.typography.titleMedium
        )
    }
}

fun Modifier.underlineWinner(match: CalendarMatchResponse): Modifier = this.drawBehind {
    if (MatchStatus.fromInt(match.matchStatus) == MatchStatus.Finished && match.winner != null) {
        val side = if (match.winner == match.home!!.idTeam) {
            -12.dp.toPx()
        }
        else {
            size.width + 12.dp.toPx()
        }

        drawLine(
            color = Color(10, 189, 92),
            start = Offset(side, 0.dp.toPx()),
            end = Offset(x = side, size.height),
            strokeWidth = 4.dp.toPx()
        )
    }
}