package nl.berendeev.worm.worm

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.time.Duration.Companion.milliseconds

val blockPerWidth = 30

data class Posn(val x: Int, val y: Int)

enum class Direction {
    LEFT, RIGHT, UP, DOWN
}

data class Worm(val head: Posn, val tail: List<Posn>, val direction: Direction)

fun DrawScope.drawSegment(posn: Posn) {
    val blockSize: Float = size.width / blockPerWidth
    val center = Offset(posn.x.toFloat() * blockSize, posn.y.toFloat() * blockSize)
    drawCircle(color = Color.Red, center = center, radius = blockSize / 2)
}

fun DrawScope.drawWorm(worm: Worm) {
    drawSegment(worm.head)
    worm.tail.forEach {
        drawSegment(it)
    }
}

fun onTick(worm: Worm): Worm {
    return moveWorm(worm)
}

private fun moveWorm(worm: Worm): Worm {
    return Worm(
        nextPosition(worm.head, worm.direction),
        (listOf(worm.head) + worm.tail).dropLast(1),
        worm.direction
    )
}

fun nextPosition(
    head: Posn,
    direction: Direction
): Posn = when (direction) {
    Direction.LEFT -> head.copy(x = (head.x - 1) % blockPerWidth)
    Direction.RIGHT -> head.copy(x = (head.x + 1) % blockPerWidth)
    Direction.UP -> head.copy(y = (head.y - 1) % blockPerWidth)
    Direction.DOWN -> head.copy(y = (head.y + 1) % blockPerWidth)
}


fun keyToDirection(key: Key): Direction? = when (key) {
    Key.DirectionLeft -> Direction.LEFT
    Key.DirectionRight -> Direction.RIGHT
    Key.DirectionUp -> Direction.UP
    Key.DirectionDown -> Direction.DOWN
    else -> null
}

fun onKey(worm: Worm, keyEvent: KeyEvent): Worm {
    if (keyEvent.type != KeyEventType.KeyDown) return worm
    val direction = keyToDirection(keyEvent.key)?: return worm
    return tryRedirectWorm(worm, direction)
}

private fun tryRedirectWorm(worm: Worm, direction: Direction): Worm {
    return if (nextPosition(worm.head, direction) != worm.tail.firstOrNull()) {
        worm.copy(direction = direction)
    } else {
        worm
    }
}

@Composable
@Preview
fun App() {
    MaterialTheme {
        val tail = listOf(Posn(11, 10), Posn(12, 10), Posn(13, 10))
        var worm by remember { mutableStateOf(Worm(Posn(10, 10), tail, Direction.LEFT)) }
        val focusRequester = remember { FocusRequester() }
        Canvas(
            modifier = Modifier
                .aspectRatio(1f)
                .background(Color.LightGray)
                .focusRequester(focusRequester)
                .focusable()
                .onKeyEvent { event: KeyEvent ->
                    worm = onKey(worm, event)
                    true
                }
                .fillMaxSize()) {
            drawWorm(worm)
        }

        LaunchedEffect(Unit) {
            focusRequester.requestFocus()
            while (true) {
                ensureActive()
                delay(500.milliseconds)
                worm = onTick(worm)
                println(worm)
            }
        }
    }
}
