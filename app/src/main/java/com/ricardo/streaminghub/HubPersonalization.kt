package com.ricardo.streaminghub

import android.content.Context
import android.graphics.Color

data class HubProfile(
    val displayName: String = "",
    val favoriteGenres: Set<String> = emptySet()
)

data class HubTheme(
    val id: String,
    val label: String,
    val background: Int,
    val surface: Int,
    val accent: Int,
    val text: Int = Color.WHITE,
    val secondaryText: Int = Color.LTGRAY
)

object HubPersonalization {
    private const val PREFS = "streaming_hub"
    private const val KEY_PROFILE_NAME = "profile_name"
    private const val KEY_PROFILE_GENRES = "profile_genres"
    private const val KEY_THEME = "theme"

    val genres = listOf(
        "Ação", "Aventura", "Ficção científica", "Suspense", "Terror",
        "Romance", "Comédia", "Drama", "Animação", "Anime", "Documentário"
    )

    val themes = listOf(
        HubTheme("Midnight", "Midnight", Color.rgb(7, 9, 15), Color.rgb(25, 30, 42), Color.rgb(115, 175, 255)),
        HubTheme("Ocean", "Ocean", Color.rgb(5, 12, 24), Color.rgb(18, 34, 54), Color.rgb(74, 170, 255)),
        HubTheme("Aurora", "Aurora", Color.rgb(10, 7, 22), Color.rgb(30, 22, 48), Color.rgb(153, 116, 255)),
        HubTheme("Emerald", "Emerald", Color.rgb(5, 15, 13), Color.rgb(19, 39, 34), Color.rgb(76, 205, 153)),
        HubTheme("Crimson", "Crimson", Color.rgb(18, 7, 10), Color.rgb(43, 20, 26), Color.rgb(255, 104, 125))
    )

    fun loadProfile(context: Context): HubProfile {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        return HubProfile(
            displayName = prefs.getString(KEY_PROFILE_NAME, "").orEmpty(),
            favoriteGenres = prefs.getStringSet(KEY_PROFILE_GENRES, emptySet())?.toSet().orEmpty()
        )
    }

    fun saveProfile(context: Context, profile: HubProfile) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_PROFILE_NAME, profile.displayName.trim())
            .putStringSet(KEY_PROFILE_GENRES, profile.favoriteGenres.toSet())
            .apply()
    }

    fun loadTheme(context: Context): HubTheme {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val selectedId = prefs.getString(KEY_THEME, "Midnight")
        return themes.firstOrNull { it.id == selectedId } ?: themes.first()
    }

    fun saveTheme(context: Context, themeId: String) {
        val validId = themes.firstOrNull { it.id == themeId }?.id ?: themes.first().id
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_THEME, validId)
            .apply()
    }
}
