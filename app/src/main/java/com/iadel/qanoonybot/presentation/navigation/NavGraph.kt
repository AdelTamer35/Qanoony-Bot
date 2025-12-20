package com.iadel.qanoonybot.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.iadel.qanoonybot.presentation.screen.chat.ChatScreen
import com.iadel.qanoonybot.presentation.screen.rescourceDetails.ResourceDetailsPlaceholder

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Chat
    ) {

        composable<Routes.Chat> {
            ChatScreen(
                onNavigateToResourceDetails = { resourceId ->
                    navController.navigate(Routes.ResourceDetails(resourceId = resourceId))
                }
            )
        }

        composable<Routes.ResourceDetails> { backStackEntry ->
            val args = backStackEntry.toRoute<Routes.ResourceDetails>()

            ResourceDetailsPlaceholder(
                resourceId = args.resourceId,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}