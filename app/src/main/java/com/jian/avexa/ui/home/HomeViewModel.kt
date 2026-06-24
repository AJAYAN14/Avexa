package com.jian.avexa.ui.home

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

data class CardItem(val id: Int, val color: Color, val title: String)

data class HomeUiState(
    val cards: List<CardItem> = emptyList(),
    val isRotationEnabled: Boolean = true,
    val showsScrollIndicator: Boolean = true
)

@HiltViewModel
class HomeViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        // Load mock data matching the screenshot style (Red, Orange, Yellow)
        val mockCards = listOf(
            CardItem(1, Color(0xFFFF3B30), "Red Card"),
            CardItem(2, Color(0xFFFF9500), "Orange Card"),
            CardItem(3, Color(0xFFFFCC00), "Yellow Card"),
            CardItem(4, Color(0xFF4CD964), "Green Card"),
            CardItem(5, Color(0xFF5AC8FA), "Blue Card")
        )
        _uiState.value = _uiState.value.copy(cards = mockCards)
    }

    fun toggleRotation(enabled: Boolean) {
        _uiState.value = _uiState.value.copy(isRotationEnabled = enabled)
    }

    fun toggleScrollIndicator(enabled: Boolean) {
        _uiState.value = _uiState.value.copy(showsScrollIndicator = enabled)
    }
}
