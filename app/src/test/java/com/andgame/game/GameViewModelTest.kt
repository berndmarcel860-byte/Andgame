package com.andgame.game

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GameViewModelTest {

    @Test
    fun chooseLane_correctTapIncreasesScoreAndCoins() {
        val lanes = ArrayDeque(listOf(2, 1, 0))
        val viewModel = GameViewModel { lanes.removeFirst() }

        val target = viewModel.state.targetLane
        viewModel.chooseLane(target)

        assertEquals(1, viewModel.state.score)
        assertEquals(42, viewModel.state.coins)
        assertEquals(1, viewModel.state.combo)
        assertEquals(3, viewModel.state.hearts)
    }

    @Test
    fun chooseLane_wrongTapReducesHeartsAndCanGameOver() {
        val lanes = ArrayDeque(listOf(1, 1, 1, 1, 1))
        val viewModel = GameViewModel { lanes.removeFirst() }

        val wrongLane = if (viewModel.state.targetLane == 0) 1 else 0
        viewModel.chooseLane(wrongLane)
        assertEquals(2, viewModel.state.hearts)
        assertFalse(viewModel.state.gameOver)

        viewModel.chooseLane(wrongLane)
        viewModel.chooseLane(wrongLane)
        assertTrue(viewModel.state.gameOver)
        assertEquals(0, viewModel.state.hearts)
    }

    @Test
    fun useReviveBoost_spendsCoinsAndAddsHeart() {
        val lanes = ArrayDeque(listOf(0, 1, 2, 0, 1))
        val viewModel = GameViewModel { lanes.removeFirst() }

        val wrongLane = if (viewModel.state.targetLane == 0) 1 else 0
        viewModel.chooseLane(wrongLane)

        viewModel.useReviveBoost()

        assertEquals(28, viewModel.state.coins)
        assertEquals(3, viewModel.state.hearts)
        assertTrue(viewModel.state.feedback.contains("Revive"))
    }

    @Test
    fun restartRun_resetsRunButKeepsEconomyAndBest() {
        val lanes = ArrayDeque(listOf(1, 2, 0, 1, 2, 0))
        val viewModel = GameViewModel { lanes.removeFirst() }

        val target = viewModel.state.targetLane
        viewModel.chooseLane(target)
        val coinsAfterScore = viewModel.state.coins

        viewModel.restartRun()

        assertEquals(0, viewModel.state.score)
        assertEquals(3, viewModel.state.hearts)
        assertFalse(viewModel.state.gameOver)
        assertEquals(1, viewModel.state.bestScore)
        assertEquals(coinsAfterScore, viewModel.state.coins)
    }

    @Test
    fun rewardCoins_withNonPositiveAmount_doesNotAddCoins() {
        val viewModel = GameViewModel { 1 }

        viewModel.rewardCoins(0)

        assertEquals(40, viewModel.state.coins)
        assertEquals("Invalid reward amount.", viewModel.state.feedback)
    }
}
