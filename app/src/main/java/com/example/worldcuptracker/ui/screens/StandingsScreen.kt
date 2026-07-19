package com.example.worldcuptracker.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import coil3.size.Precision
import com.example.worldcuptracker.fifaprivate.Fifa2026TournamentData
import com.example.worldcuptracker.fifaprivate.TournamentUiState
import com.example.worldcuptracker.fifaprivate.api.FifaPrivateApi
import com.example.worldcuptracker.fifaprivate.api.QualificationStatus
import com.example.worldcuptracker.fifaprivate.text


@Composable
fun StandingsScreen(
    contentPadding: PaddingValues = PaddingValues(0.dp),
    state: TournamentUiState,
) {
    when (state) {
        is TournamentUiState.Success -> {
            GroupsSection(
                contentPadding,
                state.data,
            )
        }
        is TournamentUiState.Loading -> {
            GroupsSection(
                contentPadding,
                null,
            )
        }
        is TournamentUiState.Error -> {
            ErrorScreen(
                state.message,
                contentPadding
            )
        }
    }
}

@Immutable
data class TeamItem (
    val position: Int,
    val name: String,
    val group: String,
    val abbr: String,
    val played: Int,
    val won: Int,
    val drawn: Int,
    val lost: Int,
    val points: Int,
    val isLive: Boolean,
    val qualificationStatus: QualificationStatus,
)

@Immutable
data class GroupStandings(
    val groupName: String,
    val teams: List<TeamItem?>
)

private val TableWeights = listOf(3f, 1f, 1f, 1f, 1f, 0.9f)
private val ColorSuccess = Color(0xFF0ABD5C)
private val ColorError = Color(0xFFD44040)

@Composable
fun GroupsSection(
    contentPadding: PaddingValues,
    data: Fifa2026TournamentData?,
) {
    val groupsList = remember(data) {
        data?.standings?.map { (name, teams) ->
            GroupStandings(
                groupName = name,
                teams = teams.sortedBy { it.position }.map {
                    TeamItem(
                        position = it.position ?: 0,
                        name = it.team?.displayName.text,
                        group = it.group.text,
                        abbr = it.team?.abbreviation ?: "",
                        played = it.played ?: 0,
                        won = it.won ?: 0,
                        drawn = it.drawn ?: 0,
                        lost = it.lost ?: 0,
                        points = it.points ?: 0,
                        isLive = it.isLive ?: false,
                        qualificationStatus = QualificationStatus.valueOf(it.qualificationStatus ?: "Unknown")
                    )
                }
            )
        }?.sortedBy { it.groupName }
    }

    LazyColumn(
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.padding(12.dp).fillMaxSize()
    ) {
        item(key = "title") {
            Text(
                text = "Standings",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                textAlign = TextAlign.Center
            )
        }

        if (groupsList != null) {
            items(groupsList, key = { it.groupName }) {
                GroupCard(it.groupName, it.teams)
            }
        } else {
            items(4) {
                GroupCard(
                    groupName = "Group ${'A' + it}",
                    teams = List(4) { null }
                )
            }
        }
    }
}
@Composable
fun GroupCard(groupName: String, teams: List<TeamItem?>) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ),
        modifier = Modifier.fillMaxWidth(),
    ) {
        TableHeader(groupName)
        HorizontalDivider(color = MaterialTheme.colorScheme.surface)
        teams.forEachIndexed { index, team ->
            TableData(
                position = index + 1,
                team = team,
            )

            if (index < teams.size - 1) {
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 8.dp),
                    color = MaterialTheme.colorScheme.surface
                )
            }
        }
    }
}

@Composable
fun TableHeader(
    groupName: String
) {
    Row(
        modifier = Modifier.fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
            .background(color = MaterialTheme.colorScheme.surfaceContainerHigh)
            .padding(8.dp, 8.dp, 0.dp, 8.dp),
    ) {
        val cells = listOf(groupName, "Pts", "P", "W", "D", "L")
        cells.forEachIndexed { index, cell ->
            Text(
                text = cell,
                modifier = Modifier.weight(TableWeights[index]),
                textAlign = if (index == 0) TextAlign.Left else TextAlign.Center,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TableData(
    position: Int,
    team: TeamItem?,
) {
    Row(
        modifier = Modifier.fillMaxWidth()
            .statusIndicator(team?.qualificationStatus),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Row(
            modifier = Modifier
                .weight(TableWeights[0])
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Position number
            Text(
                text = "$position",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.width(26.dp),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.width(8.dp))
            TeamFlag(team)
            Spacer(modifier = Modifier.width(8.dp))

            // Team Name
            Text(
                text = team?.name ?: "-",
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Spacer(modifier = Modifier.width(6.dp))

            // Is Live
            if (team?.isLive == true) {
                Box(
                    modifier = Modifier.align(Alignment.CenterVertically)
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(Color.Red)
                )
            }
        }

        StatCell(team?.points?.toString() ?: "-", TableWeights[1], isBold = true);
        StatCell(team?.played?.toString() ?: "-", TableWeights[2]);
        StatCell(team?.won?.toString() ?: "-", TableWeights[3]);
        StatCell(team?.drawn?.toString() ?: "-", TableWeights[4]);
        StatCell(team?.lost?.toString() ?: "-", TableWeights[5]);
    }
}

@Composable
private fun RowScope.StatCell(text: String, weight: Float, isBold: Boolean = false) {
    Text(
        text = text,
        modifier = Modifier.weight(weight),
        textAlign = TextAlign.Center,
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal
    )
}

@Composable
private fun TeamFlag(team: TeamItem?) {
    val modifier = Modifier
        .size(width = 24.dp, height = 16.dp)
        .clip(RoundedCornerShape(2.dp))

    // Flag Image (Fetched dynamically using team abbreviation/country code)
    if (team != null) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(FifaPrivateApi.getFlagUrl(idCountry = team.abbr))
                .size(48, 32)
                .crossfade(false)
                .build(),
            contentDescription = "Flag of ${team.name}",
            modifier = modifier,
            contentScale = ContentScale.Crop,
            placeholder = ColorPainter(MaterialTheme.colorScheme.surfaceVariant)
        )
    }
    else {
        Box(modifier = modifier.background(MaterialTheme.colorScheme.surfaceVariant))
    }
}

private fun Modifier.statusIndicator(status: QualificationStatus?): Modifier = this.drawBehind {
    val color = when (status) {
        QualificationStatus.ConfirmedQualified -> ColorSuccess
        QualificationStatus.Eliminated -> ColorError
        else -> null
    }

    color?.let {
        drawLine(
            color = it,
            start = Offset(0f, 0f),
            end = Offset(0f, size.height),
            strokeWidth = 6.dp.toPx()
        )
    }
}