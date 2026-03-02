# Sky Map Architecture

## Key Directories

```
app/src/main/java/com/google/android/stardroid/
├── renderer/           # OpenGL rendering
│   ├── SkyRenderer.java          # Main renderer
│   ├── PointObjectManager.java   # Stars (points) ← MODIFY FOR WIREFRAME
│   ├── PolyLineObjectManager.java# Constellation lines ← MODIFY FOR GLOW
│   ├── LabelObjectManager.java   # Text labels
│   ├── ImageObjectManager.java   # Images/textures
│   └── util/                     # GL utilities
│       ├── ColorBuffer.java      # Color data ← MODIFY FOR PALETTE
│       └── ...
├── renderables/        # Primitive objects
│   ├── PointPrimitive.java       # Single star
│   ├── LinePrimitive.java        # Constellation line
│   └── TextPrimitive.java        # Labels
├── layers/             # Data layers
│   ├── LayerManager.kt           # Manages all layers
│   ├── StarsLayer.kt             # Star data
│   └── ConstellationsLayer.kt    # Constellation data
├── control/            # User interaction
├── sensors/            # Device sensors (compass, gyro)
├── activities/         # UI screens
└── space/              # Astronomical calculations
```

## Rendering Pipeline

```
1. Sensors → AstronomerModel (what's visible)
2. LayerManager → loads star/constellation data
3. RenderController → coordinates rendering
4. SkyRenderer → OpenGL drawing
   └── ObjectManagers → draw specific types
       ├── PointObjectManager → stars
       ├── PolyLineObjectManager → lines
       └── LabelObjectManager → text
```

## Key Classes to Modify

### For Neon Aesthetic:
1. **PointObjectManager.java** — Change star rendering from simple points to glowing nodes
2. **PolyLineObjectManager.java** — Add glow effect to constellation lines
3. **ColorBuffer.java** — Replace color palette with neon colors
4. **SkyRenderer.java** — Add bloom post-processing

### For Tap-to-Info:
1. **SearchHelper.java** — Already handles finding objects at screen position
2. **activities/** — Add info card UI

### For Photo Capture:
1. **SkyRenderer.java** — Add screenshot capture method
2. **activities/** — Add capture button and share intent

## Color Values to Replace

Current palette (realistic):
- Stars: white/yellow
- Constellations: various
- Background: dark blue/black

New palette (neon):
```kotlin
object CosmicColors {
    val PURPLE = 0x8B5CF6
    val CYAN = 0x06B6D4
    val BLUE = 0x3B82F6
    val DEEP_SPACE = 0x0F0F1A
    val STAR_WHITE = 0xF8FAFC
    val GRID = 0x1E1E3F
}
```

## Build System
- Gradle with Kotlin DSL
- Min SDK: 21 (Android 5.0)
- Target SDK: 34

## Next Steps
1. Set up Android Studio with this project
2. Build and run on device
3. Start modifying PointObjectManager for neon stars
