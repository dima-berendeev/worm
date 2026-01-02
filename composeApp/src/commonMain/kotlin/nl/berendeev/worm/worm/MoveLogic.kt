package nl.berendeev.worm.worm

fun handleTick(game: Game): Game {
    return Game(
        moveWorm(game.worm),
        game.food
    )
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
