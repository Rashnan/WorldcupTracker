package com.example.worldcuptracker.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.worldcuptracker.fifaprivate.api.FifaPrivateApi
import com.example.worldcuptracker.ui.screens.scaled
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    showDatePicker: Boolean = false,
    onDatePick: (LocalDate) -> Unit,

    showBackButton: Boolean = false,
    onBackClick: () -> Unit,

    onRefresh: () -> Unit,
) {
    var isDialogOpen by remember { mutableStateOf(false) }

    CenterAlignedTopAppBar(
        scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(),
        title = {
            Text(
                text = "FIFA 26",
                style = MaterialTheme.typography.headlineSmall
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary
        ),
        navigationIcon = {
            if (showBackButton) {
                IconButton(
                    onClick = onBackClick,
                    colors = IconButtonDefaults.iconButtonColors(
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back button",
                    )
                }
            }

            if (showDatePicker) {
                IconButton(
                    onClick = {
                        isDialogOpen = true
                    },
                    colors = IconButtonDefaults.iconButtonColors(
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Icon(
                        Icons.Default.CalendarMonth,
                        contentDescription = "Date picker",
                    )
                }
            }
        },
        actions = {
            IconButton(
                onClick = {
                    onRefresh();
                },
                colors = IconButtonDefaults.iconButtonColors(
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Icon(
                    Icons.Default.Refresh,
                    contentDescription = "Refresh Data",
                )
            }
        }
    )

    if (isDialogOpen) {
        val datePickerState = rememberDatePickerState()
        fun onDismiss() {
            isDialogOpen = false
        }

        DatePickerDialog(
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        val localDate = Instant.ofEpochMilli(millis)
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate()

                        onDatePick(localDate)
                        onDismiss()
                    }
                }) {
                    Text("Ok")
                }
            },
            dismissButton = {
                TextButton(onClick = { onDismiss() }) {
                    Text("Cancel")
                }
            },
            onDismissRequest = { onDismiss() }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

@Composable
fun BottomBar(navController: NavHostController, startLink: NavLinks) {
    var selectedDestination by rememberSaveable { mutableIntStateOf(startLink.ordinal) }

    NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
        NavLinks.entries
            .filter { !it.hidden }
            .forEachIndexed { index, next ->

            NavigationBarItem(
                selected = selectedDestination == index,
                onClick = {
                    navController.navigate(route = next.route)
                    selectedDestination = index
                },
                icon = {
                    Icon(
                        next.icon,
                        contentDescription = next.contentDescription
                    )
                },
                label = {
                    Text(next.label)
                }
            )
        }
    }
}


@Composable
fun CountryImage(abbreviation: String?, scale: Float = 3.0f) {
    val baseSize = listOf(24.dp, 16.dp)
    val size = baseSize.scaled(scale)

    if (abbreviation != null) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(FifaPrivateApi.getFlagUrl(idCountry = abbreviation))
                .crossfade(true)
                .build(),
            contentDescription = "Flag of $abbreviation",
            modifier = Modifier
                .size(width = size[0], height = size[1])
                .clip(RoundedCornerShape(6.dp))
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(6.dp)
                ),
            contentScale = ContentScale.Crop,
            placeholder = ColorPainter(MaterialTheme.colorScheme.surfaceVariant)
        )
    }
    else {
        Box(
            modifier = Modifier
                .size(width = size[0], height = size[1])
                .clip(RoundedCornerShape(6.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant),
        )
    }
}
