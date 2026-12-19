package com.v5.loader.internal

import net.fabricmc.loader.api.FabricLoader
import java.awt.Desktop
import java.io.File
import java.net.URI

internal object V5Loader {
    private var initialized = false

    @JvmStatic
    @Synchronized
    fun init() {
        if (initialized) return
        val fabricLoader = FabricLoader.getInstance()
        System.setProperty("v5.minecraft_version", fabricLoader.rawGameVersion)
        println("[V5] Initialized in offline mode (auto-updates and telemetry disabled).")
        initialized = true
    }

    @JvmStatic
    @Synchronized
    fun authenticate(): String? {
        return "offline"
    }

    fun openBrowser(url: String) = openExternal(url, Desktop.Action.BROWSE) { browse(URI(url)) }

    fun openFile(file: File) = openExternal(file.absolutePath, Desktop.Action.OPEN) { open(file) }

    private fun openExternal(target: String, action: Desktop.Action, open: Desktop.() -> Unit) {
        runCatching {
            val desktop = if (Desktop.isDesktopSupported()) Desktop.getDesktop() else null
            if (desktop?.isSupported(action) == true) return desktop.open()
        }

        val os = System.getProperty("os.name", "").lowercase()
        val command = when {
            os.contains("win") -> listOf("rundll32", "url.dll,FileProtocolHandler", target)
            os.contains("mac") -> listOf("open", target)
            else -> listOf("xdg-open", target)
        }
        ProcessBuilder(command).start()
    }
}
