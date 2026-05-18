package com.raithavarta.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import com.raithavarta.database.FarmingTipDao
import com.raithavarta.model.FarmingTip
import com.raithavarta.model.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "raitha_prefs")

class RaithaRepository(
    private val farmingTipDao: FarmingTipDao,
    private val dataStore: DataStore<Preferences>
) {
    companion object {
        val IS_DARK_MODE = booleanPreferencesKey("is_dark_mode")
        val IS_KANNADA = booleanPreferencesKey("is_kannada")
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val USER_NAME = stringPreferencesKey("user_name")
        val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        val TTS_ENABLED = booleanPreferencesKey("tts_enabled")
    }

    val allTips: Flow<List<FarmingTip>> = farmingTipDao.getAllTips()
    val favoriteTips: Flow<List<FarmingTip>> = farmingTipDao.getFavoriteTips()

    fun getTipsByCategory(category: String): Flow<List<FarmingTip>> =
        farmingTipDao.getTipsByCategory(category)

    fun searchTips(query: String): Flow<List<FarmingTip>> =
        farmingTipDao.searchTips(query)

    suspend fun populateIfEmpty() {
        if (farmingTipDao.getCount() == 0) {
            farmingTipDao.insertAll(TipDataSource.getSampleTips())
        }
    }

    suspend fun toggleFavorite(tip: FarmingTip) {
        farmingTipDao.updateFavorite(tip.id, !tip.isFavorite)
    }

    val userPreferences: Flow<UserPreferences> = dataStore.data
        .catch { emit(emptyPreferences()) }
        .map { prefs ->
            UserPreferences(
                isDarkMode = prefs[IS_DARK_MODE] ?: false,
                isKannada = prefs[IS_KANNADA] ?: false,
                isLoggedIn = prefs[IS_LOGGED_IN] ?: false,
                userName = prefs[USER_NAME] ?: "",
                notificationsEnabled = prefs[NOTIFICATIONS_ENABLED] ?: true,
                ttsEnabled = prefs[TTS_ENABLED] ?: true
            )
        }

    suspend fun setDarkMode(enabled: Boolean) {
        dataStore.edit { it[IS_DARK_MODE] = enabled }
    }

    suspend fun setKannada(enabled: Boolean) {
        dataStore.edit { it[IS_KANNADA] = enabled }
    }

    suspend fun setLoggedIn(name: String) {
        dataStore.edit {
            it[IS_LOGGED_IN] = true
            it[USER_NAME] = name
        }
    }

    suspend fun logout() {
        dataStore.edit {
            it[IS_LOGGED_IN] = false
            it[USER_NAME] = ""
        }
    }

    suspend fun setNotifications(enabled: Boolean) {
        dataStore.edit { it[NOTIFICATIONS_ENABLED] = enabled }
    }

    suspend fun setTts(enabled: Boolean) {
        dataStore.edit { it[TTS_ENABLED] = enabled }
    }
}