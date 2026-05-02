package com.priyanshu.readora.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.util.lerp

@Composable
fun PageFlipContainer(
    modifier: Modifier = Modifier,
    content: @Composable (page: Int) -> Unit
) {
    var currentPage by remember { mutableIntStateOf(0) }
    var isFlipping by remember { mutableStateOf(false) }
    val animatedProgress by animateFloatAsState(
        targetValue = if (isFlipping) 1f else 0f,
        animationSpec = tween(600),
        finishedListener = {
            if (isFlipping) {
                currentPage++
                isFlipping = false
            }
        }
    )

    val density = LocalDensity.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .clickable {
                if (!isFlipping) {
                    isFlipping = true
                }
            }
    ) {
        // Bottom Page (Next)
        Box(modifier = Modifier.fillMaxSize()) {
            content(currentPage + 1)
        }

        // Top Page (Current) with Flip Animation
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    rotationY = animatedProgress * -180f
                    cameraDistance = 12f * density.density
                    alpha = if (animatedProgress > 0.5f) 0f else 1f
                }
        ) {
            content(currentPage)
        }
    }
}
