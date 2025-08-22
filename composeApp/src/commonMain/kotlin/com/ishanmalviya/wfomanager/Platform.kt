package com.ishanmalviya.wfomanager

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform