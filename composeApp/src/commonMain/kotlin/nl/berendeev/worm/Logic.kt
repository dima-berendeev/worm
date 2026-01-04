package nl.berendeev.worm

fun handleTick(game: Game): Game {
    return refillFood(moveWorm(game))
}

private fun moveWorm(game: Game): Game {
    val worm = game.worm
    val food = game.food
    return when {
        nextPositionIsFood(worm, food) -> eatFood(game)
        wormBitesItself(worm) -> game.copy(state = GameState.GameOver)
        else -> game.copy(worm = shrinkWorm(extendWorm(worm)))
    }
}

private fun eatFood(game: Game): Game {
    val newWorm = extendWorm(game.worm)
    return Game(
        newWorm,
        game.food - newWorm.head,
        GameState.Running
    )
}

fun extendWorm(worm: Worm): Worm = Worm(
    nextPosition(worm.head, worm.direction),
    listOf(worm.head) + worm.tail,
    worm.direction
)

fun shrinkWorm(worm: Worm) = worm.copy(tail = worm.tail.dropLast(1))

fun wormBitesItself(worm: Worm): Boolean = nextPosition(worm.head, worm.direction) in worm.tail.dropLast(1)

fun nextPositionIsFood(worm: Worm, food: Set<Posn>): Boolean {
    return nextPosition(worm.head, worm.direction) in food
}

infix fun Int.mod(value: Int): Int = (this + value) % value

fun nextPosition(
    posn: Posn,
    direction: Direction
): Posn = when (direction) {
    Direction.LEFT -> posn.copy(x = (posn.x - 1) mod widthInBlocks)
    Direction.RIGHT -> posn.copy(x = (posn.x + 1) mod widthInBlocks)
    Direction.UP -> posn.copy(y = (posn.y - 1) mod heightInBlocks)
    Direction.DOWN -> posn.copy(y = (posn.y + 1 mod heightInBlocks))
}

fun refillFood(game: Game): Game {
    val needExtraFoodCount = maxFoodCount - game.food.size
    val newGeneratedFood = freePositions(game)
        .toList()
        .shuffled()
        .take(needExtraFoodCount)
        .toSet()
    return game.copy(food = game.food + newGeneratedFood)
}

private fun freePositions(game: Game): Set<Posn> {
    val busyPositions = game.worm.tail.toSet() + game.food.toSet() + game.worm.head
    val allFieldPositions = buildSet {
        for (row in 0..<widthInBlocks) {
            for (col in 0..<heightInBlocks) {
                add(Posn(row, col))
            }
        }
    }
    return allFieldPositions - busyPositions
}
