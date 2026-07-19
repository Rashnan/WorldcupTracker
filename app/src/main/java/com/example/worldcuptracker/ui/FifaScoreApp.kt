package com.example.worldcuptracker.ui

import androidx.compose.foundation.layout.ExperimentalFlexBoxApi
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.worldcuptracker.fifaprivate.TournamentUiState
import com.example.worldcuptracker.fifaprivate.TournamentViewModel
import com.example.worldcuptracker.ui.screens.BracketsScreen
import com.example.worldcuptracker.ui.screens.MatchScreen
import com.example.worldcuptracker.ui.screens.ScheduleScreen
import com.example.worldcuptracker.ui.screens.SettingsScreen
import com.example.worldcuptracker.ui.screens.StandingsScreen
import kotlinx.coroutines.launch

enum class NavLinks(
    val route:  String,
    val label: String,
    val icon: ImageVector,
    val contentDescription: String,
    val hidden: Boolean = false
) {
    SCHEDULE("schedule", "Schedule", Icons.Default.CalendarMonth, "Schedule"),
    STANDINGS("standings", "Standings", Icons.Default.TableChart, "Standings"),
    BRACKETS("brackets", "Brackets", Icons.Default.Leaderboard, "Brackets"),
    MATCH("match", "Match", Icons.Default.Leaderboard, "Match", true),
    SETTINGS("settings", "Settings", Icons.Default.Settings, "Settings"),
}

@Preview
@OptIn(ExperimentalFlexBoxApi::class)
@Composable
fun FifaApp() {
    val navController = rememberNavController()
    val startRoute = NavLinks.SCHEDULE
    val tournamentsViewModel: TournamentViewModel = viewModel()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val snackBarScope = rememberCoroutineScope()

    val snackBarHostState = remember { SnackbarHostState() }

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackBarHostState)
        },
        topBar = { TopBar(
            showDatePicker = currentRoute == NavLinks.SCHEDULE.route,
            onDatePick = { date ->
                when (tournamentsViewModel.uiState) {
                    is TournamentUiState.Success -> {
                        tournamentsViewModel.triggerScrollToDate(date)
                    }
                    else -> {}
                }
            },
            onBackClick = {
                navController.navigate(NavLinks.SCHEDULE.route)
            },
            onRefresh = {
                when (navController.currentDestination?.route) {
                    NavLinks.SCHEDULE.route -> {
                        println("Refresh Matches")
                        tournamentsViewModel.refreshMatches()
                        snackBarScope.launch {
                            snackBarHostState.showSnackbar(
                                message = "Refreshed Matches",
                                duration = SnackbarDuration.Short
                            )
                        }
                    }
                    NavLinks.STANDINGS.route -> {
                        println("Refresh Standings")
                        tournamentsViewModel.refreshStandings()
                        snackBarScope.launch {
                            snackBarHostState.showSnackbar(
                                message = "Refreshed Standings",
                                duration = SnackbarDuration.Short
                            )
                        }
                    }
                }

//                tournamentsViewModel.loadTournamentData()
            }
        ) },
        bottomBar = { BottomBar(navController = navController, startRoute) }
    ) { innerPadding ->
        NavHost(navController = navController, startDestination = startRoute.route) {
            composable(NavLinks.SCHEDULE.route) {
                ScheduleScreen(
                    contentPadding = innerPadding,
                    state = tournamentsViewModel.uiState,
                    scrollToDateEvent = tournamentsViewModel.scrollToDateEvent,
                    goToMatch = { match ->
                        tournamentsViewModel.selectMatch(match)
                        navController.navigate(NavLinks.MATCH.route)
                    },
                )
            }
            composable(NavLinks.STANDINGS.route) {
                StandingsScreen(
                    contentPadding = innerPadding,
                    state = tournamentsViewModel.uiState,
                )
            }
            composable(NavLinks.SETTINGS.route) {
                SettingsScreen(contentPadding = innerPadding)
            }
            composable(NavLinks.BRACKETS.route) {
                BracketsScreen(
                    contentPadding = innerPadding,
                    state = tournamentsViewModel.uiState,
                )
            }
            composable(NavLinks.MATCH.route) {
                val match = tournamentsViewModel.selectedMatch

                if (match == null) {
                    navController.navigate(NavLinks.SCHEDULE.route)
                }

                MatchScreen(
                    contentPadding = innerPadding,
                    state = tournamentsViewModel.uiState,
                    match = tournamentsViewModel.selectedMatch!!
                )
            }
        }
    }
}
