package com.example.hostmanagemessage

object AppDestinations {
    // Route for the screen where hosts manage (create/edit) a rental listing
    const val MANAGE_LISTING_ROUTE = "manage_listing"

    // Route for the screen that shows the result of the submission
    const val SUBMISSION_OUTPUT_ROUTE = "submission_output"

    // Argument name for the message passed to the output screen
    const val SUBMISSION_OUTPUT_MESSAGE_ARG = "submissionMessage"

    // The full route for the submission output screen, including the argument placeholder
    const val SUBMISSION_OUTPUT_ROUTE_WITH_ARG = "$SUBMISSION_OUTPUT_ROUTE/{$SUBMISSION_OUTPUT_MESSAGE_ARG}"

    // Route for the screen where hosts can view all their current listings
    const val VIEW_MY_LISTINGS_ROUTE = "view_my_listings"

    // Route for the screen that shows the detail of a listing
    const val LISTING_DETAIL_ROUTE = "listing_detail"

    // Argument name for the listing ID passed to the detail screen
    const val LISTING_ID_ARG = "listingId"

    const val EDIT_LISTING_ROUTE = "edit_listing"

    const val EDIT_LISTING_ROUTE_WITH_ARG = "$EDIT_LISTING_ROUTE/{$LISTING_ID_ARG}"

    // The full route for the listing detail screen, including the argument placeholder
    const val LISTING_DETAIL_ROUTE_WITH_ARG = "$LISTING_DETAIL_ROUTE/{$LISTING_ID_ARG}"
}