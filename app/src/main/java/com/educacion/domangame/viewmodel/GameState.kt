package com.educacion.domangame.viewmodel

import com.educacion.domangame.data.Word

sealed class GameState {
    object Loading : GameState()

    data class Playing(
        val words: List<Word>,
        val shuffledWords: List<Word>,
        val matches: Map<Int, Int>,
        val startTime: Long
    ) : GameState()

    data class Finished(
        val correctCount: Int,
        val totalCount: Int,
        val timeSpentMs: Long
    ) : GameState()
}