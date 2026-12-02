package com.example.pawbuds.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pawbuds.ui.features.auth.LoginScreen
import com.example.pawbuds.ui.features.auth.RegisterScreen
import com.example.pawbuds.ui.features.chat.detail.ChatDetailScreen
import com.example.pawbuds.ui.features.chat.list.ChatListScreen
import com.example.pawbuds.ui.features.profile.perro.DogViewModel
import com.example.pawbuds.ui.features.profile.InfoPerroScreen
import com.example.pawbuds.ui.features.profile.ProfileScreen
import com.example.pawbuds.ui.features.profile.ProfileViewModel
import com.example.pawbuds.ui.features.swipe.SwipeScreen

@Composable
fun NavGraph(
    startDestination: String = Screen.Login.route
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = startDestination,
        Modifier.fillMaxSize()
    ) {
        // Pantalla de Login
        composable(route = Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Swipe.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }

        //Pantalla register
        composable(route = Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Screen.Swipe.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route)
                }
            )
        }

        // Pantalla Swipe
        composable(route = Screen.Swipe.route) {
            SwipeScreen(
                onNavigateToChatList = { navController.navigate(Screen.ChatList.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) }
            )
        }

        // Pantalla de Chats
        composable(route = Screen.ChatList.route) {
            ChatListScreen(
                onNavigateToChatDetail = { matchId ->
                    navController.navigate("chat_detail/$matchId")
                },
                onNavigateToSwipe = {
                    navController.navigate(Screen.Swipe.route) {
                        launchSingleTop = true
                    }
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route) {
                        launchSingleTop = true
                    }
                }
            )
        }

        // Chat individual
        composable(
            route = "chat_detail/{matchId}",
            arguments = listOf(
                navArgument("matchId") { type = NavType.StringType }
            )
        ) {
            ChatDetailScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = "info_perro?dogId={dogId}",
            arguments = listOf(
                navArgument("dogId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) {
            val dogViewModel: DogViewModel = hiltViewModel()
            InfoPerroScreen(
                viewModel = dogViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }

        // Pantalla de perfil
        composable(route = Screen.Profile.route) {
            val profileViewModel: ProfileViewModel = hiltViewModel()
            ProfileScreen(
                navController = navController,
                viewModel = profileViewModel,
                onNavigateToInfoPerro = { dogId ->
                    if (dogId != null) {
                        navController.navigate("info_perro?dogId=$dogId")
                    } else {
                        navController.navigate("info_perro")
                    }
                },
                onNavigateToSwipe = {navController.navigate(Screen.Swipe.route)},
                onNavigateToChatList = {navController.navigate(Screen.ChatList.route)
                }
            )
        }
    }
}


//provisional
@Composable fun ChatListScreen(onChatClick: (String) -> Unit, onNavigateToSwipe: () -> Unit) { /* ... */ }
@Composable fun ChatDetailScreen(chatId: String, onBackClick: () -> Unit) { /* ... */ }