package com.example.hostmanagemessage

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object ListingRepository {
    private val _listings = MutableStateFlow<List<RentalListingItem>>(emptyList())
    val listings: StateFlow<List<RentalListingItem>> = _listings.asStateFlow()

    fun addListing(listing: RentalListingItem) {
        val currentListings = _listings.value.toMutableList()
        currentListings.add(listing)
        _listings.value = currentListings
        println("ListingRepository: Added listing '${listing.title}'. Total listings: ${currentListings.size}")
    }

    fun removeListing(listingId: String) {
        val currentListings = _listings.value.toMutableList()
        val removed = currentListings.removeAll { it.id == listingId }
        if (removed) {
            _listings.value = currentListings
            println("ListingRepository: Removed listing with ID '$listingId'")
        }
    }

    fun updateListing(updatedListing: RentalListingItem) {
        val currentListings = _listings.value.toMutableList()
        val index = currentListings.indexOfFirst { it.id == updatedListing.id }
        if (index != -1) {
            currentListings[index] = updatedListing
            _listings.value = currentListings
            println("ListingRepository: Updated listing '${updatedListing.title}'")
        }
    }

    fun getListingById(listingId: String): RentalListingItem? {
        return _listings.value.find { it.id == listingId }
    }

    fun clearAllListings() {
        _listings.value = emptyList()
        println("ListingRepository: Cleared all listings")
    }

    // Optional: Add some sample data for testing
    fun addSampleData() {
        val sampleListings = listOf(
            RentalListingItem(
                title = "Cozy Downtown Apartment",
                location = "Kuala Lumpur, Malaysia",
                pricePerNight = "150.00",
                description = "Beautiful apartment in the heart of the city with amazing views.",
                imageUrl = null
            ),
            RentalListingItem(
                title = "Beach Villa Paradise",
                location = "Langkawi, Malaysia",
                pricePerNight = "300.00",
                description = "Stunning villa right on the beach with private pool.",
                imageUrl = null
            )
        )

        _listings.value = sampleListings
        println("ListingRepository: Added ${sampleListings.size} sample listings")
    }
}