package com.jian.avexa.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jian.avexa.R
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.catalog.components.LiquidBottomTab
import com.kyant.backdrop.catalog.components.LiquidBottomTabs

// Material Symbols: Home
private val HomeIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "Home", defaultWidth = 24.dp, defaultHeight = 24.dp,
        viewportWidth = 960f, viewportHeight = 960f
    ).apply {
        path(fill = SolidColor(Color(0xFF1F1F1F))) {
            moveTo(240f, 760f)
            horizontalLineToRelative(120f)
            verticalLineToRelative(-240f)
            horizontalLineToRelative(240f)
            verticalLineToRelative(240f)
            horizontalLineToRelative(120f)
            verticalLineToRelative(-360f)
            lineTo(480f, 220f)
            lineTo(240f, 400f)
            verticalLineToRelative(360f)
            close()
            moveTo(160f, 840f)
            verticalLineToRelative(-480f)
            lineToRelative(320f, -240f)
            lineToRelative(320f, 240f)
            verticalLineToRelative(480f)
            horizontalLineTo(520f)
            verticalLineToRelative(-240f)
            horizontalLineToRelative(-80f)
            verticalLineToRelative(240f)
            horizontalLineTo(160f)
            close()
        }
    }.build()
}

// Material Symbols: Search
private val SearchIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "Search", defaultWidth = 24.dp, defaultHeight = 24.dp,
        viewportWidth = 960f, viewportHeight = 960f
    ).apply {
        path(fill = SolidColor(Color(0xFF1F1F1F))) {
            moveTo(784f, 840f)
            lineTo(532f, 588f)
            quadToRelative(-30f, 24f, -69f, 38f)
            reflectiveQuadToRelative(-83f, 14f)
            quadToRelative(-109f, 0f, -184.5f, -75.5f)
            reflectiveQuadTo(120f, 380f)
            quadToRelative(0f, -109f, 75.5f, -184.5f)
            reflectiveQuadTo(380f, 120f)
            quadToRelative(109f, 0f, 184.5f, 75.5f)
            reflectiveQuadTo(640f, 380f)
            quadToRelative(0f, 44f, -14f, 83f)
            reflectiveQuadToRelative(-38f, 69f)
            lineToRelative(252f, 252f)
            lineToRelative(-56f, 56f)
            close()
            moveTo(380f, 560f)
            quadToRelative(75f, 0f, 127.5f, -52.5f)
            reflectiveQuadTo(560f, 380f)
            quadToRelative(0f, -75f, -52.5f, -127.5f)
            reflectiveQuadTo(380f, 200f)
            quadToRelative(-75f, 0f, -127.5f, 52.5f)
            reflectiveQuadTo(200f, 380f)
            quadToRelative(0f, 75f, 52.5f, 127.5f)
            reflectiveQuadTo(380f, 560f)
            close()
        }
    }.build()
}

// Material Symbols: Person
private val PersonIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "Person", defaultWidth = 24.dp, defaultHeight = 24.dp,
        viewportWidth = 960f, viewportHeight = 960f
    ).apply {
        path(fill = SolidColor(Color(0xFF1F1F1F))) {
            moveTo(480f, 480f)
            quadToRelative(-66f, 0f, -113f, -47f)
            reflectiveQuadToRelative(-47f, -113f)
            quadToRelative(0f, -66f, 47f, -113f)
            reflectiveQuadToRelative(113f, -47f)
            quadToRelative(66f, 0f, 113f, 47f)
            reflectiveQuadToRelative(47f, 113f)
            quadToRelative(0f, 66f, -47f, 113f)
            reflectiveQuadToRelative(-113f, 47f)
            close()
            moveTo(160f, 800f)
            verticalLineToRelative(-112f)
            quadToRelative(0f, -34f, 17.5f, -62.5f)
            reflectiveQuadTo(224f, 582f)
            quadToRelative(62f, -31f, 126f, -46.5f)
            reflectiveQuadTo(480f, 520f)
            quadToRelative(66f, 0f, 130f, 15.5f)
            reflectiveQuadTo(736f, 582f)
            quadToRelative(29f, 15f, 46.5f, 43.5f)
            reflectiveQuadTo(800f, 688f)
            verticalLineToRelative(112f)
            horizontalLineTo(160f)
            close()
            moveTo(240f, 720f)
            horizontalLineToRelative(480f)
            verticalLineToRelative(-32f)
            quadToRelative(0f, -11f, -5.5f, -20f)
            reflectiveQuadTo(700f, 654f)
            quadToRelative(-54f, -27f, -109f, -40.5f)
            reflectiveQuadTo(480f, 600f)
            quadToRelative(-56f, 0f, -111f, 13.5f)
            reflectiveQuadTo(260f, 654f)
            quadToRelative(-9f, 5f, -14.5f, 14f)
            reflectiveQuadToRelative(-5.5f, 20f)
            verticalLineToRelative(32f)
            close()
            moveTo(480f, 400f)
            quadToRelative(33f, 0f, 56.5f, -23.5f)
            reflectiveQuadTo(560f, 320f)
            quadToRelative(0f, -33f, -23.5f, -56.5f)
            reflectiveQuadTo(480f, 240f)
            quadToRelative(-33f, 0f, -56.5f, 23.5f)
            reflectiveQuadTo(400f, 320f)
            quadToRelative(0f, 33f, 23.5f, 56.5f)
            reflectiveQuadTo(480f, 400f)
            close()
        }
    }.build()
}

private data class TabItem(
    val label: String,
    val icon: ImageVector
)

private val tabs = listOf(
    TabItem("首页", HomeIcon),
    TabItem("探索", SearchIcon),
    TabItem("我的", PersonIcon)
)

@Composable
fun MainScreen() {
    val isLightTheme = !isSystemInDarkTheme()
    val contentColor = if (isLightTheme) Color.Black else Color.White
    val iconColorFilter = ColorFilter.tint(contentColor)

    var selectedTabIndex by rememberSaveable { mutableIntStateOf(0) }

    val backdrop = rememberLayerBackdrop()

    Box(
        Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // Main content area
        Box(
            Modifier
                .layerBackdrop(backdrop)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when (selectedTabIndex) {
                0 -> com.jian.avexa.ui.home.HomeScreen()
                else -> {
                    BasicText(
                        text = tabs[selectedTabIndex].label,
                        style = TextStyle(
                            color = contentColor,
                            fontSize = 24.sp
                        )
                    )
                }
            }
        }

        // Floating bottom navigation bar with liquid glass effect
        LiquidBottomTabs(
            selectedTabIndex = { selectedTabIndex },
            onTabSelected = { selectedTabIndex = it },
            backdrop = backdrop,
            tabsCount = 3,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 36.dp)
                .padding(bottom = 16.dp)
        ) {
            tabs.forEachIndexed { index, tab ->
                val painter = rememberVectorPainter(tab.icon)
                LiquidBottomTab(onClick = { selectedTabIndex = index }) {
                    Box(
                        Modifier
                            .size(28.dp)
                            .paint(painter, colorFilter = iconColorFilter)
                    )
                    BasicText(
                        text = tab.label,
                        style = TextStyle(contentColor, 12.sp)
                    )
                }
            }
        }
    }
}
