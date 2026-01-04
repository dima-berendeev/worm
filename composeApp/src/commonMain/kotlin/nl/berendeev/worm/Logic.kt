package nl.berendeev.worm

fun handleTick(game: Game): Game {
    return moveGame(game)
}

private fun moveGame(game: Game): Game {
    val extendedWorm = extendWorm(game.worm)
    val extendedHeadLocatedInFood = extendedWorm.head in game.food
    if (extendedHeadLocatedInFood) {
        return refillFood(
            game.copy(
                worm = extendedWorm,
                food = game.food - extendedWorm.head
            )
        )
    }

    val shrunkWorm = shrinkWorm(extendedWorm)
    val wormBitItself = shrunkWorm.head in shrunkWorm.tail
    return if (wormBitItself) {
        game.copy(state = GameState.GameOver)
    } else {
        game.copy(worm = shrunkWorm)
    }
}

fun extendWorm(worm: Worm): Worm = Worm(
    nextPosition(worm.head, worm.direction),
    listOf(worm.head) + worm.tail,
    worm.direction
)

fun shrinkWorm(worm: Worm) = worm.copy(tail = worm.tail.dropLast(1))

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
    val newGeneratedFood = allFreeCells(game)
        .toList()
        .shuffled()
        .take(needExtraFoodCount)
        .toSet()
    return game.copy(food = game.food + newGeneratedFood)
}

private fun allFreeCells(game: Game): Set<Posn> {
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
