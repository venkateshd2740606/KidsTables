package com.kidstables.domain.repository

import com.kidstables.domain.model.Achievement
import com.kidstables.domain.model.ChallengeRecord
import com.kidstables.domain.model.ChallengeType
import com.kidstables.domain.model.KidsTablesGame
import com.kidstables.domain.model.KidsTablesLevel
import com.kidstables.domain.model.Difficulty
import com.kidstables.domain.model.EconomyState
import com.kidstables.domain.model.PuzzleProfile
import com.kidstables.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): KidsTablesGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): KidsTablesGame
    suspend fun createTutorialGame(tutorialIndex: Int): KidsTablesGame?
    suspend fun createEndlessGame(wave: Int): KidsTablesGame
    suspend fun saveGame(game: KidsTablesGame): Long
    suspend fun getGame(gameId: Long): KidsTablesGame?
    suspend fun getInProgressGame(): KidsTablesGame?
    fun observeInProgressGame(): Flow<KidsTablesGame?>
    suspend fun completeGame(game: KidsTablesGame): KidsTablesGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): KidsTablesLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): KidsTablesGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: KidsTablesGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: KidsTablesGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.kidstables.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.kidstables.domain.model.UserPreferences) -> com.kidstables.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
