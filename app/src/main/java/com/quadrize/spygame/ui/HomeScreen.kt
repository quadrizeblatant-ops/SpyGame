package com.quadrize.spygame.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.quadrize.spygame.R

@Composable
fun HomeScreen() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        HeaderImage()
        AppHeader()
        MainNavButtons()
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
            modifier = Modifier,
            text = "SpyGame v0.1"
        )
        Text(
            modifier = Modifier,
            text = "Среди вас есть шпион..."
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
            onClick = { },
        ) {
            Text(
                modifier = Modifier.padding(horizontal = 8.dp),
                text = "Новая игра"
            )
        }
        Button(
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .width(240.dp),
            onClick = { },
        ) {
            Text(
                text = "Правила игры"
            )
        }
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    HomeScreen()
}