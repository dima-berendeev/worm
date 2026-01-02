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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.onKeyEvent
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.time.Duration.Companion.milliseconds

@Composable
@Preview
fun App() {
    MaterialTheme {
        var game by remember {
            val tail = listOf(Posn(11, 10), Posn(12, 10), Posn(13, 10))
            val worm = Worm(Posn(10, 10), tail, Direction.LEFT)
            val gameWithoutFood = Game(worm, emptyList())
            mutableStateOf(refillFood(gameWithoutFood))
        }
        val focusRequester = remember { FocusRequester() }
        Canvas(
            modifier = Modifier
                .aspectRatio(1f)
                .background(Color.LightGray)
                .focusRequester(focusRequester)
                .focusable()
                .onKeyEvent { event: KeyEvent ->
                    game = handleKeyEvent(game, event)
                    true
                }
                .fillMaxSize()) {
            renderGame(game)
        }

        LaunchedEffect(Unit) {
            focusRequester.requestFocus()
            while (true) {
                ensureActive()
                delay(500.milliseconds)
                game = handleTick(game)
                println(game)
            }
        }
    }
}
