package com.lalu.app.adb

import kotlinx.coroutines.flow.StateFlow

/**
 * Contract for controlling the device over localhost Wireless Debugging ADB.
 * Implemented with real ADB pairing & shell execution in Phase 2.
 */
interface AdbClient {
    val connectionState: StateFlow<AdbConnectionState>

    suspend fun pair(host: String, port: Int, pairingCode: String): Result<Unit>
    suspend fun connect(host: String = "127.0.0.1", port: Int): Result<Unit>
    suspend fun shell(command: String): Result<String>
    suspend fun screencapPng(): Result<ByteArray>
    fun disconnect()
}
