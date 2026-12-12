package com.zulfiqaresports.app.settings

import android.content.Context

/** Small, offline-only display preferences. No network or account state is stored here. */
class AppPreferenceStore(context: Context) {
    private val preferences = context.applicationContext.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    var startDestination: String
        get() = preferences.getString(KEY_START_DESTINATION, DEFAULT_START_DESTINATION)
            ?.takeIf { it in ALLOWED_START_DESTINATIONS } ?: DEFAULT_START_DESTINATION
        set(value) {
            require(value in ALLOWED_START_DESTINATIONS) { "Unsupported start destination" }
            check(preferences.edit().putString(KEY_START_DESTINATION, value).commit()) {
                "Could not save the start screen preference"
            }
        }

    var showPlayerUids: Boolean
        get() = preferences.getBoolean(KEY_SHOW_PLAYER_UIDS, true)
        set(value) {
            check(preferences.edit().putBoolean(KEY_SHOW_PLAYER_UIDS, value).commit()) {
                "Could not save player UID visibility"
            }
        }

    var compactPlayerRows: Boolean
        get() = preferences.getBoolean(KEY_COMPACT_PLAYER_ROWS, false)
        set(value) {
            check(preferences.edit().putBoolean(KEY_COMPACT_PLAYER_ROWS, value).commit()) {
                "Could not save player list density"
            }
        }

    companion object {
        private const val PREFERENCES_NAME = "zfq_local_app_preferences_v1"
        private const val KEY_START_DESTINATION = "start_destination"
        private const val KEY_SHOW_PLAYER_UIDS = "show_player_uids"
        private const val KEY_COMPACT_PLAYER_ROWS = "compact_player_rows"
        const val DEFAULT_START_DESTINATION = "HOME"
        val ALLOWED_START_DESTINATIONS = setOf("HOME", "RECORDS", "PLAYERS", "RESULTS")
    }
}
