package com.example.spaceapps.data.remote

data class RocketDto(
    val id: String,
    val name: String,
    val active: Boolean,
    val description: String,
    val country: String,
    val first_flight: String,
    val success_rate_pct: Int,
    val cost_per_launch: Int,
    val stages: Int,
    val flickr_images: List<String>,
    val wikipedia: String?
)
