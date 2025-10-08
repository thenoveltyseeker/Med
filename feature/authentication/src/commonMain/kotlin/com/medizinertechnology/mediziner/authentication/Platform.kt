package com.medizinertechnology.mediziner.authentication

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform