package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val ShivshankarColorScheme =
  lightColorScheme(
    primary = CrimsonRed,
    onPrimary = PureWhite,
    primaryContainer = CrimsonRedLight,
    onPrimaryContainer = CrimsonRedDark,
    secondary = DarkGrey,
    onSecondary = PureWhite,
    secondaryContainer = SoftGreySurface,
    onSecondaryContainer = CharcoalBlack,
    tertiary = WhatsAppGreen,
    onTertiary = PureWhite,
    tertiaryContainer = SuccessGreenSoft,
    onTertiaryContainer = WhatsAppGreenDark,
    background = OffWhiteBackground,
    onBackground = CharcoalBlack,
    surface = PureWhite,
    onSurface = CharcoalBlack,
    surfaceVariant = SoftGreySurface,
    onSurfaceVariant = MediumGrey,
    outline = LightGreyBorder,
    outlineVariant = LightGreyBorder,
  )

val ShivshankarShapes =
  Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp),
  )

@Composable
fun ShivshankarTheme(content: @Composable () -> Unit) {
  MaterialTheme(
    colorScheme = ShivshankarColorScheme,
    typography = ShivshankarTypography,
    shapes = ShivshankarShapes,
    content = content,
  )
}
