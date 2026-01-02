package nl.berendeev.worm.worm

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate


fun DrawScope.drawCell(x: Int, y:Int, block: DrawScope.()->Unit) {
    val blockSize: Float = size.width / widthInBlocks
        scale(blockSize, Offset.Zero){
            translate(x.toFloat(),y.toFloat()){

            block()
        }
    }
}

fun DrawScope.drawWormSegment(posn: Posn) {
    drawCell(posn.x, posn.y){
        drawCircle(color = Color.Red, center = Offset.Zero, radius = 1f/2)
    }
}

fun DrawScope.drawFood(posn: Posn) {
    drawCell(posn.x, posn.y){
        drawCircle(color = Color.Green, center = Offset.Zero, radius = 1f/2)
    }
}

fun DrawScope.drawWorm(worm: Worm) {
    drawWormSegment(worm.head)
    worm.tail.forEach {
        drawWormSegment(it)
    }
}

fun DrawScope.renderGame(game: Game) {
    drawWorm(game.worm)
    game.food.forEach { foodPosn ->
        drawFood(foodPosn)
    }
}

