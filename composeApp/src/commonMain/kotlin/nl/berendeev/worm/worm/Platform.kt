package nl.berendeev.worm.worm

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform