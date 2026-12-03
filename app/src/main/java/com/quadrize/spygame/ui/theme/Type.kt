package com.quadrize.spygame.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.quadrize.spygame.R

val CinzelFontFamily = FontFamily(
    Font(R.font.cinzel_regular, FontWeight.Normal),
    Font(R.font.cinzel_medium, FontWeight.Medium),
    Font(R.font.cinzel_semibold, FontWeight.SemiBold),
    Font(R.font.cinzel_bold, FontWeight.Bold),
    Font(R.font.cinzel_extrabold, FontWeight.ExtraBold),
    Font(R.font.cinzel_black, FontWeight.Black)
)

val InterFontFamily = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_semibold, FontWeight.SemiBold),
    Font(R.font.inter_bold, FontWeight.Bold),
)

private val TitleStyle = TextStyle(
    fontFamily = CinzelFontFamily,
    fontWeight = FontWeight.Bold
)

private val BodyStyle = TextStyle(
    fontFamily = InterFontFamily,
    fontWeight = FontWeight.Normal
)

private val ButtonLabelStyle = BodyStyle.copy(fontWeight = FontWeight.Bold)

val Typography = Typography(
    titleLarge = TitleStyle.copy(fontSize = 42.sp, lineHeight = 48.sp),
    titleMedium = TitleStyle.copy(fontSize = 24.sp, lineHeight = 32.sp),
    titleSmall = TitleStyle.copy(fontSize = 18.sp, lineHeight = 24.sp),
    bodyLarge = BodyStyle.copy(fontSize = 18.sp, lineHeight = 26.sp),
    bodyMedium = BodyStyle.copy(fontSize = 16.sp, lineHeight = 24.sp),
    bodySmall = BodyStyle.copy(fontSize = 12.sp, lineHeight = 16.sp),
    labelLarge = ButtonLabelStyle.copy(fontSize = 20.sp, lineHeight = 28.sp),
    labelMedium = ButtonLabelStyle.copy(fontSize = 14.sp, lineHeight = 20.sp),
    labelSmall = ButtonLabelStyle.copy(fontSize = 12.sp, lineHeight = 16.sp)
)
