package io.github.kormcrete.lagoon.compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** The design values behind the theme: colours, tile colours, corner radii, and sizes for touch and for desktop. */
internal object LagoonTokens {
    object Colors {
        val ground = Color(0xFFF4F7FA)
        val surface = Color(0xFFFFFFFF)
        val surfaceMuted = Color(0xFFF0F4F8)
        val track = Color(0xFFE8EDF2)
        val ink = Color(0xFF0F1B2A)
        val inkMuted = Color(0xFF4A5868)
        val inkFaint = Color(0xFFA9B5C1)
        val line = Color(0xFFDCE3EA)
        val lineSoft = Color(0xFFE3E9EF)
        val divider = Color(0xFFEDF1F5)
        val primary = Color(0xFF1868C7)
        val onPrimary = Color(0xFFFFFFFF)
        val primaryStrong = Color(0xFF0F55A8)
        val primaryTint = Color(0xFFE7F1FC)
        val selection = Color(0xFFEEF5FD)
        val success = Color(0xFF0B6B66)
        val successTint = Color(0xFFE0F4F2)
        val attention = Color(0xFF8A5300)
        val attentionTint = Color(0xFFFFF1DB)
        val danger = Color(0xFFB42318)
        val dangerTint = Color(0xFFFDECEA)
        val dangerLine = Color(0xFFF2C9C4)
        val neutral = Color(0xFF4A5868)
        val neutralTint = Color(0xFFEDF0F3)
        val night = Color(0xFF0F1B2A)
        val onNight = Color(0xFFFFFFFF)
        val onNightMuted = Color(0xFFB8C4D0)
        val nightAccent = Color(0xFF3DA9FC)
        val scrim = Color(0x6B0F1B2A)
        val shadow = Color(0xFF0F1B2A)
    }

    val tiles = listOf(
        Color(0xFFE7F1FC) to Color(0xFF0F55A8),
        Color(0xFFE0F4F2) to Color(0xFF0B6B66),
        Color(0xFFFFF1DB) to Color(0xFF8A5300),
        Color(0xFFECEBFD) to Color(0xFF4B3FB0),
        Color(0xFFFDE9EC) to Color(0xFFA1283A),
        Color(0xFFEAF5E3) to Color(0xFF3D6B1F),
    )

    object Radius {
        val small = 8.dp
        val control = 12.dp
        val card = 16.dp
        val dialog = 18.dp
    }

    val mobileMetrics = LagoonMetrics(
        controlHeight = 44.dp,
        buttonHeight = 52.dp,
        rowHeight = 60.dp,
        touchTarget = 44.dp,
        gutter = 16.dp,
        gap = 12.dp,
        titleSize = 30.sp,
        headlineSize = 26.sp,
        bodySize = 15.sp,
        smallSize = 13.sp,
        labelSize = 12.sp,
    )

    val desktopMetrics = LagoonMetrics(
        controlHeight = 36.dp,
        buttonHeight = 36.dp,
        rowHeight = 46.dp,
        touchTarget = 30.dp,
        gutter = 24.dp,
        gap = 16.dp,
        titleSize = 26.sp,
        headlineSize = 20.sp,
        bodySize = 14.sp,
        smallSize = 13.sp,
        labelSize = 12.sp,
    )
}
