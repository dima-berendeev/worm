package nl.berendeev.worm

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.focusable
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
import kotlinx.coroutines.launch
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.time.Duration.Companion.milliseconds
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
@Composable
@Preview
fun App() {
    MaterialTheme {
        var game by remember {
            val tail = emptyList<Posn>()
            val worm = Worm(Posn(widthInBlocks / 2, heightInBlocks / 2), tail, Direction.LEFT)
            val gameWithoutFood = Game(worm, emptyList(), GameState.Running)
            mutableStateOf(refillFood(gameWithoutFood))
        }
        val focusRequester = remember { FocusRequester() }

        val animations = remember { mutableStateMapOf<Posn, Animatable<Float, AnimationVector1D>>() }

        val toDelete= animations.keys - game.food.toSet()
        toDelete.forEach {
            animations.remove(it)
        }

        val newFood = game.food.toSet() - animations.keys

        val scope = rememberCoroutineScope()

        if (newFood.isNotEmpty()) {
            val anim = Animatable(0f)
            scope.launch {
                anim.animateTo(
                    targetValue = 1f,
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessLow
                    )
                )
            }
            animations.putAll(newFood.associateWith { anim })
        }

        Canvas(
            modifier = Modifier
                .aspectRatio(widthInBlocks.toFloat() / heightInBlocks)
                .focusRequester(focusRequester)
                .focusable()
                .onKeyEvent { event: KeyEvent ->
                    game = handleKeyEvent(game, event)
                    true
                }
                .fillMaxSize()
        ) {
            renderGame(game, animations)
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

