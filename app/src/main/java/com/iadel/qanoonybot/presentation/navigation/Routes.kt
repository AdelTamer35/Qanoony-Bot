package com.iadel.qanoonybot.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes {
    @Serializable
    data object Chat : Routes()
    
    @Serializable
    data class ResourceDetails(val resourceId: String) : Routes()
}
