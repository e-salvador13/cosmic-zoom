// Cosmic Zoom - Neon Glow Vertex Shader

attribute vec4 a_Position;
attribute vec4 a_Color;
attribute vec2 a_TexCoord;

uniform mat4 u_MVPMatrix;
uniform float u_PointSize;
uniform float u_GlowIntensity;

varying vec4 v_Color;
varying vec2 v_TexCoord;
varying float v_GlowIntensity;

void main() {
    // Transform position
    gl_Position = u_MVPMatrix * a_Position;
    
    // Pass through color with glow boost
    v_Color = a_Color;
    v_Color.rgb *= u_GlowIntensity;
    
    // Pass texture coordinates
    v_TexCoord = a_TexCoord;
    
    // Pass glow intensity for fragment shader
    v_GlowIntensity = u_GlowIntensity;
    
    // Point size for point sprites
    gl_PointSize = u_PointSize;
}
