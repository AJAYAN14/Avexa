package com.jian.avexa.core.designsystem.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.roundToInt

@Composable
fun StackedCards(
    children: List<@Composable () -> Unit>,
    modifier: Modifier = Modifier,
    style: StackedCardsStyle = StackedCardsStyle(),
    rotationEnabled: Boolean = true,
    showsScrollIndicator: Boolean = false,
    initialIndex: Int = 0,
    onIndexChanged: ((Int) -> Unit)? = null,
    enableHaptics: Boolean = true
) {
    if (children.isEmpty()) return

    val scope = rememberCoroutineScope()
    val hapticFeedback = LocalHapticFeedback.current
    val density = LocalDensity.current

    var currentIndex by remember { mutableIntStateOf(initialIndex.coerceIn(0, children.size - 1)) }

    // Two-layer state: rawOffset for drag (sync), animOffset for snap-back (async)
    var rawOffset by remember { mutableFloatStateOf(currentIndex.toFloat()) }
    val animOffset = remember { Animatable(currentIndex.toFloat()) }
    var isDragging by remember { mutableStateOf(false) }

    // The actual display value: during drag use rawOffset, after release use animOffset
    val displayOffset = if (isDragging) rawOffset else animOffset.value

    val rotationFactor by animateFloatAsState(
        targetValue = if (rotationEnabled) 1f else 0f,
        animationSpec = tween(300),
        label = "rotationFactor"
    )

    // Notify index changes and trigger haptics
    LaunchedEffect(displayOffset) {
        val newIndex = displayOffset.roundToInt().coerceIn(0, children.size - 1)
        if (newIndex != currentIndex) {
            currentIndex = newIndex
            onIndexChanged?.invoke(currentIndex)
            if (enableHaptics) {
                hapticFeedback.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            }
        }
    }

    val cardWidthPx = with(density) { style.cardWidth.toPx() }
    val horizontalOffsetPx = with(density) { style.horizontalOffset.toPx() }

    // Drag state: directly mutate rawOffset — NO coroutine, NO Animatable, ZERO latency
    val draggableState = rememberDraggableState { delta ->
        val abstractDelta = -delta / cardWidthPx
        rawOffset = (rawOffset + abstractDelta).coerceIn(0f, (children.size - 1).toFloat())
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .width(style.cardWidth + style.horizontalOffset * (style.maxStackedItems - 1).toFloat())
                .height(style.cardHeight)
                .draggable(
                    state = draggableState,
                    orientation = Orientation.Horizontal,
                    onDragStarted = {
                        // Cancel any running animation and sync rawOffset
                        animOffset.stop()
                        rawOffset = animOffset.value
                        isDragging = true
                    },
                    onDragStopped = { velocity ->
                        isDragging = false

                        // Determine snap target based on velocity
                        val flingThreshold = 1000f // Use absolute velocity in px/sec
                        val target = if (abs(velocity) > flingThreshold) {
                            if (velocity < 0) {
                                // Fling left -> next card
                                kotlin.math.ceil(rawOffset).toInt()
                            } else {
                                // Fling right -> prev card
                                kotlin.math.floor(rawOffset).toInt()
                            }
                        } else {
                            rawOffset.roundToInt()
                        }.coerceIn(0, children.size - 1)

                        // Animate from current rawOffset to target
                        scope.launch {
                            animOffset.snapTo(rawOffset)
                            animOffset.animateTo(
                                targetValue = target.toFloat(),
                                animationSpec = spring(
                                    dampingRatio = 1.0f, // 1.0 为无回弹临界阻尼
                                    stiffness = 600f
                                )
                            )
                            // Sync rawOffset after animation completes
                            rawOffset = animOffset.value
                        }
                    }
                )
        ) {
            val remainingCards = (children.size - displayOffset).coerceIn(1f, style.maxStackedItems.toFloat())
            val actualStackExtension = (remainingCards - 1f) * horizontalOffsetPx * (1f - rotationFactor)
            val maxWidthPx = constraints.maxWidth.toFloat()
            val centerX = (maxWidthPx - cardWidthPx - actualStackExtension) / 2f

            // Render from back to front (larger index rendered first)
            for (index in children.indices.reversed()) {
                val diff = index - displayOffset

                var translationX = 0f
                var scale = 1f
                var rotation = 0f
                var opacity = 1f

                val isSwipedAway = diff < 0f

                if (isSwipedAway) {
                    // 【重写核心 1】严格 1:1 跟手物理位移
                    // diff 是由 dragAmount / cardWidthPx 计算出来的，这里再乘回去，实现绝对跟手
                    translationX = diff * cardWidthPx
                    
                    // 【重写核心 2】划出时附带重力坠落感旋转（随距离逐渐偏转最大 15 度）
                    rotation = diff * 15f * rotationFactor
                    
                    // 【重写核心 3】划出时平滑淡出，而不是突然消失
                    opacity = (1f + diff).coerceIn(0f, 1f)
                    
                    scale = 1f
                } else {
                    // 【保留核心】底部卡片依然保持完美的右下角堆叠、按比例缩放和预设旋转
                    val clampedDiff = diff.coerceIn(0f, style.maxStackedItems - 1f)
                    translationX = clampedDiff * horizontalOffsetPx * (1f - rotationFactor)
                    scale = 1f - (clampedDiff * style.scaleDelta)
                    rotation = clampedDiff * style.rotationAngle * rotationFactor
                }

                if (opacity > 0f) {
                    Box(
                        modifier = Modifier
                            .graphicsLayer {
                                this.translationX = centerX + translationX
                                this.scaleX = scale
                                this.scaleY = scale
                                this.rotationZ = rotation
                                this.alpha = opacity

                                val align = style.alignment as? androidx.compose.ui.BiasAlignment
                                val originX = if (align != null) (align.horizontalBias + 1f) / 2f else 0.5f
                                val originY = if (align != null) (align.verticalBias + 1f) / 2f else 0.5f
                                this.transformOrigin = TransformOrigin(originX, originY)
                            }
                            .size(style.cardWidth, style.cardHeight)
                            .shadow(
                                elevation = style.shadowBlurRadius,
                                shape = RoundedCornerShape(style.borderRadius),
                                spotColor = style.shadowColor,
                                ambientColor = style.shadowColor
                            )
                    ) {
                        Surface(
                            shape = RoundedCornerShape(style.borderRadius),
                            modifier = Modifier.fillMaxSize(),
                            color = androidx.compose.ui.graphics.Color.Transparent
                        ) {
                            children[index]()
                        }
                    }
                }
            }
        }

        if (showsScrollIndicator) {
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                for (index in children.indices) {
                    val diff = abs(index - displayOffset)
                    val activePercentage = (1f - diff).coerceIn(0f, 1f)

                    val width = style.indicatorSize + (style.indicatorSize * 1.5f * activePercentage)
                    val color = if (activePercentage > 0.5f) {
                        style.indicatorActiveColor.copy(alpha = activePercentage)
                    } else {
                        style.indicatorInactiveColor
                    }

                    Box(
                        modifier = Modifier
                            .padding(horizontal = style.indicatorSpacing / 2)
                            .height(style.indicatorSize)
                            .width(width)
                            .background(color = color, shape = CircleShape)
                    )
                }
            }
        }
    }
}
