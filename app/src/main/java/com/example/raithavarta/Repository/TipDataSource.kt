package com.raithavarta.repository

import com.raithavarta.model.FarmingTip
import com.raithavarta.ui.theme.*

object TipDataSource {

    fun getSampleTips(): List<FarmingTip> = listOf(
        FarmingTip(
            id = 1,
            cropName = "Paddy",
            cropNameKannada = "ಭತ್ತ",
            tipTitle = "Proper Water Management",
            tipTitleKannada = "ಸರಿಯಾದ ನೀರಿನ ನಿರ್ವಹಣೆ",
            tipContent = "Maintain 2-5 cm standing water during vegetative stage. Drain field 10 days before harvest for better grain quality and easy harvesting.",
            tipContentKannada = "ಸಸ್ಯಕ ಹಂತದಲ್ಲಿ 2-5 ಸೆಂ.ಮೀ. ನಿಂತ ನೀರನ್ನು ಕಾಯ್ದುಕೊಳ್ಳಿ. ಉತ್ತಮ ಧಾನ್ಯ ಗುಣಮಟ್ಟಕ್ಕಾಗಿ ಕೊಯ್ಲಿಗೆ 10 ದಿನ ಮೊದಲು ಹೊಲವನ್ನು ಬರಿದು ಮಾಡಿ.",
            category = "Paddy",
            season = "Kharif",
            imageEmoji = "🌾",
            gradientStart = 0xFF1B4332,
            gradientEnd = 0xFF40916C
        ),
        FarmingTip(
            id = 2,
            cropName = "Paddy",
            cropNameKannada = "ಭತ್ತ",
            tipTitle = "Nitrogen Fertilizer Timing",
            tipTitleKannada = "ಸಾರಜನಕ ಗೊಬ್ಬರ ಸಮಯ",
            tipContent = "Apply nitrogen in 3 splits: 1/3 basal, 1/3 at tillering (25-30 days), 1/3 at panicle initiation. Avoid excess nitrogen to prevent lodging.",
            tipContentKannada = "ಸಾರಜನಕವನ್ನು 3 ಭಾಗಗಳಲ್ಲಿ ಹಾಕಿ: 1/3 ಆಧಾರ, 1/3 ಟಿಲ್ಲರಿಂಗ್‌ನಲ್ಲಿ, 1/3 ಪ್ಯಾನಿಕಲ್ ಆರಂಭದಲ್ಲಿ.",
            category = "Paddy",
            season = "Kharif",
            imageEmoji = "🌱",
            gradientStart = 0xFF1B4332,
            gradientEnd = 0xFF52B788
        ),
        FarmingTip(
            id = 3,
            cropName = "Tomato",
            cropNameKannada = "ಟೊಮ್ಯಾಟೊ",
            tipTitle = "Staking & Pruning",
            tipTitleKannada = "ಆಧಾರ ಕಟ್ಟುವಿಕೆ ಮತ್ತು ಕತ್ತರಿಸುವಿಕೆ",
            tipContent = "Stake plants at 25 cm height. Remove suckers below first flower cluster. This improves air circulation and increases fruit size by 30%.",
            tipContentKannada = "25 ಸೆಂ.ಮೀ. ಎತ್ತರದಲ್ಲಿ ಗಿಡಗಳಿಗೆ ಆಧಾರ ಕೊಡಿ. ಮೊದಲ ಹೂಗೊಂಚಲ ಕೆಳಗಿನ ಶಾಖೆಗಳನ್ನು ತೆಗೆಯಿರಿ.",
            category = "Tomato",
            season = "All Season",
            imageEmoji = "🍅",
            gradientStart = 0xFF7B2D00,
            gradientEnd = 0xFFE05A2B
        ),
        FarmingTip(
            id = 4,
            cropName = "Tomato",
            cropNameKannada = "ಟೊಮ್ಯಾಟೊ",
            tipTitle = "Blossom Drop Prevention",
            tipTitleKannada = "ಹೂ ಉದುರುವಿಕೆ ತಡೆಗಟ್ಟುವಿಕೆ",
            tipContent = "Spray Boron 0.2% solution during flowering stage. Maintain soil moisture consistently. Avoid high temperature stress above 35°C during flowering.",
            tipContentKannada = "ಹೂಬಿಡುವ ಹಂತದಲ್ಲಿ ಬೋರಾನ್ 0.2% ದ್ರಾವಣ ಸಿಂಪಡಿಸಿ. ಮಣ್ಣಿನ ತೇವಾಂಶವನ್ನು ಸ್ಥಿರವಾಗಿ ಕಾಯ್ದುಕೊಳ್ಳಿ.",
            category = "Tomato",
            season = "All Season",
            imageEmoji = "🌸",
            gradientStart = 0xFF8B1A1A,
            gradientEnd = 0xFFD4574F
        ),
        FarmingTip(
            id = 5,
            cropName = "Coconut",
            cropNameKannada = "ತೆಂಗು",
            tipTitle = "Coconut Water Management",
            tipTitleKannada = "ತೆಂಗು ನೀರಾವರಿ ನಿರ್ವಹಣೆ",
            tipContent = "Irrigate coconut palms every 7-10 days in summer. Apply water in basins around the palm. One adult palm needs 200 liters per week during dry season.",
            tipContentKannada = "ಬೇಸಿಗೆಯಲ್ಲಿ ತೆಂಗಿನ ಮರಗಳಿಗೆ ಪ್ರತಿ 7-10 ದಿನಗಳಿಗೊಮ್ಮೆ ನೀರು ಹಾಕಿ.",
            category = "Coconut",
            season = "Summer",
            imageEmoji = "🥥",
            gradientStart = 0xFF5C3D1E,
            gradientEnd = 0xFF9B7040
        ),
        FarmingTip(
            id = 6,
            cropName = "Coconut",
            cropNameKannada = "ತೆಂಗು",
            tipTitle = "Rhinoceros Beetle Control",
            tipTitleKannada = "ಘೇಂಡಾ ದುಂಬಿ ನಿಯಂತ್ರಣ",
            tipContent = "Hook out grubs from crown. Apply Sevidol 8G at 25g per palm in crown and soil. Use pheromone traps at 1 per acre for monitoring adult beetles.",
            tipContentKannada = "ಕಿರೀಟದಿಂದ ಗ್ರಬ್‌ಗಳನ್ನು ಹೊರತೆಗೆಯಿರಿ. ಪ್ರತಿ ಮರಕ್ಕೆ 25 ಗ್ರಾಂ ಸೆವಿಡಾಲ್ 8G ಹಾಕಿ.",
            category = "Coconut",
            season = "All Season",
            imageEmoji = "🌴",
            gradientStart = 0xFF3D2B1F,
            gradientEnd = 0xFF7D5A3C
        ),
        FarmingTip(
            id = 7,
            cropName = "Onion",
            cropNameKannada = "ಈರುಳ್ಳಿ",
            tipTitle = "Seed Bed Preparation",
            tipTitleKannada = "ಬೀಜ ಹಾಸಿಗೆ ತಯಾರಿ",
            tipContent = "Prepare raised beds of 1.2m width. Add well-decomposed FYM at 5kg per sq.m. Treat seeds with Thiram 2g/kg before sowing to prevent damping-off.",
            tipContentKannada = "1.2 ಮೀ. ಅಗಲದ ಎತ್ತರಿಸಿದ ಸಾಲುಗಳನ್ನು ತಯಾರಿಸಿ. ಪ್ರತಿ ಚ.ಮೀ.ಗೆ 5 ಕೆಜಿ ಕೊಳೆತ FYM ಹಾಕಿ.",
            category = "Onion",
            season = "Rabi",
            imageEmoji = "🧅",
            gradientStart = 0xFF4A1942,
            gradientEnd = 0xFF8B3A7D
        ),
        FarmingTip(
            id = 8,
            cropName = "Onion",
            cropNameKannada = "ಈರುಳ್ಳಿ",
            tipTitle = "Thrips Management",
            tipTitleKannada = "ತ್ರಿಪ್ಸ್ ನಿರ್ವಹಣೆ",
            tipContent = "Monitor crop weekly for thrips. Spray Spinosad 45% SC at 0.3ml/liter or Fipronil 5% SC at 1.5ml/liter. Set up blue sticky traps at 10 per acre.",
            tipContentKannada = "ತ್ರಿಪ್ಸ್‌ಗಾಗಿ ವಾರಕ್ಕೊಮ್ಮೆ ಬೆಳೆ ಮೇಲ್ವಿಚಾರಣೆ ಮಾಡಿ.",
            category = "Onion",
            season = "All Season",
            imageEmoji = "🌿",
            gradientStart = 0xFF3A0A4A,
            gradientEnd = 0xFF7A2A8A
        ),
        FarmingTip(
            id = 9,
            cropName = "Ragi",
            cropNameKannada = "ರಾಗಿ",
            tipTitle = "Blast Disease Management",
            tipTitleKannada = "ಸ್ಫೋಟ ರೋಗ ನಿರ್ವಹಣೆ",
            tipContent = "Use resistant varieties like MR-6 or GPU-45. Spray Tricyclazole 75% WP at 0.6g/liter when symptoms appear. Avoid dense planting and excess nitrogen.",
            tipContentKannada = "MR-6 ಅಥವಾ GPU-45 ನಂತಹ ನಿರೋಧಕ ತಳಿಗಳನ್ನು ಬಳಸಿ. ರೋಗ ಲಕ್ಷಣಗಳು ಕಾಣಿಸಿದಾಗ Tricyclazole 75% WP ಸಿಂಪಡಿಸಿ.",
            category = "Ragi",
            season = "Kharif",
            imageEmoji = "🌾",
            gradientStart = 0xFF2C1810,
            gradientEnd = 0xFF6B3A20
        ),
        FarmingTip(
            id = 10,
            cropName = "Ragi",
            cropNameKannada = "ರಾಗಿ",
            tipTitle = "Intercropping Benefits",
            tipTitleKannada = "ಮಿಶ್ರ ಬೆಳೆ ಪ್ರಯೋಜನಗಳು",
            tipContent = "Intercrop Ragi with Cowpea (4:2 row ratio) to improve soil fertility. Cowpea fixes nitrogen naturally reducing fertilizer cost by 25%. Harvest cowpea first.",
            tipContentKannada = "ಮಣ್ಣಿನ ಫಲವತ್ತತೆ ಸುಧಾರಿಸಲು ರಾಗಿಯೊಂದಿಗೆ ಅಲಸಂದೆ ಬೆಳೆಯಿರಿ (4:2 ಸಾಲು ಅನುಪಾತ).",
            category = "Ragi",
            season = "Kharif",
            imageEmoji = "🌱",
            gradientStart = 0xFF1A1005,
            gradientEnd = 0xFF5C3515
        )
    )

    fun getMockDiseases(): List<CropDiseaseItem> = listOf(
        CropDiseaseItem(
            name = "Leaf Blast",
            nameKannada = "ಎಲೆ ಸ್ಫೋಟ",
            cause = "Fungal infection by Magnaporthe oryzae",
            causeKannada = "Magnaporthe oryzae ಶಿಲೀಂಧ್ರ ಸೋಂಕು",
            prevention = "Use certified disease-free seeds. Maintain proper spacing. Avoid excess nitrogen.",
            preventionKannada = "ರೋಗಮುಕ್ತ ಬೀಜಗಳನ್ನು ಬಳಸಿ. ಸರಿಯಾದ ಅಂತರ ಕಾಯ್ದುಕೊಳ್ಳಿ.",
            pesticide = "Tricyclazole 75% WP @ 0.6g/liter",
            pesticideKannada = "Tricyclazole 75% WP @ 0.6g/ಲೀಟರ್",
            severity = "HIGH",
            emoji = "🍃"
        ),
        CropDiseaseItem(
            name = "Early Blight",
            nameKannada = "ಆರಂಭಿಕ ಕಾಂತಿ",
            cause = "Alternaria solani fungus",
            causeKannada = "Alternaria solani ಶಿಲೀಂಧ್ರ",
            prevention = "Remove infected leaves. Improve air circulation. Avoid overhead irrigation.",
            preventionKannada = "ಸೋಂಕಿತ ಎಲೆಗಳನ್ನು ತೆಗೆಯಿರಿ. ಗಾಳಿ ಚಲನೆ ಸುಧಾರಿಸಿ.",
            pesticide = "Mancozeb 75% WP @ 2.5g/liter",
            pesticideKannada = "Mancozeb 75% WP @ 2.5g/ಲೀಟರ್",
            severity = "MEDIUM",
            emoji = "🍅"
        ),
        CropDiseaseItem(
            name = "Stem Rot",
            nameKannada = "ಕಾಂಡ ಕೊಳೆತ",
            cause = "Sclerotium rolfsii fungal pathogen",
            causeKannada = "Sclerotium rolfsii ಶಿಲೀಂಧ್ರ ರೋಗಕಾರಕ",
            prevention = "Avoid waterlogging. Apply Trichoderma to soil. Use raised beds.",
            preventionKannada = "ನೀರು ನಿಲ್ಲದಂತೆ ನೋಡಿಕೊಳ್ಳಿ. ಮಣ್ಣಿಗೆ Trichoderma ಹಾಕಿ.",
            pesticide = "Carbendazim 50% WP @ 1g/liter",
            pesticideKannada = "Carbendazim 50% WP @ 1g/ಲೀಟರ್",
            severity = "HIGH",
            emoji = "🌿"
        )
    )
}

data class CropDiseaseItem(
    val name: String,
    val nameKannada: String,
    val cause: String,
    val causeKannada: String,
    val prevention: String,
    val preventionKannada: String,
    val pesticide: String,
    val pesticideKannada: String,
    val severity: String,
    val emoji: String
)