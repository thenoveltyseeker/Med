package com.medizinertechnology.mediziner

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform