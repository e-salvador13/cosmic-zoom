# Cosmic Zoom — Task Breakdown

## Phase 0: Setup & Research ← CURRENT
- [x] Research open source star map apps
- [x] Compare Sky Map vs Stellarium vs KStars
- [x] Decide on Sky Map fork (Apache 2.0)
- [x] Fork/clone Sky Map repository
- [ ] Set up Android development environment
- [ ] Build and run Sky Map locally
- [ ] Document current Sky Map architecture
- [ ] Identify key files for UI/rendering

## Phase 1: Understand the Codebase
- [ ] Map out Sky Map's file structure
- [ ] Identify rendering pipeline (OpenGL calls)
- [ ] Find where star data is loaded
- [ ] Find where AR/sensor code lives
- [ ] Find where UI/theming is controlled
- [ ] Create ARCHITECTURE.md with findings

## Phase 2: Neon Wireframe Aesthetic
- [x] Create color palette constants file (CosmicColors.kt)
- [x] Create custom OpenGL shaders for glow effect (neon_vertex_shader.glsl, neon_fragment_shader.glsl)
- [x] Create shader program manager (NeonShaderProgram.kt)
- [x] Create neon color buffer (NeonColorBuffer.kt)
- [x] Create theme configuration system (CosmicTheme.kt)
- [ ] Design wireframe star/constellation style (sketch)
- [ ] Replace star point rendering with wireframe nodes
- [ ] Add grid/mesh background effect
- [ ] Replace constellation lines with neon glow lines
- [ ] Update UI chrome (buttons, menus) to match theme
- [ ] Add bloom/glow post-processing effect
- [ ] Test on multiple devices for performance

## Phase 3: Enhanced Star Info
- [ ] Research NASA/ESA image APIs
- [ ] Get NASA API key
- [ ] Design star info card UI (neon style)
- [ ] Implement tap-to-select star
- [ ] Fetch star data (distance, type, size)
- [ ] Fetch star/nebula images from NASA
- [ ] Display info card with image
- [ ] Add "zoom to" animation placeholder

## Phase 4: Deep Zoom Feature
- [ ] Research 3D space visualization approaches
- [ ] Design zoom levels (Sky → Solar System → Star → Planet)
- [ ] Create 3D solar system view
- [ ] Add smooth zoom transition animation
- [ ] Integrate planet textures/data
- [ ] Add "you are here" scale indicator
- [ ] Implement pinch-to-zoom controls
- [ ] Add back/breadcrumb navigation

## Phase 5: Photo Capture & Share
- [ ] Implement screenshot capture of AR view
- [ ] Add capture button to UI
- [ ] Overlay constellation names on capture
- [ ] Add timestamp/location watermark (optional)
- [ ] Implement share intent (Android)
- [ ] Save to gallery option
- [ ] Add filters/enhancement options (stretch goal)

## Phase 6: Polish & Launch
- [ ] App icon design (neon style)
- [ ] Splash screen
- [ ] Onboarding/tutorial screens
- [ ] Settings screen (theme options, units)
- [ ] Performance optimization
- [ ] Battery usage optimization
- [ ] Accessibility review
- [ ] Play Store listing assets
- [ ] Beta testing
- [ ] Launch to Play Store

## Phase 7: iOS Version (Future)
- [ ] Evaluate React Native vs native Swift
- [ ] Port core functionality
- [ ] Adapt UI for iOS conventions
- [ ] App Store submission

---

## Progress Log

### 2026-03-02
- Created project at ~/clawd/projects/cosmic-zoom
- Cloned Sky Map repo
- Researched open source options
- Chose Sky Map for Apache 2.0 license flexibility
- Created task breakdown

### 2026-03-02 (Evening)
- Created neon wireframe rendering system:
  - `CosmicColors.kt` — Full neon color palette (purple/cyan/blue/pink)
  - `NeonColorBuffer.kt` — Color buffer with auto glow effects
  - `NeonShaderProgram.kt` — GLES20 shader program manager
  - `CosmicTheme.kt` — Theme presets (cosmic, synthwave, minimal, realistic, night)
  - `neon_vertex_shader.glsl` — Vertex shader with glow support
  - `neon_fragment_shader.glsl` — Fragment shader with glow falloff
- Files at: `app/src/main/java/com/google/android/stardroid/renderer/cosmic/`
- Shaders at: `app/src/main/res/raw/`

### Next Steps
1. Create neon star texture (PNG with glow baked in)
2. Wire up shaders to existing PointObjectManager
3. Test rendering with a simple scene
4. Build locally (need Android Studio)
