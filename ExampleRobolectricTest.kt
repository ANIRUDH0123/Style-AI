package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_recommendations")
data class SavedRecommendation(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val faceShape: String,
    val hairTexture: String,
    val hairDensity: String,
    val hairlineCharacteristics: String,
    val stylesToAvoid: String, // Comma-separated or JSON string
    val overallMaintenance: String,
    val generalStylingTips: String,
    val recommendedStylesJson: String, // JSON string of List<HaircutOption>
    
    // User Preferences
    val gender: String,
    val hairType: String,
    val hairLength: String,
    val lifestyle: String,
    val preferredStyle: String,
    
    val imagePath: String? = null, // URI of selected image
    val timestamp: Long = System.currentTimeMillis()
)
