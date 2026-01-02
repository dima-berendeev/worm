package nl.berendeev.worm.worm

const val widthInBlocks = 30
const val heightInBlocks = 20

const val maxFoodCount = 5

data class Posn(val x: Int, val y: Int)

enum class Direction {
    LEFT, RIGHT, UP, DOWN
}

data class Worm(val head: Posn, val tail: List<Posn>, val direction: Direction)

enum class GameState{
    Running,
    GameOver
}
data class Game(val worm: Worm, val food:List<Posn>, val state: GameState)