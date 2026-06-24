package com.jian.avexa.core.designsystem.components

import androidx.compose.ui.Alignment
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Style configuration for the [StackedCards] widget.
 */
data class StackedCardsStyle(
    val cardWidth: Dp = 280.dp,
    val cardHeight: Dp = 380.dp,
    val horizontalOffset: Dp = 24.dp,
    val scaleDelta: Float = 0.04f,
    val rotationAngle: Float = 4.5f, // ~0.08 radians in degrees
    val maxStackedItems: Int = 3,
    val borderRadius: Dp = 24.dp,
    val shadowColor: Color = Color(0x1F000000),
    val shadowBlurRadius: Dp = 16.dp,
    val shadowOffset: Offset = Offset(0f, 8f),
    val alignment: Alignment = Alignment.BottomEnd,
    val indicatorActiveColor: Color = Color(0xFF111111),
    val indicatorInactiveColor: Color = Color(0xFFE5E5EA),
    val indicatorSize: Dp = 8.dp,
    val indicatorSpacing: Dp = 6.dp
)
