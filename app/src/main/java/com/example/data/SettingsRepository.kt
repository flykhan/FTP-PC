package com.example.data

import android.content.Context
import android.content.SharedPreferences
import android.net.Uri
import android.provider.DocumentsContract
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SettingsRepository(context: Context) {

    private object Keys {
        const val PREFS_NAME = "beamftp_settings"
        const val SELECTED_FTP_SLOT = "selected_ftp_slot"
        const val RUN_IN_BACKGROUND = "run_in_background"
        const val INTERNAL_URI = "internal_storage_uri"
        const val SD_CARD_URI = "external_sd_card_uri"

        fun slotStorageUriKey(slot: Int) = "slot_storage_uri_${slot.coerceIn(1, 4)}"
        fun slotStorageNameKey(slot: Int) = "slot_storage_name_${slot.coerceIn(1, 4)}"
    }

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(Keys.PREFS_NAME, Context.MODE_PRIVATE)

    private val _settingsFlow = MutableStateFlow(readSettings())
    val settingsFlow: Flow<AppSettings> = _settingsFlow.asStateFlow()

    @Synchronized
    private fun readSettings(): AppSettings {
        val slot = prefs.getInt(Keys.SELECTED_FTP_SLOT, 1).coerceIn(1, 4)
        val slotPort = 2120 + slot
        val legacyInternalUri = prefs.getString(Keys.INTERNAL_URI, null)?.takeIf { it.isNotBlank() }
        val legacySdUri = prefs.getString(Keys.SD_CARD_URI, null)?.takeIf { it.isNotBlank() }

        val slotStorages = (1..4).associateWith { index ->
            val savedUri = prefs.getString(Keys.slotStorageUriKey(index), null)?.takeIf { it.isNotBlank() }
                ?: when (index) {
                    1 -> legacyInternalUri
                    2 -> legacySdUri
                    else -> null
                }
            val savedName = prefs.getString(Keys.slotStorageNameKey(index), null)?.takeIf { it.isNotBlank() }
                ?: savedUri?.let { runCatching { extractFriendlyFolderName(Uri.parse(it)) }.getOrNull() }
            FtpSlotStorage(uriString = savedUri, displayName = savedName)
        }

        return AppSettings(
            selectedFtpSlot = slot,
            slotStorages = slotStorages,
            runInBackground = prefs.getBoolean(Keys.RUN_IN_BACKGROUND, true),
            port = slotPort
        )
    }

    @Synchronized
    fun setSelectedFtpSlot(slot: Int) {
        val clamped = slot.coerceIn(1, 4)
        prefs.edit().putInt(Keys.SELECTED_FTP_SLOT, clamped).apply()
        _settingsFlow.value = readSettings()
    }

    @Synchronized
    fun setRunInBackground(value: Boolean) {
        prefs.edit().putBoolean(Keys.RUN_IN_BACKGROUND, value).apply()
        _settingsFlow.value = readSettings()
    }

    @Synchronized
    fun setSlotStorageUri(slot: Int, uri: Uri): String {
        val clamped = slot.coerceIn(1, 4)
        val label = extractFriendlyFolderName(uri)
        prefs.edit()
            .putString(Keys.slotStorageUriKey(clamped), uri.toString())
            .putString(Keys.slotStorageNameKey(clamped), label)
            .apply()
        _settingsFlow.value = readSettings()
        return label
    }

    private fun extractFriendlyFolderName(treeUri: Uri): String {
        val docId = runCatching { DocumentsContract.getTreeDocumentId(treeUri) }.getOrNull().orEmpty()
        val rawName = when {
            docId.equals("primary:", ignoreCase = true) -> "Internal Storage"
            docId.endsWith(":") && docId.isNotBlank() -> "SD Card"
            docId.contains(":") -> docId.substringAfterLast(":").substringAfterLast("/")
            else -> treeUri.lastPathSegment?.substringAfterLast("/") ?: "Selected Folder"
        }
        return rawName.replace("/", "_").replace("|", "_").ifBlank { "Selected Folder" }
    }
}
