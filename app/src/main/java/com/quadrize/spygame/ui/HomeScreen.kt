package com.quadrize.spygame.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.quadrize.spygame.R
import com.quadrize.spygame.ui.theme.SpyGameTheme
import com.quadrize.spygame.ui.theme.SpyGlow

@Composable
fun HomeScreen() {
    var spyChosen by remember { mutableStateOf(chooseSpy(names)) }
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            HomeHeader()
            MainNavButtons()
            Text("Игроков: $playersCount")
            Text("Spy:  $spyChosen")
            SpyButton {
                spyChosen = chooseSpy(names)
            }
        }
    }
}

@Composable
private fun HomeHeader() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(336.dp)
            .drawWithCache {
                val glowCenter = Offset(size.width * 0.5f, size.height * 0.43f)
                val radius = size.width * 0.43f
                val glow = Brush.radialGradient(
                    colors = listOf(SpyGlow, SpyGlow.copy(alpha = 0f)),
                    center = glowCenter,
                    radius = radius
                )

                onDrawBehind {
                    scale(scaleX = 1f, scaleY = size.height / size.width, pivot = glowCenter) {
                        drawCircle(brush = glow, radius = radius, center = glowCenter)
                    }
                }
            }
    ) {
        HeaderImage()
        AppHeader()
    }
}

@Composable
fun HeaderImage() {
    Image(
        modifier = Modifier
            .size(240.dp),
        contentDescription = "",
        painter = painterResource(R.drawable.spy_logo)
    )
}

@Composable
fun AppHeader() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
    ) {
        Text(
            text = "SpyGame v0.1",
            style = MaterialTheme.typography.titleLarge
        )
        Text(
            text = "There's a spy among you...",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(
            modifier = Modifier.height(24.dp)
        )
    }
}

@Composable
fun MainNavButtons() {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .width(240.dp),
            onClick = {

            },
        ) {
            Text(
                modifier = Modifier.padding(horizontal = 8.dp),
                text = "New game",

                )
        }
        TextButton(
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .width(240.dp),
            colors = ButtonDefaults.textButtonColors(
                contentColor = MaterialTheme.colorScheme.onBackground
            ),
            onClick = { },
        ) {
            Text("Game rules")
        }
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    SpyGameTheme {
        HomeScreen()
    }
}


val names = listOf(
    "Аня",
    "Катя",
    "Маша"
)

val playersCount = countPlayers(names)


fun countPlayers(players: List<String>): Int {
    return players.count()
}

fun chooseSpy(players: List<String>): String {
    return players.random()
}

@Composable
fun SpyButton(onClick: () -> Unit) {
    Button(
        onClick = onClick
    ) {
        Text("Выбрать шпиона")
    }
}
