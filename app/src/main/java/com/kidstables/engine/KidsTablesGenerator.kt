package com.kidstables.engine

import com.kidstables.domain.model.KidsTablesLevel
import com.kidstables.domain.model.Difficulty
import com.kidstables.domain.model.GenerationProfile
import com.kidstables.domain.model.MathTopic

object KidsTablesGenerator {

    fun generate(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        generationProfile: GenerationProfile = GenerationProfile()
    ): KidsTablesLevel {
        val lessonIndex = resolveLessonIndex(levelNumber, generationProfile)
        return buildLevel(seed, levelNumber, difficulty, lessonIndex, isEndless = difficulty == Difficulty.ENDLESS)
    }

    fun generateForChallenge(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty
    ): KidsTablesLevel = generate(seed, levelNumber, difficulty)

    fun seedFromLevelNumber(levelNumber: Int, difficulty: Difficulty): Long {
        val difficultyOffset = difficulty.ordinal * 100_000L
        return levelNumber.toLong() * 9973L + difficultyOffset + 42L
    }

    fun formatShareText(seed: Long, levelNumber: Int, difficulty: Difficulty): String =
        "Kids Tables Level\nSeed: $seed\nLevel: $levelNumber\nDifficulty: ${difficulty.name}"

    fun buildLevel(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        lessonIndex: Int,
        isTutorial: Boolean = false,
        isEndless: Boolean = false,
        isReview: Boolean = false,
        timedChallenge: Boolean = true
    ): KidsTablesLevel {
        val template = TablesLessonBank.byIndex(lessonIndex)
        return KidsTablesLevel(
            seed = seed,
            levelNumber = levelNumber,
            difficulty = difficulty,
            topic = MathTopic.MULTIPLICATION,
            questions = template.questions,
            timedChallenge = timedChallenge,
            isTutorial = isTutorial,
            isEndless = isEndless,
            isReview = isReview
        )
    }

    private fun resolveLessonIndex(levelNumber: Int, profile: GenerationProfile): Int {
        val base = (levelNumber - 1).coerceAtLeast(0) % TablesLessonBank.all.size
        return (base + profile.lessonOffsetModifier).coerceIn(0, TablesLessonBank.all.lastIndex)
    }
}
