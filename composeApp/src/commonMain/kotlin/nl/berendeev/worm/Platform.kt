package nl.berendeev.worm

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform