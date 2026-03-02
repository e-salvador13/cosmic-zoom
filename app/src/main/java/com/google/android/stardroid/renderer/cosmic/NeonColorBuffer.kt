// Cosmic Zoom - Neon Color Buffer with Glow Support

package com.google.android.stardroid.renderer.cosmic

import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.IntBuffer
import javax.microedition.khronos.opengles.GL10
import javax.microedition.khronos.opengles.GL11
import com.google.android.stardroid.renderer.util.GLBuffer

/**
 * Color buffer optimized for neon wireframe rendering.
 * Automatically applies glow effects to colors.
 */
class NeonColorBuffer(private val useVBO: Boolean = false) {
    
    private var colorBuffer: IntBuffer? = null
    private var numVertices: Int = 0
    private val glBuffer = GLBuffer(GL11.GL_ARRAY_BUFFER)
    
    // Glow settings
    var glowEnabled: Boolean = true
    var glowIntensity: Float = CosmicColors.GLOW_STANDARD
    
    // Night mode dims everything
    var nightModeEnabled: Boolean = false
    
    fun size(): Int = numVertices
    
    fun reset(numVertices: Int) {
        this.numVertices = numVertices
        regenerateBuffer()
    }
    
    fun reload() {
        glBuffer.reload()
    }
    
    /**
     * Add a color in ARGB format.
     * Will be converted to ABGR for OpenGL and glow will be applied.
     */
    fun addColor(argb: Int) {
        var color = argb
        
        // Apply glow effect
        if (glowEnabled) {
            color = CosmicColors.glowColor(color, glowIntensity)
        }
        
        // Night mode - shift to red
        if (nightModeEnabled) {
            color = toNightVision(color)
        }
        
        // Convert to ABGR for OpenGL
        colorBuffer?.put(CosmicColors.toABGR(color))
    }
    
    /**
     * Add a color with separate RGBA components.
     */
    fun addColor(r: Int, g: Int, b: Int, a: Int = 255) {
        val argb = (a shl 24) or (r shl 16) or (g shl 8) or b
        addColor(argb)
    }
    
    /**
     * Add a neon color from the cosmic palette.
     */
    fun addNeonColor(neonColor: Int, alpha: Int = 255) {
        val withAlpha = CosmicColors.withAlpha(neonColor, alpha)
        addColor(withAlpha)
    }
    
    /**
     * Set this buffer for rendering.
     */
    fun set(gl: GL10) {
        if (numVertices == 0) return
        
        colorBuffer?.position(0)
        
        if (useVBO && GLBuffer.canUseVBO()) {
            val gl11 = gl as GL11
            glBuffer.bind(gl11, colorBuffer, 4 * (colorBuffer?.capacity() ?: 0))
            gl11.glColorPointer(4, GL10.GL_UNSIGNED_BYTE, 0, 0)
        } else {
            gl.glColorPointer(4, GL10.GL_UNSIGNED_BYTE, 0, colorBuffer)
        }
    }
    
    private fun regenerateBuffer() {
        if (numVertices == 0) return
        
        val bb = ByteBuffer.allocateDirect(4 * numVertices)
        bb.order(ByteOrder.nativeOrder())
        colorBuffer = bb.asIntBuffer().apply { position(0) }
    }
    
    /**
     * Convert color to red-tinted night vision mode.
     */
    private fun toNightVision(argb: Int): Int {
        val a = (argb shr 24) and 0xFF
        val r = (argb shr 16) and 0xFF
        val g = (argb shr 8) and 0xFF
        val b = argb and 0xFF
        
        // Convert to grayscale, then tint red
        val gray = (0.299 * r + 0.587 * g + 0.114 * b).toInt()
        return (a shl 24) or (gray shl 16) or 0x00 or 0x00
    }
    
    companion object {
        /**
         * Create a buffer with neon colors from magnitude values.
         */
        fun fromMagnitudes(magnitudes: FloatArray): NeonColorBuffer {
            val buffer = NeonColorBuffer()
            buffer.reset(magnitudes.size)
            for (mag in magnitudes) {
                buffer.addColor(CosmicColors.starColorByMagnitude(mag))
            }
            return buffer
        }
    }
}
