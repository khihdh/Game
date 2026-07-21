package com.example.game

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform