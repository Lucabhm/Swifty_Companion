package de.lbohm.swifty

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
