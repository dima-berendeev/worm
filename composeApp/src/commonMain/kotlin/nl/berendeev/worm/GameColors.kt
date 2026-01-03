package nl.berendeev.worm

import androidx.compose.ui.graphics.Color

object GameColors {

    // 🐛 Червь — тело
    val WormBody   = Color(0xFF7AC74F)
    val WormBorder = Color(0xFF4E7C2F)

    // 👀 Глаза
    val EyeWhite  = Color(0xFFF6F8F7)   // мягкий белый (не чисто белый)
    val EyePupil  = Color(0xFF1F2A2E)   // почти чёрный, но мягче
    val EyeHighlight = Color(0xFFFFFFFF) // блик (по желанию)

    // 🍎 Еда
    val Food = Color(0xFFE63946)

    // 🌱 Поле
    val Field = Color(0xFF6ECFC1)
    val FieldBorder = Color(0xFF2F7F78)
}