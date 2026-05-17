package com.karunadakala.model

data class ArtForm(
    val id: String,
    val name: String,
    val emoji: String,
    val category: String,       // "performance", "craft", "dance", "music"
    val region: String,
    val shortDesc: String,
    val fullDesc: String,
    val history: String,
    val videoTitle: String,
    val hasGiTag: Boolean
)

data class Event(
    val id: Int,
    val emoji: String,
    val name: String,
    val venue: String,
    val date: String,
    val time: String,
    val type: String,           // "performance", "workshop"
    val isFree: Boolean,
    val price: String,
    val desc: String,
    val imageUrl: String
)
