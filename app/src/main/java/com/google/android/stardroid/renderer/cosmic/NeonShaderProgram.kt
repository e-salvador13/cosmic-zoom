// Cosmic Zoom - Neon Shader Program Manager

package com.google.android.stardroid.renderer.cosmic

import android.content.Context
import android.opengl.GLES20
import android.util.Log
import com.google.android.stardroid.R
import java.io.BufferedReader
import java.io.InputStreamReader

/**
 * Manages the neon glow shader program for Cosmic Zoom.
 * Handles shader compilation, linking, and uniform management.
 */
class NeonShaderProgram(private val context: Context) {
    
    private var programId: Int = 0
    private var isInitialized: Boolean = false
    
    // Uniform locations
    private var mvpMatrixHandle: Int = -1
    private var pointSizeHandle: Int = -1
    private var glowIntensityHandle: Int = -1
    private var glowRadiusHandle: Int = -1
    private var textureHandle: Int = -1
    private var useTextureHandle: Int = -1
    
    // Attribute locations
    private var positionHandle: Int = -1
    private var colorHandle: Int = -1
    private var texCoordHandle: Int = -1
    
    // Default values
    var glowIntensity: Float = CosmicColors.GLOW_STANDARD
    var glowRadius: Float = 0.5f
    var pointSize: Float = 10f
    
    companion object {
        private const val TAG = "NeonShaderProgram"
    }
    
    /**
     * Initialize the shader program. Call from GL thread.
     */
    fun initialize(): Boolean {
        if (isInitialized) return true
        
        try {
            val vertexShader = loadShader(GLES20.GL_VERTEX_SHADER, R.raw.neon_vertex_shader)
            val fragmentShader = loadShader(GLES20.GL_FRAGMENT_SHADER, R.raw.neon_fragment_shader)
            
            if (vertexShader == 0 || fragmentShader == 0) {
                Log.e(TAG, "Failed to load shaders")
                return false
            }
            
            programId = GLES20.glCreateProgram()
            GLES20.glAttachShader(programId, vertexShader)
            GLES20.glAttachShader(programId, fragmentShader)
            GLES20.glLinkProgram(programId)
            
            // Check link status
            val linkStatus = IntArray(1)
            GLES20.glGetProgramiv(programId, GLES20.GL_LINK_STATUS, linkStatus, 0)
            if (linkStatus[0] != GLES20.GL_TRUE) {
                Log.e(TAG, "Program link failed: ${GLES20.glGetProgramInfoLog(programId)}")
                GLES20.glDeleteProgram(programId)
                return false
            }
            
            // Get handles
            mvpMatrixHandle = GLES20.glGetUniformLocation(programId, "u_MVPMatrix")
            pointSizeHandle = GLES20.glGetUniformLocation(programId, "u_PointSize")
            glowIntensityHandle = GLES20.glGetUniformLocation(programId, "u_GlowIntensity")
            glowRadiusHandle = GLES20.glGetUniformLocation(programId, "u_GlowRadius")
            textureHandle = GLES20.glGetUniformLocation(programId, "u_Texture")
            useTextureHandle = GLES20.glGetUniformLocation(programId, "u_UseTexture")
            
            positionHandle = GLES20.glGetAttribLocation(programId, "a_Position")
            colorHandle = GLES20.glGetAttribLocation(programId, "a_Color")
            texCoordHandle = GLES20.glGetAttribLocation(programId, "a_TexCoord")
            
            isInitialized = true
            Log.i(TAG, "Neon shader program initialized successfully")
            return true
            
        } catch (e: Exception) {
            Log.e(TAG, "Failed to initialize shader program", e)
            return false
        }
    }
    
    /**
     * Use this shader program for rendering.
     */
    fun use() {
        if (!isInitialized) return
        GLES20.glUseProgram(programId)
        
        // Set default uniforms
        GLES20.glUniform1f(glowIntensityHandle, glowIntensity)
        GLES20.glUniform1f(glowRadiusHandle, glowRadius)
        GLES20.glUniform1f(pointSizeHandle, pointSize)
    }
    
    /**
     * Set the MVP matrix.
     */
    fun setMVPMatrix(matrix: FloatArray) {
        GLES20.glUniformMatrix4fv(mvpMatrixHandle, 1, false, matrix, 0)
    }
    
    /**
     * Enable or disable texture sampling.
     */
    fun setUseTexture(useTexture: Boolean) {
        GLES20.glUniform1i(useTextureHandle, if (useTexture) 1 else 0)
    }
    
    /**
     * Get attribute handles for vertex buffers.
     */
    fun getPositionHandle(): Int = positionHandle
    fun getColorHandle(): Int = colorHandle
    fun getTexCoordHandle(): Int = texCoordHandle
    
    /**
     * Clean up resources.
     */
    fun release() {
        if (programId != 0) {
            GLES20.glDeleteProgram(programId)
            programId = 0
        }
        isInitialized = false
    }
    
    /**
     * Load and compile a shader from resources.
     */
    private fun loadShader(type: Int, resourceId: Int): Int {
        val shaderCode = loadRawResource(resourceId)
        if (shaderCode.isEmpty()) return 0
        
        val shader = GLES20.glCreateShader(type)
        GLES20.glShaderSource(shader, shaderCode)
        GLES20.glCompileShader(shader)
        
        // Check compile status
        val compileStatus = IntArray(1)
        GLES20.glGetShaderiv(shader, GLES20.GL_COMPILE_STATUS, compileStatus, 0)
        if (compileStatus[0] != GLES20.GL_TRUE) {
            Log.e(TAG, "Shader compile failed: ${GLES20.glGetShaderInfoLog(shader)}")
            GLES20.glDeleteShader(shader)
            return 0
        }
        
        return shader
    }
    
    /**
     * Load a raw resource file as string.
     */
    private fun loadRawResource(resourceId: Int): String {
        return try {
            val inputStream = context.resources.openRawResource(resourceId)
            val reader = BufferedReader(InputStreamReader(inputStream))
            val sb = StringBuilder()
            var line: String?
            while (reader.readLine().also { line = it } != null) {
                sb.append(line).append("\n")
            }
            reader.close()
            sb.toString()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to load resource $resourceId", e)
            ""
        }
    }
}
