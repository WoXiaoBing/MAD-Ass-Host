package com.example.hostmanagemessage

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ManageListingUiState(
    val title: String = "",
    val location: String = "",
    val pricePerNight: String = "",
    val description: String = "",
    val isFormValid: Boolean = false,
    val isEditMode: Boolean = false,
    val editingListingId: String? = null
)

class ManageRentalListingViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ManageListingUiState())
    val uiState: StateFlow<ManageListingUiState> = _uiState.asStateFlow()

    private fun validateForm() {
        val state = _uiState.value
        val isValid = state.title.isNotBlank() &&
                state.location.isNotBlank() &&
                state.pricePerNight.isNotBlank() &&
                state.description.isNotBlank() &&
                state.pricePerNight.toDoubleOrNull() != null
        _uiState.update { it.copy(isFormValid = isValid) }
    }

    fun loadListingForEdit(listingId: String) {
        val listing = ListingRepository.getListingById(listingId)
        if (listing != null) {
            _uiState.value = ManageListingUiState(
                title = listing.title,
                location = listing.location,
                pricePerNight = listing.pricePerNight,
                description = listing.description,
                isEditMode = true,
                editingListingId = listingId,
                isFormValid = true // Existing listing should already be valid
            )
        } else {
            // Handle case where listing is not found
            _uiState.value = ManageListingUiState(
                isEditMode = false,
                editingListingId = null,
                isFormValid = false
            )
            println("Listing with ID $listingId not found.")
        }
    }

    fun resetForNewListing() {
        _uiState.value = ManageListingUiState()
    }

    fun updateTitle(newTitle: String) {
        _uiState.update { it.copy(title = newTitle) }
        validateForm()
    }

    fun updateLocation(newLocation: String) {
        _uiState.update { it.copy(location = newLocation) }
        validateForm()
    }

    fun updatePrice(newPrice: String) {
        // Allow only numbers and a single decimal point
        if (newPrice.matches(Regex("^\\d*\\.?\\d*$"))) {
            _uiState.update { it.copy(pricePerNight = newPrice) }
            validateForm()
        }
    }

    fun updateDescription(newDescription: String) {
        _uiState.update { it.copy(description = newDescription) }
        validateForm()
    }

    fun submitListing() {
        if (!_uiState.value.isFormValid) {
            println("Attempted to submit an invalid form.")
            return
        }

        val state = _uiState.value

        if (state.isEditMode && state.editingListingId != null) {
            // Update existing listing
            val updatedListing = RentalListingItem(
                id = state.editingListingId,
                title = state.title,
                location = state.location,
                pricePerNight = state.pricePerNight,
                description = state.description,
                imageUrl = null
            )
            ListingRepository.updateListing(updatedListing)
        } else {
            // Create new listing
            val newListing = RentalListingItem(
                title = state.title,
                location = state.location,
                pricePerNight = state.pricePerNight,
                description = state.description,
                imageUrl = null
            )
            ListingRepository.addListing(newListing)
        }

        // Reset the form after submission
        _uiState.value = ManageListingUiState()
    }
}