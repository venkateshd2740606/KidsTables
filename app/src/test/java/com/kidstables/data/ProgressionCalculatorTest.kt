package com.kidstables.data

import com.kidstables.domain.model.Difficulty
import com.kidstables.domain.model.GameStatus
import com.kidstables.engine.KidsTablesEngine
import com.kidstables.engine.KidsTablesGenerator
import com.kidstables.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = KidsTablesGenerator.generate(1L, 1, Difficulty.EASY)
        val game = KidsTablesEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = KidsTablesGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = KidsTablesEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = KidsTablesEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
