# Nav3 Transitions

Beautiful, pre-built navigation transitions for Jetpack Compose Navigation 3.

## Installation

Add to your `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.tbahlai:nav3-transitions:1.0.0")
}
```

## Usage

```kotlin
import com.tbahlai.nav3transitions.Nav3Transitions

NavDisplay(
    backStack = backStack,
    transitionSpec = { Nav3Transitions.iosStyle() },
    popTransitionSpec = { Nav3Transitions.iosStylePop() },
    // ...
)
```

## Available Transitions

- `iosStyle()` / `iosStylePop()` - iOS-like slide animation
- `flip()` / `flipPop()` - 3D flip effect
- `cube()` / `cubePop()` - Cube rotation effect
- `slideUp()` / `slideUpPop()` - Slide from bottom
- `rocket()` / `rocketPop()` - Rocket launch effect
- `spiral()` / `spiralPop()` - Spiral motion
- `zoom()` / `zoomPop()` - Zoom in/out
- `expand()` / `expandPop()` - Expand from center
- `fade()` / `fadePop()` - Simple fade
- `rotate()` / `rotatePop()` - Diagonal rotation

## Requirements

- Android API 24+
- Jetpack Compose
- Navigation 3

## License

MIT License - see LICENSE file
