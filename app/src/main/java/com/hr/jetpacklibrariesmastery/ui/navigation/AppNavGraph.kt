package com.hr.jetpacklibrariesmastery.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.hr.jetpacklibrariesmastery.ui.screens.home.HomeScreen
import com.hr.jetpacklibrariesmastery.ui.screens.worker.WorkerScreen

object Routes {
    const val HOME = "home"
    const val WORKER = "worker"
}

@Composable
fun AppNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {

        composable(Routes.HOME) {
            HomeScreen(
                onNavigateToWorker = {
                    navController.navigate(Routes.WORKER)
                }
            )
        }

        composable(Routes.WORKER) {
            WorkerScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
