package nl.berendeev.worm.worm

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope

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

fun DrawScope.renderGame(game: Game) {
    drawWorm(game.worm)
}

