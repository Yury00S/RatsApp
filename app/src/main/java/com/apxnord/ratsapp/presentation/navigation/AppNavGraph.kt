package com.apxnord.ratsapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.apxnord.ratsapp.presentation.add.AddRatScreen
import com.apxnord.ratsapp.presentation.add.AddRatViewModel
import com.apxnord.ratsapp.presentation.edit.EditRatScreen
import com.apxnord.ratsapp.presentation.edit.EditRatViewModel
import com.apxnord.ratsapp.presentation.main.MainScreenContent
import com.apxnord.ratsapp.presentation.main.MainViewModel
import com.apxnord.ratsapp.presentation.treatment.TreatmentScreen
import com.apxnord.ratsapp.presentation.weight.WeightHistoryScreen

object Destinations {
    const val DASHBOARD = "dashboard"
    const val ADD_RAT = "add_rat"
    const val EDIT_RAT = "edit_rat/{ratId}"
    const val WEIGHT_HISTORY = "weight_history/{ratId}/{ratName}"

    const val TREATMENT = "treatment/{ratId}/{petWeight}"

    fun editRatRoute(ratId: Int) = "edit_rat/$ratId"
    fun weightHistoryRoute(ratId: Int, ratName: String) =
        "weight_history/$ratId/${java.net.URLEncoder.encode(ratName, "UTF-8")}"
    fun treatmentRoute(ratId: Int, petWeight: Float) =
        "treatment/$ratId/$petWeight"
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Destinations.DASHBOARD
    ) {
        // ✅ Создаём лямбды с навигацией ЗДЕСЬ, где navController виден
        val onAddClick = { navController.navigate(Destinations.ADD_RAT) }
        val onEditClick = { ratId: Int -> navController.navigate(Destinations.editRatRoute(ratId)) }
        val onDeleteClick = { ratId: Int ->
            // Удаление обрабатывается в ViewModel через callback
        }
        // ✅ Новый параметр: навигация на историю веса
        val onWeightClick = { ratId: Int ->
            // ⚠️ "Имя" — заглушка, ниже покажу, как получить реальное имя
            navController.navigate(Destinations.weightHistoryRoute(ratId, "Rat"))
        }
        val onTreatmentClick = { ratId: Int, petWeight: Float ->
            navController.navigate(Destinations.treatmentRoute(ratId, petWeight))
        }

        dashboardScreen(
            onAddClick = onAddClick,
            onEditClick = onEditClick,
            onDeleteClick = onDeleteClick,
            onWeightClick = onWeightClick,
            onTreatmentClick = onTreatmentClick
        )

        addRatScreen(
            onBackClick = { navController.popBackStack() },
            onSaveSuccess = { navController.popBackStack() }
        )

        editRatScreen(
            onBackClick = { navController.popBackStack() },
            onSaveSuccess = { navController.popBackStack() },
            onDeleteSuccess = { navController.popBackStack() }
        )

        // Экран истории веса
        composable(
            route = Destinations.WEIGHT_HISTORY,
            arguments = listOf(
                navArgument("ratId") { type = NavType.IntType },
                navArgument("ratName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val ratId = backStackEntry.arguments?.getInt("ratId") ?: return@composable
            val ratName = backStackEntry.arguments?.getString("ratName") ?: return@composable

            WeightHistoryScreen(
                ratId = ratId,
                ratName = ratName,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(
            route = Destinations.TREATMENT,
            arguments = listOf(
                navArgument("ratId") { type = NavType.IntType },
                navArgument("petWeight") { type = NavType.FloatType }
            )
        ) { backStackEntry ->
            val ratId = backStackEntry.arguments?.getInt("ratId") ?: return@composable
            val petWeight = backStackEntry.arguments?.getFloat("petWeight") ?: return@composable

            TreatmentScreen(
                ratId = ratId,
                petWeight = petWeight,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

// ✅ dashboardScreen — extension на NavGraphBuilder, НЕ @Composable
private fun NavGraphBuilder.dashboardScreen(
    onAddClick: () -> Unit,
    onEditClick: (Int) -> Unit,
    onDeleteClick: (Int) -> Unit,
    onWeightClick: (Int) -> Unit,  // ✅ Новый параметр
    onTreatmentClick: (Int, Float) -> Unit
) {
    composable(route = Destinations.DASHBOARD) {
        val viewModel: MainViewModel = hiltViewModel()
        val state by viewModel.uiState.collectAsState()

        MainScreenContent(
            state = state,
            onAddClick = onAddClick,
            onEditClick = onEditClick,
            onDeleteClick = { ratId -> viewModel.deleteRat(ratId) },
            onWeightClick = onWeightClick,  // ✅ Передаём лямбду дальше
            onTreatmentClick = onTreatmentClick
        )
    }
}

private fun NavGraphBuilder.addRatScreen(
    onBackClick: () -> Unit,
    onSaveSuccess: () -> Unit
) {
    composable(route = Destinations.ADD_RAT) {
        val viewModel: AddRatViewModel = hiltViewModel()

        AddRatScreen(
            onBackClick = onBackClick,
            onSaveSuccess = onSaveSuccess,
            viewModel = viewModel
        )
    }
}

private fun NavGraphBuilder.editRatScreen(
    onBackClick: () -> Unit,
    onSaveSuccess: () -> Unit,
    onDeleteSuccess: () -> Unit
) {
    composable(
        route = Destinations.EDIT_RAT,
        arguments = listOf(
            navArgument("ratId") { type = NavType.IntType }
        )
    ) { backStackEntry ->
        val ratId = backStackEntry.arguments?.getInt("ratId") ?: return@composable

        val viewModel: EditRatViewModel = hiltViewModel()

        viewModel.loadRat(ratId)

        EditRatScreen(
            onBackClick = onBackClick,
            onSaveSuccess = onSaveSuccess,
            onDeleteSuccess = onDeleteSuccess,
            viewModel = viewModel
        )
    }
}