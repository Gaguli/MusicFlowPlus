package com.example.musicflowplus.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.musicflowplus.presentation.player.PlayerManager
import com.example.musicflowplus.presentation.screens.PremiumSettingsScreen
import com.example.musicflowplus.presentation.screens.favorites.PremiumFavoritesScreen
import com.example.musicflowplus.presentation.screens.history.PremiumHistoryScreen
import com.example.musicflowplus.presentation.screens.home.PremiumHomeScreen
import com.example.musicflowplus.presentation.screens.online.PremiumOnlineScreen
import com.example.musicflowplus.presentation.screens.player.CyberpunkPlayerScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    onOpenDrawer: () -> Unit
) {

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {

        // Главный экран
        composable(Screen.Home.route) {

            PremiumHomeScreen(
                onOpenDrawer = onOpenDrawer,
                onOnlineClick = { navController.navigate(Screen.Online.route) },
                onTrackClick = { track ->

                    PlayerManager.play(track)

                    navController.navigate(
                        Screen.Player.route
                    )
                }
            )
        }

        // Музыкальный плеер
        composable(Screen.Player.route) {

            CyberpunkPlayerScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // Избранное
        composable(Screen.Favorites.route) {

            PremiumFavoritesScreen(
                onOpenDrawer = onOpenDrawer,
                onTrackClick = { navController.navigate(Screen.Player.route) }
            )
        }

        // Онлайн-музыка
        composable(Screen.Online.route) {

            PremiumOnlineScreen(
                onOpenDrawer = onOpenDrawer,
                onTrackClick = { navController.navigate(Screen.Player.route) }
            )
        }

        // История прослушиваний
        composable(Screen.History.route) {

            PremiumHistoryScreen(
                onOpenDrawer = onOpenDrawer,
                onTrackClick = { navController.navigate(Screen.Player.route) }
            )
        }

        // Настройки
        composable(Screen.Settings.route) {

            PremiumSettingsScreen(
                onOpenDrawer = onOpenDrawer
            )
        }
    }
}