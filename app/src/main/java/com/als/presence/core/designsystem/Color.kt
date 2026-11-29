package com.als.presence.core.designsystem

import androidx.compose.ui.graphics.Color

/**
 * Presence App Color Token Architecture.
 * Premium Fintech & Workforce Productivity Palette with Light and Dark mode specifications.
 */

// ---------------------------------------------------------------- LIGHT PALETTE
val LightBackground = Color(0xFFF4F6FB)        // Soft ultra-clean neutral canvas
val LightSurface = Color(0xFFFFFFFF)           // Primary white surface
val LightElevatedSurface = Color(0xFFEDF1F7)   // Secondary elevated surface
val LightPrimaryText = Color(0xFF0F172A)       // Deep slate heading & primary text
val LightSecondaryText = Color(0xFF475569)     // Muted slate body text
val LightMutedText = Color(0xFF94A3B8)         // Micro label text
val LightPrimary = Color(0xFF2563EB)           // Sapphire Indigo Accent
val LightBorder = Color(0xFFE2E8F0)            // Hairline slate border
val LightSuccess = Color(0xFF10B981)           // Vibrant Emerald Teal
val LightWarning = Color(0xFFF59E0B)           // Amber Warm Gold
val LightError = Color(0xFFEF4444)             // Bright Crimson Rose

val LightPrimaryContainer = Color(0xFFEFF6FF)
val LightOnPrimaryContainer = Color(0xFF1D4ED8)
val LightSuccessContainer = Color(0xFFECFDF5)
val LightOnSuccessContainer = Color(0xFF047857)
val LightWarningContainer = Color(0xFFFFFBEB)
val LightOnWarningContainer = Color(0xFFB45309)
val LightErrorContainer = Color(0xFFFEF2F2)
val LightOnErrorContainer = Color(0xFFB91C1C)

// Light Mode Glassmorphism Tokens
val GlassLightBg = Color(0xD9FFFFFF)            // 85% opacity frosted surface
val GlassLightBorder = Color(0x66FFFFFF)        // Specular top highlight
val GlassLightSubtleBorder = Color(0x1F000000)  // Hairline outline

// Light Mode Gradients
val LightBlueGradientStart = Color(0xFFDBEAFE)
val LightBlueGradientEnd = Color(0xFFE0E7FF)
val LightGreenGradientStart = Color(0xFFD1FAE5)
val LightGreenGradientEnd = Color(0xFFCCFBF1)
val LightAmberGradientStart = Color(0xFFFEF3C7)
val LightAmberGradientEnd = Color(0xFFFDE68A)
val LightLavenderGradientStart = Color(0xFFEDE9FE)
val LightLavenderGradientEnd = Color(0xFFE0E7FF)
val LightTealGradientStart = Color(0xFFCCFBF1)
val LightTealGradientEnd = Color(0xFFE0F2FE)

// ---------------------------------------------------------------- DARK PALETTE
val DarkBackground = Color(0xFF0B0F17)         // Deep dark slate/navy canvas
val DarkSurface = Color(0xFF141C2B)            // Rich dark surface
val DarkElevatedSurface = Color(0xFF1E293B)    // Secondary dark surface
val DarkPrimaryText = Color(0xFFF8FAFC)        // Crisp white heading & text
val DarkSecondaryText = Color(0xFF94A3B8)      // Muted text
val DarkMutedText = Color(0xFF64748B)          // Subdued labels
val DarkPrimary = Color(0xFF60A5FA)            // Radiant Sapphire Accent
val DarkBorder = Color(0xFF1E293B)             // Dark hairline border
val DarkSuccess = Color(0xFF34D399)            // Electric Emerald
val DarkWarning = Color(0xFFFBBF24)            // Radiant Amber
val DarkError = Color(0xFFF87171)              // Bright Coral

val DarkPrimaryContainer = Color(0xFF172554)
val DarkOnPrimaryContainer = Color(0xFFBFDBFE)
val DarkSuccessContainer = Color(0xFF064E3B)
val DarkOnSuccessContainer = Color(0xFFA7F3D0)
val DarkWarningContainer = Color(0xFF451A03)
val DarkOnWarningContainer = Color(0xFFFDE68A)
val DarkErrorContainer = Color(0xFF4C0519)
val DarkOnErrorContainer = Color(0xFFFECDD3)

// Dark Mode Glassmorphism Tokens
val GlassDarkBg = Color(0xCC141C2B)             // 80% opacity dark frosted surface
val GlassDarkBorder = Color(0x3360A5FA)         // Subtle glowing blue outline
val GlassDarkSubtleBorder = Color(0x1FFFFFFF)   // Top edge hairline

// Dark Mode Gradients
val DarkBlueGradientStart = Color(0xFF1E293B)
val DarkBlueGradientEnd = Color(0xFF0F172A)
val DarkGreenGradientStart = Color(0xFF064E3B)
val DarkGreenGradientEnd = Color(0xFF022C22)
val DarkAmberGradientStart = Color(0xFF78350F)
val DarkAmberGradientEnd = Color(0xFF451A03)
val DarkLavenderGradientStart = Color(0xFF4C1D95)
val DarkLavenderGradientEnd = Color(0xFF1E1B4B)
val DarkTealGradientStart = Color(0xFF134E4A)
val DarkTealGradientEnd = Color(0xFF0F172A)

// ---------------------------------------------------------------- LEGACY COMPATIBILITY MAPPINGS
val PrimaryIndigo = LightPrimary
val PrimaryIndigoDark = LightPrimary
val PrimaryIndigoLight = DarkPrimary
val PrimaryContainerIndigo = LightPrimaryContainer
val OnPrimaryContainerIndigo = LightOnPrimaryContainer

val SecondaryEmerald = LightSuccess
val SecondaryEmeraldDark = LightSuccess
val SecondaryContainerEmerald = LightSuccessContainer
val OnSecondaryContainerEmerald = LightOnSuccessContainer

val TertiaryAmber = LightWarning
val TertiaryContainerAmber = LightWarningContainer
val OnTertiaryContainerAmber = LightOnWarningContainer

val DangerRose = LightError
val DangerContainerRose = LightErrorContainer
val OnDangerContainerRose = LightOnErrorContainer

val SurfaceLight = LightSurface
val SurfaceVariantLight = LightElevatedSurface
val SurfaceContainerLowLight = LightBackground
val SurfaceContainerLight = LightElevatedSurface
val SurfaceContainerHighLight = LightBorder
val BackgroundLight = LightBackground
val OnSurfaceDark = LightPrimaryText
val OnSurfaceVariantSlate = LightSecondaryText
val OutlineSlate = LightBorder
val OutlineVariantSlate = LightBorder

val BackgroundDarkVal = DarkBackground
val SurfaceDarkVal = DarkSurface
val SurfaceVariantDarkVal = DarkElevatedSurface
val SurfaceContainerLowDarkVal = DarkBackground
val SurfaceContainerDarkVal = DarkSurface
val SurfaceContainerHighDarkVal = DarkElevatedSurface
val OnSurfaceLightVal = DarkPrimaryText
val OnSurfaceVariantLightSlateVal = DarkSecondaryText
val OutlineDarkSlateVal = DarkBorder
val OutlineVariantDarkSlateVal = DarkBorder

val RoleOwnerPrimary = LightPrimary
val RoleOwnerContainer = LightPrimaryContainer
val RoleManagerPrimary = LightSuccess
val RoleManagerContainer = LightSuccessContainer
val RoleStaffPrimary = LightWarning
val RoleStaffContainer = LightWarningContainer

// ---------------------------------------------------------------- AUTH REDESIGN 2026 SPECIFICATION TOKENS
val AuthLightBackground = Color(0xFFF4F6FB)
val AuthLightSurface = Color(0xFFFFFFFF)
val AuthLightPrimaryText = Color(0xFF0F172A)
val AuthLightSecondaryText = Color(0xFF475569)
val AuthLightAccent = Color(0xFF2563EB)
val AuthLightHeroStart = Color(0xFFDBEAFE)
val AuthLightHeroEnd = Color(0xFFE0E7FF)

val AuthDarkBackground = Color(0xFF0B0F17)
val AuthDarkSurface = Color(0xFF141C2B)
val AuthDarkPrimaryText = Color(0xFFF8FAFC)
val AuthDarkSecondaryText = Color(0xFF94A3B8)
val AuthDarkAccent = Color(0xFF60A5FA)
val AuthDarkHeroStart = Color(0xFF1E293B)
val AuthDarkHeroEnd = Color(0xFF0F172A)


