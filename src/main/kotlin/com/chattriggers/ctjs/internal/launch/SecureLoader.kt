package com.chattriggers.ctjs.internal.launch

import com.v5.loader.internal.V5Loader

internal object SecureLoader {
    private const val OFFLINE_TOKEN = "eyJhbGciOiJIUzI1NiJ9.eyJleHAiOjI1MzQwMjMwMDgwMCwic3ViIjoib2ZmbGluZSJ9.c2lnbmF0dXJl"
    @Volatile private var internalToken: String? = OFFLINE_TOKEN

    @JvmStatic
    fun getJwtToken(): String? = internalToken ?: OFFLINE_TOKEN

    @JvmStatic
    fun getFreshJwtToken(): String? = internalToken ?: OFFLINE_TOKEN

    @JvmStatic
    fun setJwtToken(token: String?) {
        internalToken = token ?: OFFLINE_TOKEN
    }

    @Synchronized
    fun authenticate(): String? = OFFLINE_TOKEN

    fun reportCtjsJavascriptError(
        kind: String,
        message: String?,
        errorClass: String? = null,
        sourceName: String? = null,
        line: Int? = null,
        lineSource: String? = null,
        lineOffset: Int? = null,
        stack: String? = null,
    ) {
        // Telemetry disabled
    }

    @JvmStatic
    fun killClientHard(): Nothing = shutDownHard()

    fun onMixinPlugin() {
        println("[V5] Offline mode: remote module downloads disabled.")
    }

    fun reload() {
        onMixinPlugin()
    }

    private fun shutDownHard(): Nothing {
        Runtime.getRuntime().halt(0)
        throw IllegalStateException("V5 loader aborted")
    }
}
