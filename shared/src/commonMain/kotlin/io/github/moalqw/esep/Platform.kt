package io.github.moalqw.esep

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
