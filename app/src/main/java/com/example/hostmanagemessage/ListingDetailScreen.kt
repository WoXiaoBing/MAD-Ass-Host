package com.example.hostmanagemessage // Or your package name

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@Composable
fun ListingDetailScreen(navController: NavController, listingId: String?) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (listingId != null) {
            Text("Details for Listing ID: $listingId")
        } else {
            Text("Listing ID not provided.")
        }
    }
}
