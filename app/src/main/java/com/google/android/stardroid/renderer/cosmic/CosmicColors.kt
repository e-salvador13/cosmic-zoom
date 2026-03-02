// Cosmic Zoom - Neon Wireframe Color Palette
// Inspired by KSC exhibit aesthetic

package com.google.android.stardroid.renderer.cosmic

import android.graphics.Color

/**
 * Neon wireframe color palette for Cosmic Zoom.
 * All colors designed to pop on deep space background with glow effects.
 */
object CosmicColors {
    
    // === Primary Neon Colors (from KSC exhibit) ===
    
    /** Electric purple - primary accent */
    const val NEON_PURPLE = 0xFF8B5CF6.toInt()  // #8B5CF6
    
    /** Bright cyan - stars and highlights */
    const val NEON_CYAN = 0xFF06B6D4.toInt()    // #06B6D4
    
    /** Electric blue - UI elements */
    const val NEON_BLUE = 0xFF3B82F6.toInt()    // #3B82F6
    
    /** Hot pink - accents and alerts */
    const val NEON_PINK = 0xFFEC4899.toInt()    // #EC4899
    
    /** Lime green - success states */
    const val NEON_GREEN = 0xFF22C55E.toInt()   // #22C55E
    
    // === Background Colors ===
    
    /** Deep space background */
    const val DEEP_SPACE = 0xFF0F0F1A.toInt()   // #0F0F1A
    
    /** Slightly lighter space for contrast */
    const val SPACE_DARK = 0xFF1A1A2E.toInt()   // #1A1A2E
    
    /** Grid line color */
    const val GRID_COLOR = 0x40FFFFFF.toInt()   // White @ 25% alpha
    
    // === Star Colors by Spectral Type ===
    
    /** O-type stars - blue-violet, hottest */
    const val STAR_O = 0xFF9BB0FF.toInt()
    
    /** B-type stars - blue-white */
    const val STAR_B = 0xFFAABFFF.toInt()
    
    /** A-type stars - white */
    const val STAR_A = 0xFFCAD7FF.toInt()
    
    /** F-type stars - yellow-white */
    const val STAR_F = 0xFFF8F7FF.toInt()
    
    /** G-type stars - yellow (like our Sun) */
    const val STAR_G = 0xFFFFF4EA.toInt()
    
    /** K-type stars - orange */
    const val STAR_K = 0xFFFFD2A1.toInt()
    
    /** M-type stars - red, coolest */
    const val STAR_M = 0xFFFFCC6F.toInt()
    
    // === Constellation Line Colors ===
    
    /** Primary constellation lines */
    const val CONSTELLATION_PRIMARY = NEON_CYAN
    
    /** Secondary/dimmer constellation lines */
    const val CONSTELLATION_SECONDARY = 0x80_06B6D4.toInt()  // Cyan @ 50% alpha
    
    // === UI Colors ===
    
    /** Selected/active state */
    const val UI_SELECTED = NEON_PURPLE
    
    /** Hover/focus state */
    const val UI_HOVER = NEON_CYAN
    
    /** Text on dark background */
    const val UI_TEXT = 0xFFE2E8F0.toInt()
    
    /** Dimmed text */
    const val UI_TEXT_DIM = 0xFF94A3B8.toInt()
    
    // === Glow Intensities ===
    
    /** Standard glow multiplier */
    const val GLOW_STANDARD = 1.5f
    
    /** Bright glow for highlights */
    const val GLOW_BRIGHT = 2.0f
    
    /** Subtle glow for backgrounds */
    const val GLOW_SUBTLE = 1.2f
    
    // === Helper Functions ===
    
    /**
     * Add alpha to a color.
     * @param color Base color (0xFFRRGGBB)
     * @param alpha Alpha value 0-255
     */
    fun withAlpha(color: Int, alpha: Int): Int {
        return (color and 0x00FFFFFF) or (alpha shl 24)
    }
    
    /**
     * Convert color to ABGR format (for OpenGL).
     * Android uses ARGB, OpenGL uses ABGR.
     */
    fun toABGR(argb: Int): Int {
        val a = (argb shr 24) and 0xFF
        val r = (argb shr 16) and 0xFF
        val g = (argb shr 8) and 0xFF
        val b = argb and 0xFF
        return (a shl 24) or (b shl 16) or (g shl 8) or r
    }
    
    /**
     * Get glow color (brighter version for outer glow).
     * @param baseColor The base color
     * @param intensity Glow intensity multiplier (1.0 = same, 2.0 = double brightness)
     */
    fun glowColor(baseColor: Int, intensity: Float = GLOW_STANDARD): Int {
        val a = (baseColor shr 24) and 0xFF
        var r = ((baseColor shr 16) and 0xFF) * intensity
        var g = ((baseColor shr 8) and 0xFF) * intensity
        var b = (baseColor and 0xFF) * intensity
        
        // Clamp to 255
        r = r.coerceAtMost(255f)
        g = g.coerceAtMost(255f)
        b = b.coerceAtMost(255f)
        
        return (a shl 24) or (r.toInt() shl 16) or (g.toInt() shl 8) or b.toInt()
    }
    
    /**
     * Map star magnitude to neon color.
     * Brighter stars get more saturated colors.
     * @param magnitude Apparent magnitude (lower = brighter)
     */
    fun starColorByMagnitude(magnitude: Float): Int {
        return when {
            magnitude < 0f -> NEON_CYAN        // Brightest (Sirius, etc.)
            magnitude < 1f -> STAR_A           // Very bright
            magnitude < 2f -> STAR_F           // Bright
            magnitude < 3f -> STAR_G           // Medium
            magnitude < 4f -> STAR_K           // Dim
            else -> withAlpha(STAR_M, 180)     // Faint
        }
    }
    
    /**
     * Get constellation color based on its prominence.
     * @param isZodiac Whether this is a zodiac constellation
     */
    fun constellationColor(isZodiac: Boolean): Int {
        return if (isZodiac) NEON_PURPLE else CONSTELLATION_PRIMARY
    }
}
