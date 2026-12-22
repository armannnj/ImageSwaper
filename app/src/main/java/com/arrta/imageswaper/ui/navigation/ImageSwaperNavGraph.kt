package com.arrta.imageswaper.ui.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.arrta.imageswaper.data.repository.PhotoCleanRepository
import com.arrta.imageswaper.ui.about.AboutScreen
import com.arrta.imageswaper.ui.home.HomeScreen
import com.arrta.imageswaper.ui.home.HomeViewModel
import com.arrta.imageswaper.ui.i18n.AppLanguage
import com.arrta.imageswaper.ui.review.ReviewDeletionScreen
import com.arrta.imageswaper.ui.review.ReviewDeletionViewModel
import com.arrta.imageswaper.ui.swipe.SwipeScreen
import com.arrta.imageswaper.ui.swipe.SwipeViewModel
import com.arrta.imageswaper.ui.theme.ObsidianBackground

private object Routes {
    const val HOME = "home"
    const val SWIPE = "swipe/{sessionId}"
    const val REVIEW = "review_queue"
    const val ABOUT = "about"

    fun swipeRoute(sessionId: Long): String = "swipe/$sessionId"
}

@Composable
fun ImageSwaperNavGraph(
    repository: PhotoCleanRepository,
    selectedLanguage: AppLanguage,
    onLanguageSelected: (AppLanguage) -> Unit
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBackground),
        enterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Start,
                animationSpec = tween(260)
            ) + fadeIn(animationSpec = tween(220))
        },
        exitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Start,
                animationSpec = tween(260)
            ) + fadeOut(animationSpec = tween(180))
        },
        popEnterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.End,
                animationSpec = tween(260)
            ) + fadeIn(animationSpec = tween(220))
        },
        popExitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.End,
                animationSpec = tween(260)
            ) + fadeOut(animationSpec = tween(180))
        }
    ) {
        composable(route = Routes.HOME) {
            val homeViewModel: HomeViewModel = viewModel(
                factory = HomeViewModel.factory(repository)
            )
            HomeScreen(
                viewModel = homeViewModel,
                selectedLanguage = selectedLanguage,
                onLanguageSelected = onLanguageSelected,
                onNavigateToSwipe = { sessionId ->
                    navController.navigate(Routes.swipeRoute(sessionId)) {
                        launchSingleTop = true
                    }
                },
                onNavigateToReviewQueue = {
                    navController.navigate(Routes.REVIEW) {
                        launchSingleTop = true
                    }
                },
                onNavigateToAbout = {
                    navController.navigate(Routes.ABOUT) {
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(
            route = Routes.SWIPE,
            arguments = listOf(
                navArgument("sessionId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val sessionId = backStackEntry.arguments?.getLong("sessionId") ?: return@composable
            val swipeViewModel: SwipeViewModel = viewModel(
                key = "swipe_$sessionId",
                factory = SwipeViewModel.factory(sessionId, repository)
            )
            SwipeScreen(
                viewModel = swipeViewModel,
                onNavigateHome = {
                    navController.popBackStack(Routes.HOME, inclusive = false)
                },
                onNavigateToReviewQueue = {
                    navController.navigate(Routes.REVIEW) {
                        popUpTo(Routes.HOME) { inclusive = false }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(route = Routes.REVIEW) {
            val reviewViewModel: ReviewDeletionViewModel = viewModel(
                factory = ReviewDeletionViewModel.factory(repository)
            )
            ReviewDeletionScreen(
                viewModel = reviewViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(route = Routes.ABOUT) {
            AboutScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
