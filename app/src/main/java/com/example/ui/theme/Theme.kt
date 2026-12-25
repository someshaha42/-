package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.core.model.ThemeMode

val InterFont = FontFamily(Font(R.font.inter, FontWeight.Normal))
val BebasNeueFont = FontFamily(Font(R.font.bebas_neue, FontWeight.Normal))
val PermanentMarkerFont = FontFamily(Font(R.font.permanent_marker, FontWeight.Normal))
val JetBrainsMonoFont = FontFamily(Font(R.font.jetbrains_mono, FontWeight.Normal))

// ---------------------------------------------------------------------------------------------
// UNIFIED BRIGHT CLEAN OPEN UI DESIGN TOKENS
// Solid light surfaces, soft translucency, high-contrast crisp icons, zero harsh dark gradients.
//   Primary Workspace : #F6F8FA (soft clean daylight white)
//   Bars / Surfaces   : #FFFFFF (crisp pure white)
//   Soft Tints / Well : #E9EEF4 (calm flat neutral)
//   Primary Accent    : #2563EB (clean solid vivid blue)
//   Success Green     : #16A34A
//   Danger Red        : #DC2626
//   Primary Ink       : #181D27 (high-contrast crisp slate)
//   Secondary Ink     : #475569
// ---------------------------------------------------------------------------------------------
val S5NavyBg = Color(0xFFF6F8FA)             // Clean bright workspace background
val S5NavyBgMid = Color(0xFFF2F5F8)          // Soft solid surface tone
val S5NavyDeep = Color(0xFFECEFF4)           // Calm light canvas backdrop
val S5NavyBar = Color(0xFFFFFFFF)            // Crisp solid white bars & toolbars
val S5NavySurface = Color(0xFFFFFFFF)        // Clean solid white panels & sheets
val S5NavySurfaceTop = Color(0xFFFFFFFF)     // Flat solid stop (no gradient glare)
val S5NavySurfaceBottom = Color(0xFFFFFFFF)  // Flat solid stop (no gradient glare)
val S5NavyElevated = Color(0xFFEBEEF3)       // Soft neutral fill for subtle highlights
val S5NavyRecessed = Color(0xFFE8ECF2)       // Soft solid groove for sliders & tracks
val S5NavyPressed = Color(0xFFDCE2EC)        // Subtle pressed state wash
val S5NavyDivider = Color(0xFFE2E7EF)        // Gentle hairline divider
val S5GlassBorder = Color(0xFFD5DCE6)        // Subtle neutral edge (used sparingly)
val S5GlassHighlight = Color(0x14181D27)     // Soft translucent 8% slate hairline
val S5GlassShadow = Color(0x140F172A)        // Gentle soft shadow tint

// Accent & semantic highlights (clean flat solid colors)
val S5AccentBlue = Color(0xFF2563EB)         // Primary crisp solid blue
val S5AccentBlueBright = Color(0xFF2563EB)   // Unified flat solid blue
val S5AccentBlueDeep = Color(0xFF1D4ED8)     // Pressed / deeper blue
val S5AccentBlueSurface = Color(0xFFE8F0FE)  // Soft translucent blue wash
val S5AccentBlueGlow = Color(0x222563EB)     // Very subtle blue wash

val S5SuccessGreen = Color(0xFF16A34A)       // Clean solid green
val S5SuccessGreenSurface = Color(0xFFE6F6EC)// Soft green wash
val S5DangerRed = Color(0xFFDC2626)          // Clean solid red
val S5DangerRedSurface = Color(0xFFFDEAEA)   // Soft red wash

// Typography & icon inks (crisp dark ink on bright white surfaces)
val S5SoftWhite = Color(0xFF181D27)          // Primary Ink (high contrast on white)
val S5TextSecondary = Color(0xFF475569)      // Secondary Ink
val S5TextMuted = Color(0xFF64748B)          // Inactive / metadata ink
val S5OnAccentBlue = Color(0xFFFFFFFF)       // Crisp white ink on solid blue accent
val S5OnLightControl = Color(0xFF181D27)     // Crisp dark ink on light controls

// Backward-compatible semantic aliases routed through the bright clean palette
val S5DeepBlueBlack = S5NavyBg
val S5CanvasBackdrop = S5NavyDeep
val S5CharcoalBar = S5NavyBar
val S5RowSurface = S5NavyRecessed
val S5CardSurface = S5NavySurface
val S5CardElevated = S5NavyElevated
val S5CardPressed = S5NavyPressed
val S5Divider = S5NavyDivider
val S5BorderSubtle = S5GlassBorder

// Harmonized clip & semantic accents
val S5AudioClipBlue = Color(0xFF3B82F6)      // Clean solid audio clip blue
val S5AudioWaveBlue = Color(0xFF1E40AF)      // Crisp audio waveform strokes
val S5TextClipViolet = Color(0xFF6366F1)     // Clean indigo text clip
val S5EffectClipAmber = Color(0xFFD97706)    // Warm amber secondary highlight
val S5SelectionWhite = Color(0xFF181D27)     // High-contrast selection stroke fallback
val S5ScrimOverlay = Color(0x660F172A)       // Soft translucent scrim
val S5KeyframeRed = Color(0xFFDC2626)        // Vivid red for active keyframe markers

// Timeline surface tokens harmonized into the bright clean open UI
val S5TimelineBg = Color(0xFFF3F5F8)          // Bright calm timeline background
val S5TimelineSlot = Color(0xFFE6EBF1)        // Soft solid track lane groove
val S5TimelineSlotBorder = Color(0x00000000)  // No noisy slot borders
val S5TimelineRulerText = Color(0xFF475569)   // Sharp readable ruler timestamps
val S5TimelineRulerDot = Color(0xFF94A3B8)    // Clean subtle midpoint dot
val S5TimelineTimerCurrent = Color(0xFF181D27)// Crisp primary playhead time
val S5TimelineTimerTotal = Color(0xFF64748B)  // Clean muted total duration
val S5TimelinePlayhead = Color(0xFF181D27)    // Sharp vertical playhead needle
val S5TimelineSelection = Color(0xFF2563EB)   // Clean solid blue selection frame
val S5TimelineHandleNotch = Color(0xFFFFFFFF) // Crisp white grip notch inside blue trim handle
val S5TimelineReorderGold = Color(0xFFD97706) // Clear amber horizontal reorder guide
val S5TimelineBadgeBg = Color(0xE0FFFFFF)     // Soft translucent white duration badge
val S5TimelineClipBorder = Color(0x1F181D27)  // Very gentle hairline on unselected clips

// Semantic compatibility aliases
val S5Red = S5AccentBlue
val S5RedBright = S5AccentBlueBright
val S5RedDeep = S5AccentBlueDeep
val S5Green = S5SuccessGreen
val S5Teal = S5AccentBlue
val S5Purple = S5TextClipViolet
val S5TextYellowTop = S5TextClipViolet
val S5TextYellowMid = S5TextClipViolet
val S5TextYellowBottom = S5TextClipViolet
val S5AudioGreenTop = S5AudioClipBlue
val S5AudioGreenMid = S5AudioClipBlue
val S5AudioGreenBottom = S5AudioClipBlue
val S5AudioWaveGreen = S5AudioWaveBlue
val S5SelectionYellow = S5AccentBlue

data class S5Palette(
    val isDark: Boolean,
    val bgTop: Color,
    val bgBottom: Color,
    val barSurface: Color,
    val rowSurface: Color,
    val cardSurface: Color,
    val cardElevated: Color,
    val cardPressed: Color,
    val cardRecessed: Color,
    val divider: Color,
    val borderSubtle: Color,
    val glassHighlight: Color,
    val canvasBackdrop: Color,
    val canvasCheckerDark: Color,
    val canvasCheckerLight: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textMuted: Color,
    val onPrimaryAction: Color,
    val accentBlue: Color,
    val accentBlueBright: Color,
    val accentBlueDeep: Color,
    val accentBlueSurface: Color,
    val accentBlueGlow: Color,
    val successGreen: Color,
    val successGreenSurface: Color,
    val dangerRed: Color,
    val dangerRedSurface: Color,
    val clipBlockTop: Color,
    val clipBlockBottom: Color,
    val audioClip: Color,
    val audioWave: Color,
    val textClip: Color,
    val effectAccent: Color,
    val selectionBorder: Color,
    val playhead: Color,
    val scrim: Color,
    val toolbarSurface: Color,
    val redPrimary: Color = S5AccentBlue,
    val redHighlight: Color = S5AccentBlueBright,
    val redShadow: Color = S5AccentBlueDeep,
    val greenAccent: Color = S5SuccessGreen
) {
    /** Flat solid bright workspace background (zero dark gradients). */
    val backgroundBrush: Brush
        get() = Brush.verticalGradient(colors = listOf(bgTop, bgTop))

    /** Flat solid surface fill. */
    val cardGlassBrush: Brush
        get() = Brush.verticalGradient(colors = listOf(cardSurface, cardSurface))

    /** Flat soft neutral recessed fill. */
    val recessedBrush: Brush
        get() = Brush.verticalGradient(colors = listOf(cardRecessed, cardRecessed))

    /** Clean flat solid accent fill. */
    val accentBrush: Brush
        get() = Brush.verticalGradient(colors = listOf(accentBlue, accentBlue))

    /** Ultra-subtle transparent hairline stroke so UI stays open and box-free. */
    val glassBorderBrush: Brush
        get() = Brush.verticalGradient(
            colors = listOf(
                borderSubtle.copy(alpha = 0.0f),
                borderSubtle.copy(alpha = 0.0f)
            )
        )

    /** Subtle flat active border stroke. */
    val activeBorderBrush: Brush
        get() = Brush.verticalGradient(
            colors = listOf(accentBlue.copy(alpha = 0.70f), accentBlue.copy(alpha = 0.70f))
        )

    val redGlossyBrush: Brush
        get() = accentBrush

    val clipBlockBrush: Brush
        get() = cardGlassBrush
}

val LightS5Palette = S5Palette(
    isDark = false,
    bgTop = S5NavyBg,
    bgBottom = S5NavyBg,
    barSurface = S5NavyBar,
    rowSurface = S5NavyRecessed,
    cardSurface = S5NavySurface,
    cardElevated = S5NavyElevated,
    cardPressed = S5NavyPressed,
    cardRecessed = S5NavyRecessed,
    divider = S5NavyDivider,
    borderSubtle = S5GlassBorder,
    glassHighlight = S5GlassHighlight,
    canvasBackdrop = S5NavyDeep,
    canvasCheckerDark = Color(0xFFE2E7EE),
    canvasCheckerLight = Color(0xFFF8FAFC),
    textPrimary = S5SoftWhite,
    textSecondary = S5TextSecondary,
    textMuted = S5TextMuted,
    onPrimaryAction = S5OnAccentBlue,
    accentBlue = S5AccentBlue,
    accentBlueBright = S5AccentBlueBright,
    accentBlueDeep = S5AccentBlueDeep,
    accentBlueSurface = S5AccentBlueSurface,
    accentBlueGlow = S5AccentBlueGlow,
    successGreen = S5SuccessGreen,
    successGreenSurface = S5SuccessGreenSurface,
    dangerRed = S5DangerRed,
    dangerRedSurface = S5DangerRedSurface,
    clipBlockTop = S5NavyElevated,
    clipBlockBottom = S5NavyElevated,
    audioClip = S5AudioClipBlue,
    audioWave = S5AudioWaveBlue,
    textClip = S5TextClipViolet,
    effectAccent = S5AccentBlue,
    selectionBorder = S5AccentBlue,
    playhead = S5SoftWhite,
    scrim = S5ScrimOverlay,
    toolbarSurface = Color(0xF5FFFFFF) // Clean solid white with soft translucency
)

// Keep unified bright clean daylight identity across the whole app
val DarkS5Palette = LightS5Palette

val LocalS5Palette = staticCompositionLocalOf { LightS5Palette }

private val LightColorScheme = lightColorScheme(
    primary = S5AccentBlue,
    onPrimary = S5OnAccentBlue,
    primaryContainer = S5AccentBlueSurface,
    onPrimaryContainer = S5SoftWhite,
    secondary = S5AccentBlue,
    onSecondary = S5OnAccentBlue,
    secondaryContainer = S5NavyElevated,
    onSecondaryContainer = S5SoftWhite,
    tertiary = S5SuccessGreen,
    onTertiary = S5OnAccentBlue,
    error = S5DangerRed,
    onError = S5OnAccentBlue,
    errorContainer = S5DangerRedSurface,
    onErrorContainer = S5SoftWhite,
    background = S5NavyBg,
    onBackground = S5SoftWhite,
    surface = S5NavyBar,
    onSurface = S5SoftWhite,
    surfaceVariant = S5NavyElevated,
    onSurfaceVariant = S5TextSecondary,
    surfaceContainerLowest = S5NavyBar,
    surfaceContainerLow = S5NavyBg,
    surfaceContainer = S5NavyBgMid,
    surfaceContainerHigh = S5NavyElevated,
    surfaceContainerHighest = S5NavyPressed,
    outline = S5GlassBorder,
    outlineVariant = S5NavyDivider
)

val S5Shapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

val S5Typography = Typography(
    headlineMedium = TextStyle(
        fontFamily = InterFont,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 30.sp,
        letterSpacing = (-0.3).sp,
        color = S5SoftWhite
    ),
    titleLarge = TextStyle(
        fontFamily = InterFont,
        fontWeight = FontWeight.Bold,
        fontSize = 19.sp,
        lineHeight = 25.sp,
        letterSpacing = (-0.2).sp,
        color = S5SoftWhite
    ),
    titleMedium = TextStyle(
        fontFamily = InterFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = S5SoftWhite
    ),
    bodyMedium = TextStyle(
        fontFamily = InterFont,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        color = S5SoftWhite
    ),
    labelMedium = TextStyle(
        fontFamily = InterFont,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        color = S5TextSecondary
    ),
    labelSmall = TextStyle(
        fontFamily = JetBrainsMonoFont,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 14.sp,
        color = S5TextMuted
    )
)

@Composable
fun S5EditorTheme(
    @Suppress("UNUSED_PARAMETER") themeMode: ThemeMode = ThemeMode.LIGHT,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(LocalS5Palette provides LightS5Palette) {
        MaterialTheme(
            colorScheme = LightColorScheme,
            typography = S5Typography,
            shapes = S5Shapes,
            content = content
        )
    }
}
