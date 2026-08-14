package com.example.data.model

import androidx.compose.ui.graphics.vector.ImageVector

data class ServiceItem(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val descriptionBn: String,
    val priceRateBn: String,
    val startingPrice: Double,
    val category: ServiceCategory,
    val iconName: String,
    val highlightBadge: String? = null,
    val keyFeatures: List<String> = emptyList(),
    val requiredDocuments: List<String> = emptyList()
)

enum class ServiceCategory(val titleBn: String, val titleEn: String) {
    PRINT_PHOTO("প্রিন্ট ও ফটো", "Print & Photo"),
    CARD_SERVICES("আধার ও প্যান কার্ড", "Aadhaar & PAN"),
    ONLINE_FORMS("অনলাইন ফর্ম ও চাকরি", "Online Form & Jobs"),
    BANKING_UTILITY("ব্যাংকিং ও বিল পেমেন্ট", "Banking & Utility")
}
