package com.raithavarta.viewmodel

import android.app.Application
import android.content.Context
import android.speech.tts.TextToSpeech
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.raithavarta.database.RaithaDatabase
import com.raithavarta.model.FarmingTip
import com.raithavarta.model.UserPreferences
import com.raithavarta.model.WeatherData
import com.raithavarta.repository.RaithaRepository
import com.raithavarta.repository.dataStore
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Locale

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: RaithaRepository
    private var tts: TextToSpeech? = null
    private var isTtsReady = false

    init {
        val db = RaithaDatabase.getDatabase(application)
        repository = RaithaRepository(db.farmingTipDao(), application.dataStore)
        viewModelScope.launch { repository.populateIfEmpty() }
        initTts(application)
    }

    private fun initTts(context: Context) {
        tts = TextToSpeech(context) { status ->
            isTtsReady = status == TextToSpeech.SUCCESS
            tts?.language = Locale("kn", "IN")
        }
    }

    // User Preferences
    val userPreferences: StateFlow<UserPreferences> = repository.userPreferences
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserPreferences())

    // All Tips
    val allTips: StateFlow<List<FarmingTip>> = repository.allTips
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Favorites
    val favoriteTips: StateFlow<List<FarmingTip>> = repository.favoriteTips
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Selected Category
    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    // Filtered Tips
    val filteredTips: StateFlow<List<FarmingTip>> = combine(
        allTips, selectedCategory
    ) { tips, category ->
        if (category == "All") tips else tips.filter { it.category == category }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Search
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val searchResults: StateFlow<List<FarmingTip>> = _searchQuery
        .debounce(300)
        .flatMapLatest { query ->
            if (query.isBlank()) flowOf(emptyList())
            else repository.searchTips(query)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Weather
    val weatherData: StateFlow<WeatherData> = MutableStateFlow(WeatherData()).asStateFlow()

    // Speaking state
    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    // TTS
    fun speakText(text: String, isKannada: Boolean = false) {
        if (!isTtsReady) return
        if (_isSpeaking.value) {
            tts?.stop()
            _isSpeaking.value = false
            return
        }
        tts?.language = if (isKannada) Locale("kn", "IN") else Locale.ENGLISH
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
        _isSpeaking.value = true
        viewModelScope.launch {
            kotlinx.coroutines.delay(text.length * 80L + 500L)
            _isSpeaking.value = false
        }
    }

    fun stopTts() {
        tts?.stop()
        _isSpeaking.value = false
    }

    fun setCategory(category: String) { _selectedCategory.value = category }
    fun setSearchQuery(query: String) { _searchQuery.value = query }

    fun toggleFavorite(tip: FarmingTip) {
        viewModelScope.launch { repository.toggleFavorite(tip) }
    }

    fun setDarkMode(enabled: Boolean) {
        viewModelScope.launch { repository.setDarkMode(enabled) }
    }

    fun setKannada(enabled: Boolean) {
        viewModelScope.launch { repository.setKannada(enabled) }
    }

    fun login(name: String) {
        viewModelScope.launch { repository.setLoggedIn(name) }
    }

    fun logout() {
        viewModelScope.launch { repository.logout() }
    }

    fun setNotifications(enabled: Boolean) {
        viewModelScope.launch { repository.setNotifications(enabled) }
    }

    fun setTts(enabled: Boolean) {
        viewModelScope.launch { repository.setTts(enabled) }
    }

    override fun onCleared() {
        super.onCleared()
        tts?.shutdown()
    }
}