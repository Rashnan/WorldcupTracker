package com.example.worldcuptracker.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.worldcuptracker.fifaprivate.Fifa2026TournamentData
import com.example.worldcuptracker.fifaprivate.TournamentUiState
import com.example.worldcuptracker.fifaprivate.WorldCupStages
import com.example.worldcuptracker.fifaprivate.api.CalendarMatchResponse
import com.example.worldcuptracker.fifaprivate.text

@Composable
fun BracketsScreen(
    contentPadding: PaddingValues = PaddingValues(0.dp),
    state: TournamentUiState,
) {
    when (state) {
        is TournamentUiState.Success -> {
            BracketRender(contentPadding, state.data)
        }
        is TournamentUiState.Loading -> {
            BracketRender(contentPadding, null)
        }
        is TournamentUiState.Error -> {
            ErrorScreen(
                state.message,
                contentPadding
            )
        }
    }
}

@Composable
fun BracketRender(
    contentPadding: PaddingValues,
    data: Fifa2026TournamentData?
) {
    val stages = remember(data) {
        val stagesMap: MutableMap<String, MutableList<CalendarMatchResponse>> =
            WorldCupStages.entries.associate { stage ->
                stage.stageId to mutableListOf<CalendarMatchResponse>()
            }.toMutableMap()

        val stageNames = mutableMapOf<String, String>()

        data?.schedule?.entries?.forEach { (day, matches) ->
            if (matches.isNotEmpty()) {
                val stageId = matches[0].idStage

                if (stageId != null) {
                    if (!stageNames.contains(stageId)) {
                        stageNames[stageId] = matches[0].stageName.text
                    }

                    val stageMatches = stagesMap.getOrPut(stageId) { mutableListOf() }
                    stageMatches.addAll(matches)
                }
            }
        }

//        anything that has a stageId will have a stageName
        stagesMap
            .filterKeys { stageId -> stageId != WorldCupStages.GROUP_STAGE.stageId || stageId != WorldCupStages.THIRD_PLACE_PLAYOFF.stageId }
            .mapKeys { (stageId, _) -> stageNames[stageId] ?: "Stage" }
    }

    Column (
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.padding(contentPadding)
            .padding(12.dp).fillMaxSize()
    ) {
        Text(
            text = "Brackets",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            textAlign = TextAlign.Center
        )

        Row(
            modifier = Modifier.fillMaxSize()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(text = "hi")
                Text(text = "hi2")
                Text(text = "hi3")
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(text = "hi")
                Text(text = "hi2")
                Text(text = "hi3")
            }
        }
    }
}