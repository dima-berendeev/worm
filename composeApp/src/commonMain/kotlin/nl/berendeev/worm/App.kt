package nl.berendeev.worm

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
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
            val tail = emptyList<Posn>()
            val worm = Worm(Posn(widthInBlocks/2, heightInBlocks/2), tail, Direction.LEFT)
            val gameWithoutFood = Game(worm, emptyList(), GameState.Running)
            mutableStateOf(refillFood(gameWithoutFood))
        }
        val focusRequester = remember { FocusRequester() }
        Canvas(
            modifier = Modifier
                .aspectRatio(widthInBlocks.toFloat()/heightInBlocks)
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
