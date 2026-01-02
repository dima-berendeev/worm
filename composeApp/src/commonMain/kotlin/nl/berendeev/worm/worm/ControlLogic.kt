package nl.berendeev.worm.worm

import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.type

fun handleKeyEvent(game: Game, keyEvent: KeyEvent): Game {
    if (keyEvent.type != KeyEventType.KeyDown) return game
    val direction = keyToDirection(keyEvent.key) ?: return game
    return Game(
        tryRedirectWorm(game.worm, direction),
        game.food
    )
}

fun keyToDirection(key: Key): Direction? = when (key) {
    Key.DirectionLeft -> Direction.LEFT
    Key.DirectionRight -> Direction.RIGHT
    Key.DirectionUp -> Direction.UP
    Key.DirectionDown -> Direction.DOWN
    else -> null
}

private fun tryRedirectWorm(worm: Worm, direction: Direction): Worm {
    return if (nextPosition(worm.head, direction) != worm.tail.firstOrNull()) {
        worm.copy(direction = direction)
    } else {
        worm
    }
}