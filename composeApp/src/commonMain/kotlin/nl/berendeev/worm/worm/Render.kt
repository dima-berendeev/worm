package nl.berendeev.worm.worm

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.inset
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

fun DrawScope.drawFood(posn: Posn) {
    drawCell(posn.x, posn.y) {
        drawCircle(color = GameColors.Food, center = Offset.Zero, radius = 1f / 2)
    }
}

fun DrawScope.drawWorm(worm: Worm) {
    drawWormSegment(worm.head)
    worm.tail.forEach {
        drawWormSegment(it)
    }
}

fun DrawScope.renderGame(game: Game) {
    drawRoundRect(GameColors.FieldBorder)
    inset(1.dp.toPx()){
        drawRoundRect(GameColors.Field)

        drawWorm(game.worm)
        game.food.forEach { foodPosn ->
            drawFood(foodPosn)
        }
    }
}

