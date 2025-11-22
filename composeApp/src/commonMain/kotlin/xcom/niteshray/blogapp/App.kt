package xcom.niteshray.blogapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import org.koin.compose.KoinApplication
import xcom.niteshray.blogapp.core.di.appModule
import xcom.niteshray.blogapp.presentation.navigation.Route
import xcom.niteshray.blogapp.presentation.screens.BlogDetailScreen
import xcom.niteshray.blogapp.presentation.screens.BlogListScreen

@Composable
fun App() {
    KoinApplication(application = {
        modules(appModule)
    }) {
        MaterialTheme {
            val navController = rememberNavController()
            
            NavHost(
                navController = navController,
                startDestination = Route.BlogList
            ) {
                composable<Route.BlogList> {
                    BlogListScreen(
                        onBlogClick = { url ->
                            navController.navigate(Route.BlogDetail(url))
                        }
                    )
                }
                
                composable<Route.BlogDetail> { backStackEntry ->
                    val blogDetail = backStackEntry.toRoute<Route.BlogDetail>()
                    BlogDetailScreen(
                        url = blogDetail.url,
                        onBackClick = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}