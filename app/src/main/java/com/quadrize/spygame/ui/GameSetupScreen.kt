package com.quadrize.spygame.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun GameSetupScreen(onBack: () -> Unit, onStartGame: (Int) -> Unit) {
    val gameSetupViewModel: GameSetupViewModel = viewModel()
    val playerCount by gameSetupViewModel.playerCount.collectAsStateWithLifecycle()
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
            ScreenHeader()
            Spacer(modifier = Modifier.height(48.dp))
            PlayerCounter(
                playerCount = playerCount,
                onPlayerCountChange = { newCount -> gameSetupViewModel.setPlayerCount(newCount) }
            )
            Spacer(modifier = Modifier.height(48.dp))
            StartButton{ onStartGame(playerCount) }
            SetupBackButton {
                onBack()
            }
        }
    }
}

@Composable
fun StartButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.width(240.dp)
    ) {
        Text("Start Game")
    }
}

@Composable
fun PlayerCounter(playerCount: Int, onPlayerCountChange: (Int) -> Unit) {
    Text(
        text = "Choose player count"
    )
    Row(verticalAlignment = Alignment.CenterVertically) {
        TextButton(
            onClick = { onPlayerCountChange(playerCount - 1) },
            enabled = playerCount > 3
        ) {
            Text("−")
        }

        Text(
            text = playerCount.toString(),
            style = MaterialTheme.typography.titleMedium
        )

        TextButton(
            onClick = { onPlayerCountChange(playerCount + 1) },
            enabled = playerCount < 9
        ) {
            Text("+")
        }
    }

}

@Composable
fun ScreenHeader() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 24.dp)
    ) {
        Text(
            style = MaterialTheme.typography.titleLarge,
            text = "Game Setup"
        )
        Text(
            text = "One phone for the whole group of friends"
        )
    }
}

@Composable
fun SetupBackButton(onClick: () -> Unit) {
    TextButton(
        onClick = onClick
    ) {
        Text("Back")
    }
}