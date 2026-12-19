package com.v5.loader.internal

import java.nio.file.Path

internal fun sessionFile(gameDir: Path): Path = gameDir.resolve(".v5/session.json")

internal fun readRefreshToken(sessionFile: Path): String? = null

internal fun persistRefreshToken(sessionFile: Path, refreshToken: String): Boolean = true

internal fun refreshSession(sessionFile: Path, refreshToken: String? = null): String? = null
