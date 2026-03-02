# Cosmic Zoom 🌌

> AR astronomy app with neon wireframe aesthetic. Fork of Sky Map with deep zoom and photo capture.

## Vision
Point your phone at the sky → see stars in neon wireframe style → tap any star → zoom through space to that star system → capture and share.

## Inspiration
- KSC exhibit with purple/blue/cyan wireframe space visualization
- Existing apps (Sky View, Star Walk) lack deep zoom and modern aesthetic
- Open source Sky Map as foundation

## Design Aesthetic
```
Colors:
- Primary Purple: #8B5CF6
- Cyan Accent: #06B6D4  
- Electric Blue: #3B82F6
- Deep Space Black: #0F0F1A
- Star White: #F8FAFC

Style:
- Wireframe/mesh rendering
- Neon glow effects
- Grid overlays
- Low-poly planets
- Bloom post-processing
```

## Features (MVP)
1. **Neon AR Sky View** — Stars and constellations in wireframe style
2. **Tap to Info** — Select any star, see details + NASA imagery
3. **Photo Capture** — Screenshot AR view with constellation overlay
4. **Share** — Export to social media

## Features (V2)
1. **Deep Zoom** — Tap star → zoom through space to that system
2. **Universe Scale** — Earth → Solar System → Galaxy → Observable Universe
3. **Time Travel** — See sky at any date/time
4. **Constellation Collection** — Gamified discovery

## Tech Stack
- **Base:** Sky Map Android (Apache 2.0)
- **Language:** Kotlin
- **Rendering:** OpenGL ES 3.0 with custom shaders
- **Data:** HYG star database + NASA APIs
- **Build:** Gradle

## Links
- Original repo: https://github.com/sky-map-team/stardroid
- NASA APIs: https://api.nasa.gov/
- Star database: https://github.com/astronexus/HYG-Database

## Getting Started
```bash
# Prerequisites: Android Studio, JDK 17+

# Build
./gradlew assembleDebug

# Install on device
./gradlew installDebug
```

## Status
🚧 Phase 0: Setup & Research
