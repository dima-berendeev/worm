package nl.berendeev.worm

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.inset
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.unit.dp

fun DrawScope.drawCell(x: Int, y: Int, block: DrawScope.() -> Unit) {
    val blockSize: Float = size.width / widthInBlocks
    scale(blockSize, Offset.Zero) {
        translate(x.toFloat() + 0.5f, y.toFloat() + 0.5f) {
            block()
        }
    }
}

fun DrawScope.drawWormSegment(posn: Posn) {
    drawCell(posn.x, posn.y) {
        drawCircle(color = GameColors.WormBorder, center = Offset.Zero, radius = 1f / 2)
        drawCircle(color = GameColors.WormBody, center = Offset.Zero, radius = 1f / 2 * 0.8f)
    }
}

fun DrawScope.drawFood(posn: Posn, animation: Animatable<Float, AnimationVector1D>) {
    drawCell(posn.x, posn.y) {
        drawCircle(
            color = GameColors.Food,
            center = Offset.Zero,
            radius = 1f / 2 * animation.value,
            alpha = animation.value
        )
    }
}

fun DrawScope.drawWormHead(posn: Posn, direction: Direction) {
    val directionDegrees = when (direction) {
        Direction.LEFT  -> -90f
        Direction.RIGHT -> 90f
        Direction.UP    -> 0f
        Direction.DOWN  -> 180f
    }

    drawCell(posn.x, posn.y) {
        rotate(degrees = directionDegrees, pivot = Offset.Zero) {
            drawCircle(
                color = GameColors.WormBorder,
                center = Offset.Zero,
                radius = 0.5f
            )
            drawCircle(
                color = GameColors.WormBody,
                center = Offset.Zero,
                radius = 0.4f
            )

            val eyeOffsetX = 0.22f
            val eyeY = -0.28f
            val pupilY = eyeY - 0.04f

            val eyeRadius = 1f / 8
            val pupilRadius = 1f / 14

            drawCircle(
                color = GameColors.EyeWhite,
                center = Offset(-eyeOffsetX, eyeY),
                radius = eyeRadius
            )
            drawCircle(
                color = GameColors.EyeWhite,
                center = Offset(eyeOffsetX, eyeY),
                radius = eyeRadius
            )

            drawCircle(
                color = GameColors.EyePupil,
                center = Offset(-eyeOffsetX, pupilY),
                radius = pupilRadius
            )
            drawCircle(
                color = GameColors.EyePupil,
                center = Offset(eyeOffsetX, pupilY),
                radius = pupilRadius
            )
        }
    }
}

fun DrawScope.drawWorm(worm: Worm) {
    drawWormHead(worm.head, worm.direction)
    worm.tail.forEach {
        drawWormSegment(it)
    }
}

fun DrawScope.renderGame(game: Game, animations: Map<Posn, Animatable<Float, AnimationVector1D>>) {
    drawRoundRect(GameColors.FieldBorder)
    inset(1.dp.toPx()){
        drawRoundRect(GameColors.Field)

        drawWorm(game.worm)
        game.food.forEach { foodPosn ->
            val animation = animations[foodPosn]
            drawFood(foodPosn, animation!!)
        }
    }
}

