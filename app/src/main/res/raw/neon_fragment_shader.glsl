// Cosmic Zoom - Neon Glow Fragment Shader

precision mediump float;

uniform sampler2D u_Texture;
uniform float u_GlowRadius;
uniform float u_GlowIntensity;
uniform int u_UseTexture;

varying vec4 v_Color;
varying vec2 v_TexCoord;
varying float v_GlowIntensity;

// Neon glow function - creates soft outer glow
float glowFalloff(float dist, float radius) {
    float normalized = dist / radius;
    // Smooth exponential falloff
    return exp(-normalized * normalized * 2.0);
}

void main() {
    vec4 baseColor = v_Color;
    
    // Apply texture if enabled
    if (u_UseTexture == 1) {
        vec4 texColor = texture2D(u_Texture, v_TexCoord);
        baseColor *= texColor;
    }
    
    // For point sprites, calculate distance from center
    vec2 pointCoord = gl_PointCoord - vec2(0.5);
    float dist = length(pointCoord);
    
    // Core is solid, outer area has glow falloff
    float coreMask = smoothstep(0.5, 0.3, dist);
    float glowMask = glowFalloff(dist, u_GlowRadius);
    
    // Combine core and glow
    float alpha = max(coreMask, glowMask * 0.5);
    
    // Boost color intensity for neon effect
    vec3 neonColor = baseColor.rgb * v_GlowIntensity;
    
    // Add bloom - brighter center
    neonColor += baseColor.rgb * coreMask * 0.5;
    
    // Final color with alpha
    gl_FragColor = vec4(neonColor, baseColor.a * alpha);
    
    // Discard nearly invisible fragments
    if (gl_FragColor.a < 0.01) {
        discard;
    }
}
