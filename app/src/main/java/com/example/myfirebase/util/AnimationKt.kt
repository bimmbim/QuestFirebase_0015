package com.example.myfirebase.util

import androidx.compose.animation.crossFade
import androidx.compose.animation.FadeIn
import androidx.compose.animation.FadeOut
import androidx.compose.animation withMutableState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Animasi fade in untuk munculnya komponen
 */
@Composable
fun FadeInComposable(visible: Boolean, content: @Composable () -> Unit) {
    if (visible) {
        FadeIn(
            targetOffset = 1f,
            animationSpec = androidx.compose.animation tween(duration = 300)
        ) {
            content()
        }
    }
}

/**
 * Animasi fade out untuk menghilangkan komponen
 */
@Composable
fun FadeOutComposable(visible: Boolean, content: @Composable () -> Unit) {
    if (visible) {
        FadeOut(
            targetOffset = 1f,
            animationSpec = androidx.compose.animation tween(duration = 300)
        ) {
            content()
        }
    }
}

/**
 * Transisi fade antara dua halaman menggunakan crossFade
 * @param progress Progress animasi dari 0 hingga 1
 * @param content1 Konten pertama (saat progress = 0)
 * @param content2 Konten kedua (saat progress = 1)
 */
@Composable
fun crossFadeTransition(
    progress: Float,
    content1: @Composable () -> Unit,
    content2: @Composable () -> Unit
) {
    crossFade(
        progress = progress,
        fadeContent = { content1() },
        content = { content2() }
    )
}