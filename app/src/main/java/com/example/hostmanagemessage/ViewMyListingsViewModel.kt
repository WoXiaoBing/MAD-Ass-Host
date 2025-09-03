package com.example.hostmanagemessage

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class ViewMyListingsViewModel : ViewModel() {
    val listings: StateFlow<List<RentalListingItem>> = ListingRepository.listings
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000), // Keep collecting for 5s after last subscriber
            initialValue = emptyList() // Initial value before the flow from repo emits
        )

    fun refreshListings() {
        println("ViewMyListingsViewModel: Refresh triggered (no-op for in-memory repo)")
    }

    fun deleteListing(listingId: String) {
        try {
            ListingRepository.removeListing(listingId)
            println("ViewMyListingsViewModel: Deleted listing with ID: $listingId")
        } catch (e: Exception) {
            println("ViewMyListingsViewModel: Failed to delete listing with ID: $listingId, error: ${e.message}")
        }
    }

}
