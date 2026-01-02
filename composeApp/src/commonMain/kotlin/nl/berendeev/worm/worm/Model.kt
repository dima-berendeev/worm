package nl.berendeev.worm.worm

const val blockPerWidth = 30

data class Posn(val x: Int, val y: Int)

enum class Direction {
    LEFT, RIGHT, UP, DOWN
}

data class Worm(val head: Posn, val tail: List<Posn>, val direction: Direction)

data class Game(val worm: Worm, val food:List<Posn>)