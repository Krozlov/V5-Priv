package com.v5.loader.internal

internal object V5Http {
    const val BACKEND_HOST = "127.0.0.1"

    fun httpsGetBytes(host: String, path: String, jwt: String = ""): ByteArray? = null

    fun httpsGet(
        host: String,
        path: String,
        jwt: String = "",
    ): String = ""

    fun httpsPost(host: String, path: String, jsonBody: String): Pair<Int, String>? = null
}
