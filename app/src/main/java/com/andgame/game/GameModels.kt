package com.andgame.game

data class PuzzleLevel(
    val id: Int,
    val title: String,
    val clue: String,
    val answer: String,
    val rewardCoins: Int,
    val hintCost: Int = 4
)

data class GameUiState(
    val coins: Int = 30,
    val levelIndex: Int = 0,
    val answerInput: String = "",
    val hintText: String = "",
    val feedback: String = "Unscramble the word to win!",
    val solvedLevels: Int = 0,
    val levels: List<PuzzleLevel> = emptyList(),
    val gameCompleted: Boolean = false
) {
    val currentLevel: PuzzleLevel?
        get() = levels.getOrNull(levelIndex)
}

val defaultLevels: List<PuzzleLevel> = listOf(
    PuzzleLevel(1, "Sunny Starter", "Animal that says meow", "CAT", rewardCoins = 8),
    PuzzleLevel(2, "Family Fun", "Day after Friday", "SATURDAY", rewardCoins = 12),
    PuzzleLevel(3, "Brain Spark", "Color of clear daytime sky", "BLUE", rewardCoins = 14),
    PuzzleLevel(4, "Pro Mode", "Fastest land animal", "CHEETAH", rewardCoins = 18),
    PuzzleLevel(5, "Champion", "Planet we live on", "EARTH", rewardCoins = 20)
)
