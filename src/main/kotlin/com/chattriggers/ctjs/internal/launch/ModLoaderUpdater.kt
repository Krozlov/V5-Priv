package com.chattriggers.ctjs.internal.launch

import java.io.File

internal object ModLoaderUpdater {
    fun stageUpdate(
        gameDir: File,
        modLoaderBytes: ByteArray,
        candidates: List<File>,
        restartRequired: Boolean,
    ) {
        // Self-updating disabled
    }
}
