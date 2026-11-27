package com.quadrize.spygame.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.quadrize.spygame.ui.theme.SpyGameTheme

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    SpyGameTheme() {
        AppHeader()
        MainNavButtons()
    }
}

@Composable
fun AppHeader() {
    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp)
    ) {
        Text(
            modifier = Modifier
                .padding(),
            text = "SpyGame v0.1"
        )
        Text(
            modifier = Modifier
                .padding(),
            text = "Среди вас есть шпион..."
        )
    }
}

@Composable
fun MainNavButtons() {
    Column() {
        Button(
            onClick = { },
        ) {
            Text(
                text = "Новая игра"
            )
        }
        Button(
            onClick = { },
        ) {
            Text(
                text = "Правила игры"
            )
        }
    }
}