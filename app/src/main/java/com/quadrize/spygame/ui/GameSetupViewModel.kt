package com.quadrize.spygame.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class GameSetupViewModel : ViewModel() {
    private val _playerCount = MutableStateFlow(5)
    val playerCount = _playerCount.asStateFlow()

    fun setPlayerCount(count: Int) {
        if (
            count > 2 && count < 10
        ) {
            _playerCount.value = count
        }
    }
}

