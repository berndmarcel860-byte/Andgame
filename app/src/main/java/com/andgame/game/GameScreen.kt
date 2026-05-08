package com.andgame.game

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andgame.ui.theme.AndgameTheme

@Composable
fun GameScreen(
    state: GameUiState,
    onLaneTap: (Int) -> Unit,
    onUseBoost: () -> Unit,
    onWatchAd: () -> Unit,
    onRestart: () -> Unit
) {
    val pulseTransition = rememberInfiniteTransition(label = "pulse")
    val pulse by pulseTransition.animateFloat(
        initialValue = 0.45f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(650),
            repeatMode = RepeatMode.Reverse
        ),
        label = "lanePulse"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF020617), Color(0xFF1D4ED8), Color(0xFF06B6D4))
                )
            )
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Neon Lane Rush",
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White,
            fontWeight = FontWeight.ExtraBold
        )

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Coins ${state.coins}", color = Color(0xFFFDE047), fontWeight = FontWeight.Bold)
            Text("Level ${state.level}", color = Color.White, fontWeight = FontWeight.SemiBold)
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Score ${state.score}", color = Color.White)
            Text("Best ${state.bestScore}", color = Color.White)
            Text("Combo x${state.combo}", color = Color(0xFF4ADE80), fontWeight = FontWeight.SemiBold)
            Text("❤ ${state.hearts}", color = Color(0xFFFCA5A5), fontWeight = FontWeight.SemiBold)
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.25f)),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Tap the glowing lane", color = Color.White, fontWeight = FontWeight.Bold)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    laneLabels.forEachIndexed { lane, label ->
                        val highlighted = lane == state.targetLane
                        Button(
                            onClick = { onLaneTap(lane) },
                            enabled = !state.gameOver,
                            modifier = Modifier
                                .weight(1f)
                                .height(86.dp)
                                .alpha(if (highlighted) pulse else 0.86f)
                                .border(
                                    width = if (highlighted) 2.dp else 0.dp,
                                    color = if (highlighted) Color(0xFF67E8F9) else Color.Transparent,
                                    shape = RoundedCornerShape(16.dp)
                                ),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text(label)
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(onClick = onUseBoost, modifier = Modifier.weight(1f)) {
                Icon(Icons.Default.Bolt, contentDescription = null)
                Text(" Revive Boost")
            }
            OutlinedButton(onClick = onWatchAd, modifier = Modifier.weight(1f)) {
                Icon(Icons.Default.PlayCircle, contentDescription = null)
                Text(" Watch Ad")
            }
        }

        if (state.gameOver) {
            Button(onClick = onRestart, modifier = Modifier.fillMaxWidth()) {
                Text("Play Again")
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.22f))
        ) {
            Text(
                text = state.feedback,
                modifier = Modifier.padding(12.dp),
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = "Hypercasual one-tap challenge • Fast runs • Endless replay",
            color = Color.White.copy(alpha = 0.82f),
            modifier = Modifier.align(Alignment.End)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF020617)
@Composable
private fun HypercasualPreview() {
    AndgameTheme {
        GameScreen(
            state = GameUiState(targetLane = 2, combo = 4, score = 15, level = 2),
            onLaneTap = {},
            onUseBoost = {},
            onWatchAd = {},
            onRestart = {}
        )
    }
}
