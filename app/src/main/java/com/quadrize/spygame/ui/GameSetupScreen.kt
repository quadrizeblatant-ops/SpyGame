package com.quadrize.spygame.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.internal.enableLiveLiterals
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GameSetupScreen(onBack: () -> Unit) {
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
            PlayerCounter()
            SetupBackButton {
                onBack()
            }
        }
    }
}

@Composable
fun PlayerCounter() {
    var playerCount by rememberSaveable { mutableStateOf(5) }
    Text(
        text = "Choose player count"
    )
    Row(verticalAlignment = Alignment.CenterVertically) {
        TextButton(
            onClick = { playerCount -= 1 },
            enabled = playerCount > 3
        ) {
            Text("−")
        }

        Text(
            text = playerCount.toString(),
            style = MaterialTheme.typography.titleMedium
        )

        TextButton(
            onClick = { playerCount += 1 },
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