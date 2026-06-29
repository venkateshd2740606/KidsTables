package com.kidstables.multiplayer

import com.kidstables.domain.model.KidsTablesGame
import com.kidstables.domain.model.Difficulty
import com.kidstables.domain.model.MathStepMode
import com.kidstables.domain.model.MultiplayerMode
import com.kidstables.domain.model.MultiplayerSession
import com.kidstables.engine.KidsTablesEngine
import com.kidstables.engine.KidsTablesGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: KidsTablesGame? = null
    private var botGame: KidsTablesGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = KidsTablesGenerator.generate(seed, 1, difficulty)
        val game = KidsTablesEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): KidsTablesGame? = playerGame

    fun applyPlayerAction(game: KidsTablesGame, action: (KidsTablesGame) -> KidsTablesGame): KidsTablesGame? {
        val current = playerGame ?: return null
        if (current != game) return null
        val updated = action(current)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): KidsTablesGame? {
        var game = botGame ?: return null
        game = when (game.currentStep) {
            MathStepMode.VISUAL -> {
                if (KidsTablesEngine.canNextVisual(game)) {
                    KidsTablesEngine.nextVisualQuestion(game)
                } else {
                    KidsTablesEngine.nextStep(game)
                }
            }
            MathStepMode.PRACTICE, MathStepMode.CHALLENGE -> {
                val answer = KidsTablesEngine.botAnswer(game) ?: return game
                val answered = KidsTablesEngine.submitAnswer(game, answer)
                KidsTablesEngine.advanceAfterAnswer(answered)
            }
            null -> game
        }
        playerGame = game
        botGame = game
        val session = _session.value
        if (session != null && game.isCompleted) {
            _session.value = session.copy(
                remoteScore = session.remoteScore + 1,
                activePlayerName = playerName
            )
        }
        return game
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(localScore = session.localScore + 1, activePlayerName = playerName)
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(remoteScore = session.remoteScore + 1, activePlayerName = playerName)
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = KidsTablesGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = KidsTablesEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
