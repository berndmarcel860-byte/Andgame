package com.andgame.game

data class GameUiState(
    val coins: Int = 40,
    val level: Int = 1,
    val score: Int = 0,
    val bestScore: Int = 0,
    val combo: Int = 0,
    val hearts: Int = 3,
    val targetLane: Int = 1,
    val feedback: String = "Tap the glowing lane!",
    val gameOver: Boolean = false
)

val laneLabels = listOf("Left", "Center", "Right")
