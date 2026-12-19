package com.chattriggers.ctjs.api

object V5Irc {
    @JvmStatic @Volatile var enabled = false
    @JvmStatic @Volatile var autoMeow = false
    @JvmStatic @Volatile var randomChoiceMeow = true

    internal fun stop() {}

    @JvmStatic
    fun reconnect() {}

    @JvmStatic
    fun send(content: String) {}
}
