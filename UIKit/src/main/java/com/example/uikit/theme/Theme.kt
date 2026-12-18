package com.example.uikit.theme

import android.view.accessibility.CaptioningManager
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp


val Title1ExtraBold = TextStyle(fontWeight = FontWeight.ExtraBold, fontSize = 28.sp, color = Black)
val Title1SemiBold = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 28.sp, color = Black)

val Title2Regular = TextStyle(fontWeight = FontWeight.Normal, fontSize = 24.sp, color = Black)
val Title2SemiBold = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 24.sp, color = Black)
val Title2ExtraBold = TextStyle(fontWeight = FontWeight.ExtraBold, fontSize = 24.sp, color = Black)

val Title3Regular = TextStyle(fontWeight = FontWeight.Normal, fontSize = 20.sp, color = Black)
val Title3Medium = TextStyle(fontWeight = FontWeight.Normal, fontSize = 20.sp, color = Black)
val Title3SemiBold = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 20.sp, color = Black)
val HeadlineRegular = TextStyle(fontWeight = FontWeight.Normal, fontSize = 16.sp, color = Black)
val HeadlineMedium = TextStyle(fontWeight = FontWeight.Medium, fontSize = 16.sp, color = Black)

val TextRegular = TextStyle(fontWeight = FontWeight.Normal, fontSize = 14.sp, color = Black)
val TextMedium = TextStyle(fontWeight = FontWeight.Medium, fontSize = 14.sp, color = Black)

val CaptionRegular = TextStyle(fontWeight = FontWeight.Normal, fontSize = 14.sp, color = Black)
val CaptionSemiBold = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = Black)

val Caption2Regular = TextStyle(fontWeight = FontWeight.Normal, fontSize = 10.sp, color = Black)
val Caption2Bold = TextStyle(fontWeight = FontWeight.Bold, fontSize = 10.sp, color = Black)
val AppTypography = Typography(
    headlineLarge = Title1ExtraBold,
    headlineMedium = Title2ExtraBold,
    headlineSmall = Title3SemiBold,
    titleMedium = HeadlineMedium,
    bodyLarge = TextRegular,
    bodyMedium = CaptionRegular,
    bodySmall = Caption2Regular
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryPink,
    onPrimary = White,
    background = White,
    onBackground = Black,
    surface = White,
    onSurface = Black,
    error = AccentError,
    onError = White
)

@Composable
fun GameTimeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = AppTypography,
        content = content
    )
}