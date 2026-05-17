package com.karunadakala.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Artisan(
    val id: String,
    val name: String,
    val artForm: String,
    val type: String,           // "WORKSHOP" | "PERFORMANCE" | "ARTISAN" | "SHOP"
    val latitude: Double,
    val longitude: Double,
    val district: String,
    val address: String,
    val phone: String,
    val description: String,
    val photoUrl: String,
    val emoji: String = "👤",
    val rating: Float,
    val productsAvailable: Boolean,
    val workshopSchedule: String,   // e.g. "Every Saturday 10AM–1PM"
    val experience: String,          // e.g. "25 years"
    val latPercent: Int = 0,
    val lngPercent: Int = 0
) : Parcelable
