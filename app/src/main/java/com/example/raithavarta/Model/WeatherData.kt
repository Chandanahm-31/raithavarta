package com.raithavarta.model

data class WeatherData(
    val location: String = "Bengaluru, Karnataka",
    val temperature: Int = 28,
    val feelsLike: Int = 31,
    val humidity: Int = 72,
    val windSpeed: Int = 14,
    val rainProbability: Int = 35,
    val condition: String = "Partly Cloudy",
    val conditionKannada: String = "ಭಾಗಶಃ ಮೋಡ",
    val farmingAdvice: String = "Good day for irrigation. Avoid pesticide spraying due to wind.",
    val farmingAdviceKannada: String = "ನೀರಾವರಿಗೆ ಉತ್ತಮ ದಿನ. ಗಾಳಿಯಿಂದಾಗಿ ಕೀಟನಾಶಕ ಸಿಂಪಡಿಸುವಿಕೆಯನ್ನು ತಪ್ಪಿಸಿ.",
    val weatherIcon: String = "⛅"
)