package com.andgame.game

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GameViewModelTest {

    @Test
    fun submitCorrectAnswer_rewardsCoinsAndAdvancesLevel() {
        val viewModel = GameViewModel(
            levels = listOf(
                PuzzleLevel(1, "L1", "A", "CAT", rewardCoins = 10),
                PuzzleLevel(2, "L2", "B", "DOG", rewardCoins = 12)
            )
        )

        viewModel.updateAnswer("cat")
        viewModel.submit()

        assertEquals(40, viewModel.state.coins)
        assertEquals(1, viewModel.state.solvedLevels)
        assertEquals(1, viewModel.state.levelIndex)
        assertTrue(viewModel.state.feedback.contains("Great!"))
    }

    @Test
    fun useHint_spendsCoinsAndRevealsLetter() {
        val viewModel = GameViewModel(
            levels = listOf(
                PuzzleLevel(1, "L1", "A", "CODE", rewardCoins = 8, hintCost = 5)
            )
        )

        viewModel.useHint()

        assertEquals(25, viewModel.state.coins)
        assertEquals("C", viewModel.state.hintText)
    }

    @Test
    fun rewardCoins_addsCoins() {
        val viewModel = GameViewModel(levels = listOf(PuzzleLevel(1, "L1", "A", "CAT", rewardCoins = 5)))

        viewModel.rewardCoins(20)

        assertEquals(50, viewModel.state.coins)
        assertTrue(viewModel.state.feedback.contains("20"))
    }

    @Test
    fun rewardCoins_withNonPositiveAmount_doesNotAddCoins() {
        val viewModel = GameViewModel(levels = listOf(PuzzleLevel(1, "L1", "A", "CAT", rewardCoins = 5)))

        viewModel.rewardCoins(0)

        assertEquals(30, viewModel.state.coins)
        assertEquals("Invalid reward amount.", viewModel.state.feedback)
    }
}
