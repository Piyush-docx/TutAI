package com.google.ai.edge.gallery.data

import android.content.Context
import androidx.core.content.edit

private const val PREFS_NAME = "tutai_user_profile"
private const val KEY_NAME = "name"
private const val KEY_CLASS = "cls"
private const val KEY_LANGUAGE = "language"

data class UserProfile(val name: String, val cls: Int, val language: String)

object UserProfileStore {
    fun save(context: Context, profile: UserProfile) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit {
            putString(KEY_NAME, profile.name)
            putInt(KEY_CLASS, profile.cls)
            putString(KEY_LANGUAGE, profile.language)
        }
    }

    fun load(context: Context): UserProfile? {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val name = prefs.getString(KEY_NAME, null) ?: return null
        return UserProfile(
            name = name,
            cls = prefs.getInt(KEY_CLASS, 4),
            language = prefs.getString(KEY_LANGUAGE, "English") ?: "English",
        )
    }

    fun exists(context: Context): Boolean =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).contains(KEY_NAME)
}
