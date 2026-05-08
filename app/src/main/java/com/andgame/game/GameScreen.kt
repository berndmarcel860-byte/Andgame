package com.andgame.game

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andgame.ui.theme.AndgameTheme

@Composable
fun GameScreen(
    state: GameUiState,
    onAnswerChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onUseHint: () -> Unit,
    onNextLevel: () -> Unit,
    onWatchAd: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF0F172A), Color(0xFF1E3A8A))
                )
            )
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Andgame: Family Puzzle",
            style = MaterialTheme.typography.headlineSmall,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Coins: ${state.coins}", color = Color(0xFFFACC15), fontWeight = FontWeight.SemiBold)
            Text(
                text = if (state.gameCompleted) "Completed" else "Level ${state.currentLevel?.id ?: state.levels.size}",
                color = Color.White
            )
        }

        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.15f)),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = state.currentLevel?.title ?: "All levels solved!",
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = state.currentLevel?.clue ?: "You can replay and improve your coin score.",
                    color = Color.White.copy(alpha = 0.9f)
                )
                if (state.hintText.isNotEmpty()) {
                    Text("Hint: ${state.hintText}", color = Color(0xFF86EFAC))
                }
            }
        }

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = state.answerInput,
            onValueChange = onAnswerChange,
            label = { Text("Type your answer") },
            enabled = !state.gameCompleted,
            singleLine = true
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(onClick = onSubmit, enabled = !state.gameCompleted, modifier = Modifier.weight(1f)) {
                Text("Submit")
            }
            OutlinedButton(onClick = onUseHint, enabled = !state.gameCompleted, modifier = Modifier.weight(1f)) {
                Icon(Icons.Default.Lightbulb, contentDescription = null)
                Spacer(Modifier.width(4.dp))
                Text(" Hint")
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(onClick = onWatchAd, modifier = Modifier.weight(1f)) {
                Icon(Icons.Default.PlayCircle, contentDescription = null)
                Text(" Watch Ad")
            }
            OutlinedButton(
                onClick = onNextLevel,
                enabled = !state.gameCompleted,
                modifier = Modifier.weight(1f)
            ) {
                Text("Next Level")
            }
        }

        Card(
            colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.2f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = state.feedback,
                modifier = Modifier.padding(12.dp),
                color = Color.White.copy(alpha = 0.95f)
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "Solved: ${state.solvedLevels}/${state.levels.size}",
            color = Color.White.copy(alpha = 0.8f),
            modifier = Modifier.align(Alignment.End)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F172A)
@Composable
private fun GameScreenPreview() {
    AndgameTheme {
        GameScreen(
            state = GameUiState(levels = defaultLevels),
            onAnswerChange = {},
            onSubmit = {},
            onUseHint = {},
            onNextLevel = {},
            onWatchAd = {}
        )
    }
}
