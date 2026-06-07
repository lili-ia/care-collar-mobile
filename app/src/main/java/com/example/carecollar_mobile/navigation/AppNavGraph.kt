package com.example.carecollar_mobile.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.carecollar_mobile.presentation.auth.LoginScreen
import com.example.carecollar_mobile.presentation.auth.RegisterScreen
import com.example.carecollar_mobile.presentation.collar.CollarScreen
import com.example.carecollar_mobile.presentation.health.HealthDashboardScreen
import com.example.carecollar_mobile.presentation.home.HomeScreen
import com.example.carecollar_mobile.presentation.map.MapScreen
import com.example.carecollar_mobile.presentation.pet.AddEditPetScreen
import com.example.carecollar_mobile.presentation.pet.PetDetailScreen
import com.example.carecollar_mobile.presentation.splash.SplashScreen
import com.example.carecollar_mobile.presentation.threshold.ThresholdScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.SPLASH,
    ) {
        composable(NavRoutes.SPLASH) {
            SplashScreen(
                onNavigateToHome = {
                    navController.navigate(NavRoutes.HOME) {
                        popUpTo(NavRoutes.SPLASH) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(NavRoutes.LOGIN) {
                        popUpTo(NavRoutes.SPLASH) { inclusive = true }
                    }
                },
            )
        }

        composable(NavRoutes.LOGIN) {
            LoginScreen(
                onNavigateToHome = {
                    navController.navigate(NavRoutes.HOME) {
                        popUpTo(NavRoutes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToRegister = { navController.navigate(NavRoutes.REGISTER) },
            )
        }

        composable(NavRoutes.REGISTER) {
            RegisterScreen(
                onNavigateToHome = {
                    navController.navigate(NavRoutes.HOME) {
                        popUpTo(NavRoutes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToLogin = { navController.popBackStack() },
            )
        }

        composable(NavRoutes.HOME) {
            HomeScreen(
                onLogout = {
                    navController.navigate(NavRoutes.LOGIN) {
                        popUpTo(NavRoutes.HOME) { inclusive = true }
                    }
                },
                onNavigateToPetDetail = { petId ->
                    navController.navigate(NavRoutes.petDetail(petId))
                },
                onNavigateToAddPet = {
                    navController.navigate(NavRoutes.ADD_PET)
                },
            )
        }

        composable(NavRoutes.PET_DETAIL) { backStackEntry ->
            val petId = backStackEntry.arguments?.getString("petId") ?: return@composable
            PetDetailScreen(
                petId = petId,
                onBack = { navController.popBackStack() },
                onEdit = { id -> navController.navigate(NavRoutes.editPet(id)) },
                onCollars = { id -> navController.navigate(NavRoutes.collars(id)) },
                onThresholds = { id -> navController.navigate(NavRoutes.thresholds(id)) },
                onHealth = { collarId -> navController.navigate(NavRoutes.health(collarId)) },
                onMap = { collarId -> navController.navigate(NavRoutes.map(collarId)) },
            )
        }

        composable(NavRoutes.ADD_PET) {
            AddEditPetScreen(
                petId = null,
                onBack = { navController.popBackStack() },
                onSuccess = { navController.popBackStack() },
            )
        }

        composable(NavRoutes.EDIT_PET) { backStackEntry ->
            val petId = backStackEntry.arguments?.getString("petId") ?: return@composable
            AddEditPetScreen(
                petId = petId,
                onBack = { navController.popBackStack() },
                onSuccess = { navController.popBackStack() },
            )
        }

        composable(NavRoutes.COLLARS) { backStackEntry ->
            val petId = backStackEntry.arguments?.getString("petId") ?: return@composable
            CollarScreen(
                petId = petId,
                onBack = { navController.popBackStack() },
            )
        }

        composable(NavRoutes.THRESHOLDS) { backStackEntry ->
            val petId = backStackEntry.arguments?.getString("petId") ?: return@composable
            ThresholdScreen(
                petId = petId,
                onBack = { navController.popBackStack() },
            )
        }

        composable(NavRoutes.HEALTH) { backStackEntry ->
            val collarId = backStackEntry.arguments?.getString("collarId") ?: return@composable
            HealthDashboardScreen(
                collarId = collarId,
                onBack = { navController.popBackStack() },
            )
        }

        composable(NavRoutes.MAP) { backStackEntry ->
            val collarId = backStackEntry.arguments?.getString("collarId") ?: return@composable
            MapScreen(
                collarId = collarId,
                onBack = { navController.popBackStack() },
            )
        }
    }
}
