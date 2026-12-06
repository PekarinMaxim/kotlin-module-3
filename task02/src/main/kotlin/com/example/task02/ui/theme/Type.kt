package com.example.task02.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import com.example.task02.R

@OptIn(ExperimentalTextApi::class)
private val Manrope = FontFamily(
    Font(R.font.manrope, FontWeight.Normal, variationSettings = FontVariation.Settings(FontVariation.weight(400))),
    Font(R.font.manrope, FontWeight.Medium, variationSettings = FontVariation.Settings(FontVariation.weight(500))),
    Font(R.font.manrope, FontWeight.SemiBold, variationSettings = FontVariation.Settings(FontVariation.weight(600))),
    Font(R.font.manrope, FontWeight.Bold, variationSettings = FontVariation.Settings(FontVariation.weight(700))),
)

private val defaults = Typography()

internal val PaletteTypography = Typography(
    displayLarge = defaults.displayLarge.copy(fontFamily = Manrope),
    displayMedium = defaults.displayMedium.copy(fontFamily = Manrope),
    displaySmall = defaults.displaySmall.copy(fontFamily = Manrope),
    headlineLarge = defaults.headlineLarge.copy(fontFamily = Manrope, fontWeight = FontWeight.Bold),
    headlineMedium = defaults.headlineMedium.copy(fontFamily = Manrope, fontWeight = FontWeight.Bold),
    headlineSmall = defaults.headlineSmall.copy(fontFamily = Manrope, fontWeight = FontWeight.SemiBold),
    titleLarge = defaults.titleLarge.copy(fontFamily = Manrope, fontWeight = FontWeight.SemiBold),
    titleMedium = defaults.titleMedium.copy(fontFamily = Manrope),
    titleSmall = defaults.titleSmall.copy(fontFamily = Manrope),
    bodyLarge = defaults.bodyLarge.copy(fontFamily = Manrope),
    bodyMedium = defaults.bodyMedium.copy(fontFamily = Manrope),
    bodySmall = defaults.bodySmall.copy(fontFamily = Manrope),
    labelLarge = defaults.labelLarge.copy(fontFamily = Manrope, fontWeight = FontWeight.SemiBold),
    labelMedium = defaults.labelMedium.copy(fontFamily = Manrope),
    labelSmall = defaults.labelSmall.copy(fontFamily = Manrope),
)
