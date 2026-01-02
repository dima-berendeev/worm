package nl.berendeev.worm.worm

fun handleTick(game: Game): Game {
    return refillFood(moveWorm(game))
}


private fun moveWorm(game: Game): Game {
    val worm = game.worm
    val food = game.food
    return when {
        nextPositionIsFood(worm, food) -> {
            Game(
                Worm(
                    nextPosition(worm.head, worm.direction),
                    listOf(worm.head) + worm.tail,
                    worm.direction
                ),
                food - nextPosition(worm.head, worm.direction),
                GameState.Running
            )
        }
        nextPosition(worm.head,worm.direction) in worm.tail.dropLast(1) -> game.copy(state = GameState.GameOver)
        else -> game.copy(worm = Worm(
            nextPosition(worm.head, worm.direction),
            (listOf(worm.head) + worm.tail).dropLast(1),
            worm.direction
        ))

    }
}

private fun nextPositionIsFood(worm: Worm, food: List<Posn>): Boolean {
    return nextPosition(worm.head, worm.direction) in food
}


infix   fun Int.mod (value:Int):Int = (this + value ) % value


fun nextPosition(
    posn: Posn,
    direction: Direction
): Posn = when (direction) {
    Direction.LEFT -> posn.copy(x =  (posn.x - 1) mod widthInBlocks)
    Direction.RIGHT -> posn.copy(x = (posn.x + 1)  mod widthInBlocks)
    Direction.UP -> posn.copy(y = (posn.y - 1) mod heightInBlocks)
    Direction.DOWN -> posn.copy(y = (posn.y + 1 mod heightInBlocks))
}

fun refillFood(game: Game): Game {
    val busyPositions = setOf(game.worm.head) + game.worm.tail.toSet() + game.food.toSet()
    val fieldsPositions = (0..<widthInBlocks)
        .flatMap { x ->
            (0..<heightInBlocks)
                .map { y -> Posn(x, y) }
        }.toSet()
    val freePositions = fieldsPositions - busyPositions
    val needExtraFoodCount = maxFoodCount - game.food.size
    val newGeneratedFood: List<Posn> = freePositions.toList().shuffled().take(needExtraFoodCount)
    return game.copy(food = game.food + newGeneratedFood)
}