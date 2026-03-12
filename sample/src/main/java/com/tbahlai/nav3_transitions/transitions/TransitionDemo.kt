package com.tbahlai.nav3_transitions.transitions

import androidx.compose.animation.ContentTransform
import androidx.compose.ui.graphics.Color
import com.tbahlai.nav3transitions.Nav3Transitions

data class TransitionDemo(
    val name: String,
    val functionName: String,
    val description: String,
    val emoji: String,
    val transition: ContentTransform,
    val transitionPop: ContentTransform
)

val allTransitions = listOf(
    TransitionDemo(
        name = "iOS Style",
        functionName = "Nav3Transitions.iosStyle()",
        description = "Classic iOS push with depth",
        emoji = "📱",
        transition = Nav3Transitions.iosStyle(),
        transitionPop = Nav3Transitions.iosStylePop()
    ),
    TransitionDemo(
        name = "Flip",
        functionName = "Nav3Transitions.flip()",
        description = "Quick flip animation",
        emoji = "🔄",
        transition = Nav3Transitions.flip(),
        transitionPop = Nav3Transitions.flipPop()
    ),
    TransitionDemo(
        name = "Cube",
        functionName = "Nav3Transitions.cube()",
        description = "Cubic 3D effect",
        emoji = "🎲",
        transition = Nav3Transitions.cube(),
        transitionPop = Nav3Transitions.cubePop()
    ),
    TransitionDemo(
        name = "Slide Up",
        functionName = "Nav3Transitions.slideUp()",
        description = "Bottom to top slide",
        emoji = "⬆️",
        transition = Nav3Transitions.slideUp(),
        transitionPop = Nav3Transitions.slideUpPop()
    ),
    TransitionDemo(
        name = "Rocket",
        functionName = "Nav3Transitions.rocket()",
        description = "Rocket launch effect",
        emoji = "🚀",
        transition = Nav3Transitions.rocket(),
        transitionPop = Nav3Transitions.rocketPop()
    ),
    TransitionDemo(
        name = "Spiral",
        functionName = "Nav3Transitions.spiral()",
        description = "Diagonal spiral motion",
        emoji = "🌀",
        transition = Nav3Transitions.spiral(),
        transitionPop = Nav3Transitions.spiralPop()
    ),
    TransitionDemo(
        name = "Zoom",
        functionName = "Nav3Transitions.zoom()",
        description = "Simple scale animation",
        emoji = "🔍",
        transition = Nav3Transitions.zoom(),
        transitionPop = Nav3Transitions.zoomPop()
    ),
    TransitionDemo(
        name = "Expand",
        functionName = "Nav3Transitions.expand()",
        description = "Vertical expand effect",
        emoji = "📎",
        transition = Nav3Transitions.expand(),
        transitionPop = Nav3Transitions.expandPop()
    ),
    TransitionDemo(
        name = "Fade",
        functionName = "Nav3Transitions.fade()",
        description = "Simple crossfade",
        emoji = "🌫️",
        transition = Nav3Transitions.fade(),
        transitionPop = Nav3Transitions.fadePop()
    ),
    TransitionDemo(
        name = "Rotate",
        functionName = "Nav3Transitions.rotate()",
        description = "Corner rotation effect",
        emoji = "🔄",
        transition = Nav3Transitions.rotate(),
        transitionPop = Nav3Transitions.rotatePop()
    )
)

val gradients = listOf(
    listOf(Color(0xFFDCC5E1), Color(0xFFCE93D8)),
    listOf(Color(0xFFD3E6F6), Color(0xFF90CAF9)),
    listOf(Color(0xFFF6D1DE), Color(0xFFF48FB1)),
    listOf(Color(0xFFDEF1DE), Color(0xFFA5D6A7)),
    listOf(Color(0xFFF6E6CD), Color(0xFFFFCC80)),
    listOf(Color(0xFFDFD6F1), Color(0xFFB39DDB)),
    listOf(Color(0xFFFCDED4), Color(0xFFFFAB91)),
    listOf(Color(0xFFC6E8EC), Color(0xFF80DEEA)),
    listOf(Color(0xFFF8BBD0), Color(0xFFF48FB1)),
    listOf(Color(0xFFCFD8DC), Color(0xFFB0BEC5))
)