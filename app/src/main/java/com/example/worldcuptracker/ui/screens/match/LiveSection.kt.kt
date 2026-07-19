package com.example.worldcuptracker.ui.screens.match

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.worldcuptracker.fifaprivate.MatchUiState
import com.example.worldcuptracker.fifaprivate.api.MatchEventType
import com.example.worldcuptracker.fifaprivate.text
import com.example.worldcuptracker.ui.CountryImage
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun LiveSection(uiState: MatchUiState, refetchTimeline: () -> Unit) {
    // Keeps the latest lambda reference without restarting the LaunchedEffect
    val currentRefetchTimeline by rememberUpdatedState(refetchTimeline)

    // LaunchedEffect(Unit) runs once when the composable enters the composition
    LaunchedEffect (Unit) {
        while (isActive) {
            delay(5_000L.milliseconds) // Wait for 10 seconds
            currentRefetchTimeline()
            println("ABCDEF - timeline refreshed")
        }
    }

    when (uiState) {
        is MatchUiState.Success -> {
            val data = uiState.data.timeline

            LazyColumn(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                data.events!!.reversed().forEach {
                    item {
                        Card (
                            modifier = Modifier.fillMaxWidth()
                                .heightIn(min = 100.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp)
                                    .fillMaxSize()
                            ) {
                                Column(
                                    modifier = Modifier.weight(2.0f)
                                        .fillMaxHeight(),
                                    horizontalAlignment = Alignment.Start,
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Text(
                                        text = it.typeLocalized.text,
                                        style = MaterialTheme.typography.headlineMedium,
                                    )

                                    Text(
                                        text = it.eventDescription.text,
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                }
                                Column(
                                    modifier = Modifier.weight(1.0f)
                                        .fillMaxHeight(),
                                    horizontalAlignment = Alignment.End,
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Text(
                                        text = it.matchMinute ?: "",
                                        style = MaterialTheme.typography.headlineMedium
                                    )

                                    val team = if (uiState.data.liveMatch.awayTeam?.idTeam == it.idTeam) uiState.data.liveMatch.awayTeam else uiState.data.liveMatch.homeTeam
                                    if (team != null) {
                                        CountryImage(team.abbreviation, scale = 2.0f)
                                    }
                                }
                            }
                        }
                    }
                }
//                item {
//                    Text("item")
//                }
            }
        }
        is MatchUiState.Loading -> {
            Text(text = "Loading...")
        }
        is MatchUiState.Error -> {
            Text(text = uiState.message)
        }
    }
}