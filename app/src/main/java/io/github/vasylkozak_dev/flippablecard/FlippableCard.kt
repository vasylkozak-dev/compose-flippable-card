package io.github.vasylkozak_dev.flippablecard

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer

@Composable
fun FlippableCard(
    front: @Composable () -> Unit,
    back: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    var isFlipped by remember { mutableStateOf(false) }
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween (durationMillis = 400)
    )

    Box(
        modifier = modifier
            .clickable { isFlipped = !isFlipped }
            .graphicsLayer(rotationY = rotation),
        contentAlignment = Alignment.Center
    ) {
        if (rotation >= 90f) {
            Box(modifier = Modifier.graphicsLayer(rotationY = 180f)) {
                back()
            }
        } else {
            front()
        }
    }
}