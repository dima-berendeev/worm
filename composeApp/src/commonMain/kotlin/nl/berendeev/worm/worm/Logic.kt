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
    posn: Posn,
    direction: Direction
): Posn = when (direction) {
    Direction.LEFT -> posn.copy(x = (posn.x - 1) % widthInBlocks)
    Direction.RIGHT -> posn.copy(x = (posn.x + 1) % widthInBlocks)
    Direction.UP -> posn.copy(y = (posn.y - 1) % widthInBlocks)
    Direction.DOWN -> posn.copy(y = (posn.y + 1) % widthInBlocks)
}

fun refillFood(game: Game): Game {
    val busyPositions = setOf(game.worm.head) + game.worm.tail.toSet() + game.food.toSet()
    val fieldsPositions = (0..<widthInBlocks)
        .flatMap { x ->
            (0..<heightInBlocks)
                .map { y -> Posn(x, y) }
        }.toSet()
    val freePositions = fieldsPositions-busyPositions
    val needExtraFoodCount = maxFoodCount - game.food.size
    val newGeneratedFood: List<Posn> =  freePositions.toList().shuffled().take(needExtraFoodCount)
    return game.copy(food = game.food + newGeneratedFood)
}