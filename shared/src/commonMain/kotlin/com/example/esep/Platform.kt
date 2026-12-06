package com.example.esep

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
