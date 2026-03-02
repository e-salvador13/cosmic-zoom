// Cosmic Zoom - Theme Configuration

package com.google.android.stardroid.renderer.cosmic

import android.content.Context
import android.content.SharedPreferences

/**
 * Theme configuration for Cosmic Zoom.
 * Controls the visual style of the star map.
 */
class CosmicTheme(private val context: Context) {
    
    private val prefs: SharedPreferences = 
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    
    companion object {
        private const val PREFS_NAME = "cosmic_theme"
        private const val KEY_GLOW_ENABLED = "glow_enabled"
        private const val KEY_GLOW_INTENSITY = "glow_intensity"
        private const val KEY_STAR_STYLE = "star_style"
        private const val KEY_LINE_STYLE = "line_style"
        private const val KEY_GRID_VISIBLE = "grid_visible"
        private const val KEY_COLOR_SCHEME = "color_scheme"
    }
    
    // === Star Styles ===
    enum class StarStyle {
        NEON_GLOW,      // Neon glow effect (default)
        WIREFRAME,      // Wireframe nodes
        CLASSIC,        // Original Sky Map style
        MINIMAL         // Dots only
    }
    
    // === Line Styles ===
    enum class LineStyle {
        NEON_GLOW,      // Glowing neon lines (default)
        DOTTED,         // Dotted lines
        SOLID,          // Solid lines
        NONE            // No constellation lines
    }
    
    // === Color Schemes ===
    enum class ColorScheme {
        COSMIC,         // Purple/cyan/blue (default)
        SYNTHWAVE,      // Pink/purple/cyan
        MONOCHROME,     // Single color (cyan)
        SPECTRAL,       // Realistic star colors
        NIGHT_VISION    // Red only
    }
    
    // === Properties ===
    
    var glowEnabled: Boolean
        get() = prefs.getBoolean(KEY_GLOW_ENABLED, true)
        set(value) = prefs.edit().putBoolean(KEY_GLOW_ENABLED, value).apply()
    
    var glowIntensity: Float
        get() = prefs.getFloat(KEY_GLOW_INTENSITY, CosmicColors.GLOW_STANDARD)
        set(value) = prefs.edit().putFloat(KEY_GLOW_INTENSITY, value.coerceIn(1f, 3f)).apply()
    
    var starStyle: StarStyle
        get() = StarStyle.valueOf(prefs.getString(KEY_STAR_STYLE, StarStyle.NEON_GLOW.name)!!)
        set(value) = prefs.edit().putString(KEY_STAR_STYLE, value.name).apply()
    
    var lineStyle: LineStyle
        get() = LineStyle.valueOf(prefs.getString(KEY_LINE_STYLE, LineStyle.NEON_GLOW.name)!!)
        set(value) = prefs.edit().putString(KEY_LINE_STYLE, value.name).apply()
    
    var gridVisible: Boolean
        get() = prefs.getBoolean(KEY_GRID_VISIBLE, true)
        set(value) = prefs.edit().putBoolean(KEY_GRID_VISIBLE, value).apply()
    
    var colorScheme: ColorScheme
        get() = ColorScheme.valueOf(prefs.getString(KEY_COLOR_SCHEME, ColorScheme.COSMIC.name)!!)
        set(value) = prefs.edit().putString(KEY_COLOR_SCHEME, value.name).apply()
    
    // === Color Getters Based on Scheme ===
    
    val primaryColor: Int
        get() = when (colorScheme) {
            ColorScheme.COSMIC -> CosmicColors.NEON_PURPLE
            ColorScheme.SYNTHWAVE -> CosmicColors.NEON_PINK
            ColorScheme.MONOCHROME -> CosmicColors.NEON_CYAN
            ColorScheme.SPECTRAL -> CosmicColors.STAR_G
            ColorScheme.NIGHT_VISION -> 0xFFFF0000.toInt()
        }
    
    val secondaryColor: Int
        get() = when (colorScheme) {
            ColorScheme.COSMIC -> CosmicColors.NEON_CYAN
            ColorScheme.SYNTHWAVE -> CosmicColors.NEON_PURPLE
            ColorScheme.MONOCHROME -> CosmicColors.withAlpha(CosmicColors.NEON_CYAN, 180)
            ColorScheme.SPECTRAL -> CosmicColors.STAR_B
            ColorScheme.NIGHT_VISION -> 0xFFAA0000.toInt()
        }
    
    val constellationColor: Int
        get() = when (colorScheme) {
            ColorScheme.COSMIC -> CosmicColors.CONSTELLATION_PRIMARY
            ColorScheme.SYNTHWAVE -> CosmicColors.NEON_PINK
            ColorScheme.MONOCHROME -> CosmicColors.withAlpha(CosmicColors.NEON_CYAN, 150)
            ColorScheme.SPECTRAL -> 0xFF6699FF.toInt()
            ColorScheme.NIGHT_VISION -> 0xFFCC0000.toInt()
        }
    
    val backgroundColor: Int
        get() = when (colorScheme) {
            ColorScheme.NIGHT_VISION -> 0xFF000000.toInt()
            else -> CosmicColors.DEEP_SPACE
        }
    
    // === Reset to Defaults ===
    
    fun resetToDefaults() {
        prefs.edit().clear().apply()
    }
    
    // === Theme Presets ===
    
    fun applyPreset(preset: String) {
        when (preset) {
            "cosmic" -> {
                colorScheme = ColorScheme.COSMIC
                starStyle = StarStyle.NEON_GLOW
                lineStyle = LineStyle.NEON_GLOW
                glowEnabled = true
                glowIntensity = 1.5f
            }
            "synthwave" -> {
                colorScheme = ColorScheme.SYNTHWAVE
                starStyle = StarStyle.NEON_GLOW
                lineStyle = LineStyle.NEON_GLOW
                glowEnabled = true
                glowIntensity = 2.0f
            }
            "minimal" -> {
                colorScheme = ColorScheme.MONOCHROME
                starStyle = StarStyle.MINIMAL
                lineStyle = LineStyle.DOTTED
                glowEnabled = false
                glowIntensity = 1.0f
            }
            "realistic" -> {
                colorScheme = ColorScheme.SPECTRAL
                starStyle = StarStyle.CLASSIC
                lineStyle = LineStyle.SOLID
                glowEnabled = true
                glowIntensity = 1.2f
            }
            "night" -> {
                colorScheme = ColorScheme.NIGHT_VISION
                starStyle = StarStyle.MINIMAL
                lineStyle = LineStyle.SOLID
                glowEnabled = false
                glowIntensity = 1.0f
            }
        }
    }
}
