package com.example.apkinews.core.presantation.naviGation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.apkinews.core.presantation.newScreen.Dashkboard
import com.example.apkinews.core.presantation.newScreen.DetailScreen
import com.example.apkinews.core.utils.Route

@Composable
fun NavigationBar() {
    val navigation = rememberNavController()
    NavHost(navigation, startDestination = Route.Dashkboard) {
        composable(Route.Dashkboard){
            Dashkboard(navigation)
        }
        composable(
            "${Route.DetailScreen}/{title}/{desc}/{image}/{date}",
            arguments = listOf(
                navArgument("title") { type = NavType.StringType },
                navArgument("desc") { type = NavType.StringType },
                navArgument("image") { type = NavType.StringType },
                navArgument("date") { type = NavType.StringType }
            )) { backStackEntry ->
            val title = backStackEntry.arguments?.getString("title") ?: ""
            val description = backStackEntry.arguments?.getString("desc") ?: ""
            val image = backStackEntry.arguments?.getString("image") ?: ""
            val date = backStackEntry.arguments?.getString("date") ?: ""

            DetailScreen(title, description, image, date, onBackClick = {
                navigation.popBackStack()
            })
        }
    }
}