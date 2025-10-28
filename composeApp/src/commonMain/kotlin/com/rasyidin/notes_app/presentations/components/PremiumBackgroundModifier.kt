package com.rasyidin.notes_app.presentations.components

import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp
import com.rasyidin.notes_app.presentations.themes.NyatetColor
import kotlin.random.Random

fun Modifier.drawPremiumBackground(): Modifier = this.composed {
    val colorBase = listOf(Color(0xA66DA7FE), Color(0xB35471F1))
    val colorWave1 = Color(0xFF7F8DDA) // Darker wave
    val colorWave2 = Color(0xFFA5B0F8) // Lighter wave
    val colorParticles = NyatetColor.whiteColor40

    val wavePath1 = remember { Path() }
    val wavePath2 = remember { Path() }

    // Define the start of the particle zone (e.g., last 40% of the width)
    val particleZoneStartRelative = 0.7f // Particles start from 60% of the width
    val particles = remember {
        val random = Random(123)
        (1..12).map {
            Pair(
                particleZoneStartRelative + random.nextFloat() * (1f - particleZoneStartRelative),
                random.nextFloat()
            )
        }
    }

    val gradientBrush = remember {
        Brush.linearGradient(
            colors = colorBase,
            start = Offset.Zero,
            end = Offset(Float.POSITIVE_INFINITY, 0f)
        )
    }

    Modifier.drawBehind {
        val width = size.width
        val height = size.height

        drawRect(gradientBrush)

        // --- Draw Wave 1 (Darker) ---
        wavePath1.reset() // Reset path for new size
        // --- Draw Wave 1 (Darker) ---
        wavePath1.reset() // Reset path for new size
        wavePath1.moveTo(0f, height * 0.7f) // Start at bottom-left
        wavePath1.quadraticTo(
            width * 0.3f, height * 1.1f, // Control point (pulls curve down)
            width * 0.75f, height * 0.6f // End point
        )
        // Draw to bottom-right and bottom-left to create a fillable shape
        wavePath1.lineTo(width, height)
        wavePath1.lineTo(0f, height)
        wavePath1.close()


        // Draw to bottom-right and bottom-left to create a fillable shape
        wavePath1.lineTo(width, height)
        wavePath1.lineTo(0f, height)
        wavePath1.close()

        drawPath(
            path = wavePath1,
            color = colorWave1,
            alpha = 0.3f
        )

        // --- Draw Wave 2 (Lighter) ---
        wavePath2.reset() // Reset path for new size
        wavePath2.moveTo(width, 0f) // Start at top-right
        wavePath2.lineTo(width, height * 0.4f)
        wavePath2.quadraticTo(
            width * 0.8f, height * 0.5f, // Control point
            width * 0.3f, 0f             // End point
        )
        wavePath2.close()

        drawPath(
            path = wavePath2,
            color = colorWave2,
            alpha = 0.5f
        )

        // --- Draw Particles ---
        particles.forEach { (rx, ry) ->
            drawCircle(
                color = colorParticles,
                radius = (ry * 2f).dp.toPx(), // Vary radius slightly
                center = Offset(
                    x = rx * width,
                    y = ry * height
                )
            )
        }
    }
}