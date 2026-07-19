package com.example.worldcuptracker.ui.screens.match

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Copyright
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.SwapVerticalCircle
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.worldcuptracker.fifaprivate.LiveCoach
import com.example.worldcuptracker.fifaprivate.LiveGoal
import com.example.worldcuptracker.fifaprivate.LivePlayer
import com.example.worldcuptracker.fifaprivate.LiveTeamDetails
import com.example.worldcuptracker.fifaprivate.MatchUiState
import com.example.worldcuptracker.fifaprivate.PlayerPosition
import com.example.worldcuptracker.fifaprivate.PlayerStatus
import com.example.worldcuptracker.fifaprivate.StaffRole
import com.example.worldcuptracker.fifaprivate.Substitution
import com.example.worldcuptracker.fifaprivate.api.FifaPrivateApi
import com.example.worldcuptracker.fifaprivate.text
import com.example.worldcuptracker.ui.CountryImage
import com.example.worldcuptracker.ui.screens.MatchTeam
import com.example.worldcuptracker.ui.screens.scaled

@Composable
fun LineupSection(uiState: MatchUiState) {
    var selectedLineup by remember { mutableStateOf(MatchTeam.Home) }
    var selectedTeam by remember { mutableStateOf<LiveTeamDetails?>(null) }

    val goalsByPlayer by remember {
        derivedStateOf {
            val goalsMap = HashMap<String, Array<LiveGoal>>()

            selectedTeam?.goals?.forEach {
                val exists = goalsMap.getOrDefault(it.idPlayer, arrayOf())
                goalsMap[it.idPlayer!!] = exists.plus(it)
            }

            goalsMap
        }
    }

    val subsOffByPlayer by remember {
        derivedStateOf {
            val subsMap = HashMap<String, Substitution>()

            selectedTeam?.substitutions?.forEach {
                subsMap[it.idPlayerOff!!] = it
            }

            subsMap
        }
    }

    val subsOnByPlayer by remember {
        derivedStateOf {
            val subsMap = HashMap<String, Substitution>()

            selectedTeam?.substitutions?.forEach {
                subsMap[it.idPlayerOn!!] = it
            }

            subsMap
        }
    }

    val fieldPlayers by remember {
        derivedStateOf {
            val positionMap = HashMap<Int, Array<LivePlayer>>()

            selectedTeam?.players?.filter {
                it.status == PlayerStatus.Starting.value
            }?.forEach {
                val existing = positionMap.getOrDefault(it.position!!, arrayOf())
                positionMap[it.position!!] = existing.plus(it)
            }

            positionMap
        }
    }

    val subByIdPlayer by remember {
        derivedStateOf {
            val subsMap = HashMap<String, LivePlayer>()

            selectedTeam?.players?.filter {
                it.status == PlayerStatus.Substitute.value
            }?.forEach {
                subsMap[it.idPlayer!!] = it
            }

            subsMap
        }
    }

    LaunchedEffect(selectedLineup, uiState) {
        when (uiState) {
            is MatchUiState.Success -> {
                if (selectedLineup == MatchTeam.Home) {
                    selectedTeam = uiState.data.liveMatch.homeTeam
                }
                if (selectedLineup == MatchTeam.Away) {
                    selectedTeam = uiState.data.liveMatch.awayTeam
                }
            }
            else -> {}
        }
    }

    when (uiState) {
        is MatchUiState.Success -> {
            LazyColumn(
                verticalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.padding(horizontal = 18.dp)
            ) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth()
                            .padding(top = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = selectedTeam?.teamName.text,
                            style = MaterialTheme.typography.headlineMedium,
                            modifier = Modifier.weight(3.0f)
                        )

                        IconButton(
                            onClick = {
                                selectedLineup = if (selectedLineup == MatchTeam.Home) {
                                    MatchTeam.Away
                                } else {
                                    MatchTeam.Home
                                }
                            }
                        ) {
                            Icon(Icons.Default.SwapVerticalCircle, contentDescription = "Swap")
                        }

                        CountryImage(selectedTeam?.abbreviation, scale = 2.0f)
                    }
                }

                fieldPlayers.forEach { (position, players) ->
                    val position = PlayerPosition.fromInt(position)

                    item {
                        Text(
                            text = position.name,
                            style = MaterialTheme.typography.headlineSmall,
                            modifier = Modifier.padding(top = 12.dp)
                        )
                    }

                    item {
                        players.forEach {
                            PlayerListItem(
                                it,
                                goalsByPlayer[it.idPlayer],
                                subsOnByPlayer[it.idPlayer],
                                subsOffByPlayer[it.idPlayer],
                                subByIdPlayer
                            )
                        }
                    }
                }

                item {
                    Text(
                        text = "Substitutions",
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }

                item {
                    selectedTeam?.players?.filter {
                        it.status == PlayerStatus.Substitute.value
                    }?.forEach {
                        PlayerListItem(
                            it,
                            goalsByPlayer[it.idPlayer],
                            subsOnByPlayer[it.idPlayer],
                            subsOffByPlayer[it.idPlayer],
                            subByIdPlayer
                        )
                    }
                }

                item {
                    HorizontalDivider(
                        thickness = 1.dp,
                        modifier = Modifier.padding(top = 16.dp, bottom = 8.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    )
                }

                item {
                    Text(
                        text = "Coach",
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }

//                coaches
                selectedTeam?.coaches?.filter {
                    it.role == StaffRole.Main.value
                }?.forEach {
                    item {
                        CoachListItem(it)
                    }
                }

                item {
                    Text(
                        text = "Staff",
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }

                item {
                    ElevatedCard (
                        modifier = Modifier.fillMaxWidth()
                            .padding(top = 6.dp)
                    ) {
                        selectedTeam?.staffs?.forEachIndexed { index, it ->
                            Text(
                                text = it.name.text,
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                            )

                            if (index != selectedTeam?.staffs?.lastIndex) {
                                HorizontalDivider(
                                    thickness = 1.dp,
                                    color = MaterialTheme.colorScheme.surfaceVariant
                                )
                            }
                        }
                    }
                }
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

@Composable
fun PlayerListItem(it: LivePlayer, goals: Array<LiveGoal>?, subOn: Substitution?, subOff: Substitution?, subsByIdPlayer: HashMap<String, LivePlayer>) {
    ElevatedCard (
        modifier = Modifier.fillMaxWidth()
            .padding(top = 6.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                PlayerPhoto(it)

                Column(
                    modifier = Modifier.padding(8.dp),
                    verticalArrangement = Arrangement.SpaceAround
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "${it.shirtNumber}",
                            style = MaterialTheme.typography.titleLarge
                        )

                        Text(
                            it.playerName.text,
                            style = MaterialTheme.typography.titleMedium
                        )

                        if (it.captain == true) {
                            Icon(
                                Icons.Default.Copyright,
                                contentDescription = "Captain",
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    if (subOff != null) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.ArrowUpward,
                                contentDescription = "Sub in",
                                modifier = Modifier.size(12.dp),
                                tint = Color(10, 189, 92),
                            )

                            Text(
                                "${subsByIdPlayer[subOff.idPlayerOn]?.shirtNumber}",
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color(10, 189, 92),
                            )

                            Text(
                                subOff.playerOnName.text,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(10, 189, 92)
                            )
                        }
                    }

                }
            }

            Row(
                modifier = Modifier.padding(end = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                if (goals != null) {
                    Icon(
                        Icons.Default.SportsSoccer,
                        contentDescription = "Goals",
                        modifier = Modifier.size(16.dp)
                    )

                    if (goals.isNotEmpty()) {
                        Text(
                            text = "(x${goals.size})",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                if (subOn != null) {
                    Icon(
                        Icons.Default.ArrowUpward,
                        contentDescription = "Sub in",
                        modifier = Modifier.size(16.dp),
                        tint = Color(10, 189, 92),
                    )

                    Text(
                        text = subOn.minute!!.ifBlank { "HT" },
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(10, 189, 92),
                    )
                }

                if (subOff != null) {
                    Icon(
                        Icons.Default.ArrowDownward,
                        contentDescription = "Sub out",
                        modifier = Modifier.size(16.dp),
                        tint = Color(210, 4, 45),
                    )

                    Text(
                        text = subOff.minute!!.ifBlank { "HT" },
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(210, 4, 45),
                    )
                }
            }
        }
    }
}

@Composable
fun PlayerPhoto(player: LivePlayer?, scale: Float = 3.0f) {
    val baseSize = listOf(16.dp, 16.dp)
    val size = baseSize.scaled(scale)

    Box(
        modifier = Modifier
            .size(width = size[0], height = size[1])
            .clip(RectangleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant),
    ) {
        if (player != null) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(player.playerPicture?.pictureUrl)
                    .crossfade(false)
                    .build(),
                contentDescription = "Picture of ${player.playerName.text}",
                modifier = Modifier
                    .fillMaxSize().graphicsLayer{
                        scaleX = 1.5f
                        scaleY = 1.5f
                        translationY = 12.dp.toPx()
                    },
                contentScale = ContentScale.FillWidth,
                alignment = Alignment.TopCenter,
                placeholder = ColorPainter(MaterialTheme.colorScheme.surfaceVariant)
            )
        }
    }
}

@Composable
fun CoachListItem(it: LiveCoach) {
    ElevatedCard (
        modifier = Modifier.fillMaxWidth()
            .padding(top = 6.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            CoachPhoto(it)

            Text(
                text = it.name.text,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(horizontal = 12.dp),
            )
        }
    }
}

@Composable
fun CoachPhoto(coach: LiveCoach?, scale: Float = 3.0f) {
    val baseSize = listOf(16.dp, 16.dp)
    val size = baseSize.scaled(scale)

    Box(
        modifier = Modifier
            .size(width = size[0], height = size[1])
            .clip(RectangleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant),
    ) {
        if (coach != null) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(coach.pictureUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = "Picture of ${coach.name}",
                modifier = Modifier
                    .fillMaxSize()
                    .scale(1.5f)
                    .offset(y = 12.dp),
                contentScale = ContentScale.FillWidth,
                alignment = Alignment.TopCenter,
                placeholder = ColorPainter(MaterialTheme.colorScheme.surfaceVariant)
            )
        }
    }
}
