package com.andgame.game

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class GameViewModel(
    private val levels: List<PuzzleLevel> = defaultLevels
) : ViewModel() {

    var state by mutableStateOf(GameUiState(levels = levels))
        private set

    fun updateAnswer(value: String) {
        state = state.copy(answerInput = value)
    }

    fun submit() {
        val level = state.currentLevel ?: return
        val submittedAnswer = state.answerInput.trim().uppercase()
        if (submittedAnswer == level.answer) {
            val updatedSolved = state.solvedLevels + 1
            val nextLevel = state.levelIndex + 1
            state = state.copy(
                coins = state.coins + level.rewardCoins,
                solvedLevels = updatedSolved,
                feedback = "Great! +${level.rewardCoins} coins.",
                answerInput = "",
                hintText = "",
                levelIndex = nextLevel.coerceAtMost(levels.lastIndex),
                gameCompleted = updatedSolved >= levels.size
            )
        } else {
            state = state.copy(feedback = "Not quite. Try again or use a hint.")
        }
    }

    fun useHint() {
        val level = state.currentLevel ?: return
        if (state.coins < level.hintCost) {
            state = state.copy(feedback = "Not enough coins for a hint. Watch an ad for coins.")
            return
        }

        val revealLength = (state.hintText.length + 1).coerceAtMost(level.answer.length)
        val revealed = level.answer.take(revealLength)

        state = state.copy(
            coins = state.coins - level.hintCost,
            hintText = revealed,
            feedback = "Hint unlocked for ${level.hintCost} coins."
        )
    }

    fun rewardCoins(amount: Int) {
        if (amount <= 0) {
            state = state.copy(feedback = "Invalid reward amount.")
            return
        }
        state = state.copy(
            coins = state.coins + amount,
            feedback = "You earned $amount bonus coins from an ad!"
        )
    }

    fun nextLevel() {
        if (state.levelIndex >= levels.lastIndex) {
            state = state.copy(gameCompleted = true)
            return
        }

        state = state.copy(
            levelIndex = state.levelIndex + 1,
            answerInput = "",
            hintText = "",
            feedback = "Level up!"
        )
    }
}
