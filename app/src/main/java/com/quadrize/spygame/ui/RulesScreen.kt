package com.quadrize.spygame.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.unit.dp

@Composable
fun RulesScreen(onBack: () -> Unit) {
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
            RulesText(modifier = Modifier.weight(1f, fill = false))
            BackButton {
                onBack()
            }
        }
    }
}

@Composable
fun RulesText(modifier: Modifier = Modifier) {
    val rules = "Welcome, players!\n" +
                    "One of you is a spy. Everyone else knows the same secret location. Can you spot the spy before they figure out where you are?\n" +
                    "\n" +
                    "1. Check your role\n" +
                    "Pass the phone around. Look at your role in secret, then hide it before handing the phone to the next player. If you’re the spy, you won’t see the location.\n" +
                    "\n" +
                    "2. Ask questions\n" +
                    "Take turns asking each other questions about the location. Try something like “What would you bring here?” Give answers that show you know the place without giving it away. If you’re the spy, listen for clues and try to blend in.\n" +
                    "\n" +
                    "3. Vote for the spy\n" +
                    "When time runs out, discuss who seems suspicious and vote. If there’s a tie, vote again between the tied players. Then reveal the role of the player who got the most votes.\n" +
                    "\n" +
                    "4. Find out who wins\n" +
                    "If you vote for the wrong player, the spy wins. If you catch the spy, they get one last guess at the location. A correct guess wins the game for the spy. A wrong guess wins it for everyone else."

    val visibleCharacters = remember { Animatable(0f) }
    LaunchedEffect(rules) {
        visibleCharacters.animateTo(
            targetValue = rules.length.toFloat(),
            animationSpec = tween(durationMillis = 4_000, easing = LinearEasing)
        )
    }

    val visibleCount = visibleCharacters.value.toInt()
    val animatedRules = buildAnnotatedString {
        append(rules)
        addStyle(SpanStyle(color = Color.Transparent), visibleCount, rules.length)
    }

    Text(
        text = animatedRules,
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    )
}

@Composable
fun BackButton(onClick: () -> Unit) {
    TextButton(
        onClick = onClick
    ) {
        Text("Back")
    }
}
