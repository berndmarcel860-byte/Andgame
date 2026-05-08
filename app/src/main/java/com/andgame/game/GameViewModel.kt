package com.andgame.game

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlin.random.Random
import kotlin.math.min

class GameViewModel(
    private val laneGenerator: () -> Int = { Random.nextInt(0, 3) }
) : ViewModel() {

    var state by mutableStateOf(GameUiState(targetLane = laneGenerator().normalizeLane()))
        private set

    fun chooseLane(lane: Int) {
        if (state.gameOver) {
            state = state.copy(feedback = "Run ended. Tap Play Again!")
            return
        }

        val normalizedLane = lane.normalizeLane()
        if (normalizedLane == state.targetLane) {
            val newScore = state.score + 1
            val newCombo = state.combo + 1
            val bonusCoins = 2 + (newCombo / 3)
            val newBestScore = maxOf(state.bestScore, newScore)
            state = state.copy(
                score = newScore,
                combo = newCombo,
                coins = state.coins + bonusCoins,
                bestScore = newBestScore,
                level = 1 + (newScore / 8),
                targetLane = laneGenerator().normalizeLane(),
                feedback = "Perfect dash! +$bonusCoins coins"
            )
        } else {
            val remainingHearts = state.hearts - 1
            val gameOver = remainingHearts <= 0
            state = state.copy(
                hearts = remainingHearts.coerceAtLeast(0),
                combo = 0,
                targetLane = if (gameOver) state.targetLane else laneGenerator().normalizeLane(),
                gameOver = gameOver,
                bestScore = maxOf(state.bestScore, state.score),
                feedback = if (gameOver) {
                    "Crash! Run over at ${state.score}."
                } else {
                    "Missed lane! ${remainingHearts.coerceAtLeast(0)} hearts left"
                }
            )
        }
    }

    fun useReviveBoost() {
        val cost = 12
        if (state.coins < cost) {
            state = state.copy(feedback = "Need $cost coins for revive boost")
            return
        }
        state = state.copy(
            coins = state.coins - cost,
            hearts = min(3, state.hearts + 1),
            feedback = "Revive boost active! +1 heart"
        )
    }

    fun rewardCoins(amount: Int) {
        if (amount <= 0) {
            state = state.copy(feedback = "Invalid reward amount.")
            return
        }
        state = state.copy(
            coins = state.coins + amount,
            feedback = "Ad reward collected: +$amount coins"
        )
    }

    fun restartRun() {
        state = state.copy(
            level = 1,
            score = 0,
            combo = 0,
            hearts = 3,
            gameOver = false,
            targetLane = laneGenerator().normalizeLane(),
            feedback = "New run! Tap the glowing lane."
        )
    }

    private fun Int.normalizeLane(): Int = when {
        this < 0 -> 0
        this > 2 -> 2
        else -> this
    }
}
