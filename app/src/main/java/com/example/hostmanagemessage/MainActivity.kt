package com.example.hostmanagemessage

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.hostmanagemessage.ui.theme.HostManagemessageTheme
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HostManagemessageTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigator()
                }
            }
        }
    }
}

@Composable
fun AppNavigator() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppDestinations.MANAGE_LISTING_ROUTE
    ) {
        composable(AppDestinations.MANAGE_LISTING_ROUTE) {
            val manageListingViewModel: ManageRentalListingViewModel = viewModel()
            ManageRentalListingScreen(
                viewModel = manageListingViewModel,
                onListingSubmitted = { message ->
                    val encodedMessage = Uri.encode(message)
                    navController.navigate("${AppDestinations.SUBMISSION_OUTPUT_ROUTE}/$encodedMessage") {
                        popUpTo(AppDestinations.MANAGE_LISTING_ROUTE) { inclusive = false }
                    }
                },
                onNavigateToViewListings = {
                    navController.navigate(AppDestinations.VIEW_MY_LISTINGS_ROUTE)
                }
            )
        }

        composable(
            route = AppDestinations.SUBMISSION_OUTPUT_ROUTE_WITH_ARG,
            arguments = listOf(navArgument(AppDestinations.SUBMISSION_OUTPUT_MESSAGE_ARG) {
                type = NavType.StringType
                nullable = true
            })
        ) { backStackEntry ->
            val message =
                backStackEntry.arguments?.getString(AppDestinations.SUBMISSION_OUTPUT_MESSAGE_ARG)
                    ?: "Your listing has been submitted successfully!"
            ListingSubmissionOutputScreen(
                submissionMessage = message,
                onNavigateBackToListingForm = {
                    navController.navigate(AppDestinations.MANAGE_LISTING_ROUTE) {
                        popUpTo(AppDestinations.SUBMISSION_OUTPUT_ROUTE_WITH_ARG) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onNavigateToViewListings = {
                    navController.navigate(AppDestinations.VIEW_MY_LISTINGS_ROUTE) {
                        popUpTo(AppDestinations.SUBMISSION_OUTPUT_ROUTE_WITH_ARG) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(AppDestinations.VIEW_MY_LISTINGS_ROUTE) {
            val viewListingsViewModel: ViewMyListingsViewModel = viewModel()
            ViewMyListingsScreen(
                viewModel = viewListingsViewModel,
                onNavigateBack = {
                    navController.navigateUp()
                },
                onNavigateToCreateListing = {
                    navController.navigate(AppDestinations.MANAGE_LISTING_ROUTE) {
                        launchSingleTop = true
                    }
                },
                onListingClick = { listingId ->
                    println("Clicked listing ID: $listingId")
                    // TODO: Navigate to listing detail screen when implemented
                    // navController.navigate("${AppDestinations.LISTING_DETAIL_ROUTE}/$listingId")
                },
                onEditListing = { listingId ->
                    navController.navigate("${AppDestinations.EDIT_LISTING_ROUTE}/$listingId")
                }
            )
        }

        composable(
            route = AppDestinations.EDIT_LISTING_ROUTE_WITH_ARG,
            arguments = listOf(navArgument(AppDestinations.LISTING_ID_ARG) {
                type = NavType.StringType
            })
        ) { backStackEntry ->
            val listingId = backStackEntry.arguments?.getString(AppDestinations.LISTING_ID_ARG)
            val manageListingViewModel: ManageRentalListingViewModel = viewModel()
            if (listingId != null) {
                ManageRentalListingScreen(
                    viewModel = manageListingViewModel,
                    listingId = listingId,
                    onListingSubmitted = { message ->
                        val encodedMessage = Uri.encode(message)
                        navController.navigate("${AppDestinations.SUBMISSION_OUTPUT_ROUTE}/$encodedMessage") {
                            popUpTo(AppDestinations.EDIT_LISTING_ROUTE_WITH_ARG) { inclusive = true }
                        }
                    },
                    onNavigateToViewListings = {
                        navController.navigate(AppDestinations.VIEW_MY_LISTINGS_ROUTE) {
                            popUpTo(AppDestinations.EDIT_LISTING_ROUTE_WITH_ARG) { inclusive = true }
                        }
                    },
                    onNavigateBack = {
                        navController.navigateUp()
                    }
                )
            } else {
                Text("Error: Listing ID not found for editing.")
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ManageRentalListingContentPreview() {
HostManagemessageTheme {
    ViewMyListingsScreen(
        onNavigateBack = {},
        onNavigateToCreateListing = {},
        onListingClick = {},
        onEditListing = {}
        )
    }
}