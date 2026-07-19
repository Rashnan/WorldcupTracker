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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.worldcuptracker.fifaprivate.MatchViewModel
import com.example.worldcuptracker.fifaprivate.TournamentUiState
import com.example.worldcuptracker.fifaprivate.api.CalendarMatchResponse
import com.example.worldcuptracker.fifaprivate.api.MatchStatus
import com.example.worldcuptracker.fifaprivate.text
import com.example.worldcuptracker.fifastats.StatsViewModel
import com.example.worldcuptracker.ui.screens.match.LineupSection
import com.example.worldcuptracker.ui.screens.match.LiveSection
import com.example.worldcuptracker.ui.screens.match.StatsScreen
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter


@Composable
fun MatchScreen(
    contentPadding: PaddingValues = PaddingValues(0.dp),
    state: TournamentUiState,
    match: CalendarMatchResponse
) {
    when (state) {
        is TournamentUiState.Success,
        is TournamentUiState.Loading -> {
            Column(
                modifier = Modifier.padding(contentPadding)
            ) {
                MatchOverview(
                    match = match,
                    isLoading = state == TournamentUiState.Loading,
                )
            }
        }
        is TournamentUiState.Error -> {
            ErrorScreen(
                state.message,
                contentPadding
            )
        }
    }
}

enum class MatchTabs(val label: String, val route:  String) {
    OVERVIEW("Overview", "/overview"),
    LIVE_BLOG("Live Blog", "/live"),
    LINEUP("Lineup", "/lineup"),
    STATS("Statistics", "/stats")
}

@Composable
fun MatchOverview(
    match: CalendarMatchResponse,
    isLoading: Boolean,
    isFeatured: Boolean = false
) {
    val navController = rememberNavController()
    val startDest = MatchTabs.LIVE_BLOG
    var selectedDest by rememberSaveable { mutableIntStateOf(startDest.ordinal) }
    val matchViewModel: MatchViewModel = viewModel(
        factory = MatchViewModel.provideFactory(idMatch = match.idMatch!!)
    )
//    val statsViewModel: StatsViewModel = viewModel(
//        factory = StatsViewModel.provideFactory(matchId = )
//    )

    FeaturedMatchCard(match, isFeatured)

    PrimaryTabRow(selectedTabIndex = selectedDest) {
        MatchTabs.entries
//            has some weird behvaior? still overrides nex match item
//            .filter {
//                !(it.route == "/lineup" && MatchStatus.fromInt(match.matchStatus) == MatchStatus.Upcoming)
//            }
            .forEachIndexed { index, dest ->
                Tab(
                    selected = selectedDest == index,
                    onClick = {
                        navController.navigate(route = dest.route)
                        selectedDest = index
                    },
                    text = {
                        Text(
                            text = dest.label,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                )
            }
    }
    NavHost(navController, startDestination = startDest.route) {
        composable(MatchTabs.OVERVIEW.route) {
            Text("Overview")
        }
        composable(MatchTabs.LIVE_BLOG.route) {
            LiveSection(matchViewModel.uiState, refetchTimeline = {
                matchViewModel.refreshMatchTimeline()
            })
        }
        composable(MatchTabs.LINEUP.route) {
            LineupSection(matchViewModel.uiState)
        }
        composable(MatchTabs.STATS.route) {
            StatsScreen(matchViewModel.uiState)
        }
    }
}

@Composable
fun FeaturedMatchCard(match: CalendarMatchResponse, isFeatured: Boolean = false) {
    Card (
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isFeatured) MaterialTheme.colorScheme.inverseSurface else MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(0.dp)
    ) {
        Text(
            text = if (!match.groupName.text.isBlank()) { match.groupName.text } else { match.stageName.text },
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier
                .fillMaxWidth()
                .padding(0.dp, 12.dp, 0.dp, 6.dp)
        )

        Row (
            modifier = Modifier
                .padding(vertical = 4.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column (horizontalAlignment = Alignment.CenterHorizontally) {
                ColCountryItem(match, MatchTeam.Home, scale = 4.0f, fullName = true)
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.padding(0.dp, 8.dp, 0.dp, 0.dp)
            ) {
                val dt = ZonedDateTime.parse(match.date)
                    .withZoneSameInstant(ZoneId.systemDefault())
                    .format(DateTimeFormatter.ofPattern("HH:mm"))

                Text(text = dt, style = MaterialTheme.typography.bodySmall)

                when (MatchStatus.fromInt(match.matchStatus)) {
                    MatchStatus.Finished,
                    MatchStatus.Live -> {
                        Text(
                            text = "${match.homeTeamScore} - ${match.awayTeamScore}",
                            style = MaterialTheme.typography.headlineSmall,
                            modifier = Modifier.underlineWinner(match)
                        )
                        if (match.awayTeamPenaltyScore != null && match.homeTeamPenaltyScore != null) {
                            Text(
                                text = "${match.homeTeamPenaltyScore} - ${match.awayTeamPenaltyScore}",
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(0.dp, 2.dp)
                            )
                        }
                        Row {
                            Text(text = match.matchTime!!, style = MaterialTheme.typography.bodySmall)

                            if (MatchStatus.fromInt(match.matchStatus) == MatchStatus.Live) {
                                Box(
                                    modifier = Modifier.align(Alignment.CenterVertically)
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
                ColCountryItem(match, MatchTeam.Away, scale = 4.0f, fullName = true)
            }
        }
    }
}
