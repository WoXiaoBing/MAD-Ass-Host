package com.example.hostmanagemessage

import java.util.UUID

data class RentalListingItem(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val location: String,
    val pricePerNight: String,
    val description: String,
    val imageUrl: String? = null // URL for the main image, can be null
)
