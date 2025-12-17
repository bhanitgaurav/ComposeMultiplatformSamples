package com.bhanit.sample.loginexample

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform