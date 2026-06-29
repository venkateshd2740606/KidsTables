package com.kidstables.engine

import com.kidstables.domain.model.Difficulty
import com.kidstables.domain.model.KidsTablesLevel
import com.kidstables.domain.model.MathStepMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class KidsTablesEngineTest {

    @Test
    fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(KidsTablesEngine.validateLevel(level))
    }

    @Test
    fun nextVisualQuestion_advancesThroughVisuals() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsTablesEngine.createInitialGame(level)
        assertEquals(0, game.visualQuestionIndex)
        game = KidsTablesEngine.nextVisualQuestion(game)
        assertEquals(1, game.visualQuestionIndex)
    }

    @Test
    fun nextStep_advancesFromVisualToPractice() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsTablesEngine.createInitialGame(level)
        repeat(level.questions.size - 1) { game = KidsTablesEngine.nextVisualQuestion(game) }
        game = KidsTablesEngine.nextStep(game)
        assertEquals(MathStepMode.PRACTICE, game.currentStep)
    }

    @Test
    fun submitAnswer_correctAdvancesQuestion() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsTablesEngine.createInitialGame(level)
        repeat(level.questions.size - 1) { game = KidsTablesEngine.nextVisualQuestion(game) }
        game = KidsTablesEngine.nextStep(game)
        val q = level.questions[0]
        game = KidsTablesEngine.submitAnswer(game, q.correctIndex)
        assertTrue(game.lastAnswerCorrect == true)
        game = KidsTablesEngine.advanceAfterAnswer(game)
        assertEquals(1, game.currentQuestionIndex)
    }

    @Test
    fun mathLessonBank_hasAtLeast20Lessons() {
        assertTrue(TablesLessonBank.all.size >= 20)
    }

    @Test
    fun generatedLevel_isValid() {
        val level = KidsTablesGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(KidsTablesEngine.validateLevel(level))
    }

    @Test
    fun campaign_has24Levels() {
        assertEquals(24, KidsTablesLevel.CAMPAIGN_LEVELS)
    }

    @Test
    fun applyHint_eliminatesWrongOption() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsTablesEngine.createInitialGame(level)
        repeat(level.questions.size - 1) { game = KidsTablesEngine.nextVisualQuestion(game) }
        game = KidsTablesEngine.nextStep(game)
        assertTrue(KidsTablesEngine.canApplyHint(game))
        val hinted = KidsTablesEngine.applyHint(game)
        assertTrue(hinted.eliminatedPracticeOptions[0].isNotEmpty())
        assertFalse(hinted.eliminatedPracticeOptions[0].contains(level.questions[0].correctIndex))
    }
}
