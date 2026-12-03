package io.github.vasylkozak_dev.flippablecard

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun FlippableCard(
    front: @Composable () -> Unit,
    back: @Composable () -> Unit
) {
    var isFlipped by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .clickable { isFlipped = !isFlipped }
    ) {
        if (isFlipped) {
            back()
        } else {
            front()
        }
    }




}