package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.data.local.AppDatabase
import com.example.data.repository.RecommendationRepository
import com.example.ui.screens.AnalysisScreen
import com.example.ui.screens.LandingScreen
import com.example.ui.screens.ResultsScreen
import com.example.ui.theme.StyleAITheme
import com.example.ui.viewmodels.StyleViewModel
import com.example.ui.viewmodels.StyleViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // 1. Initialize local Room Database & Repository
        val database = AppDatabase.getDatabase(applicationContext)
        val repository = RecommendationRepository(database.recommendationDao())
        
        // 2. Instantiate ViewModel using customized factory
        val viewModel: StyleViewModel by viewModels {
            StyleViewModelFactory(repository)
        }

        // 3. Set Edge-to-Edge System bars support
        enableEdgeToEdge()

        setContent {
            StyleAITheme {
                val navController = rememberNavController()
                
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "landing",
                        modifier = Modifier.fillMaxSize()
                    ) {
                        composable("landing") {
                            LandingScreen(
                                viewModel = viewModel,
                                onNavigateToAnalysis = { navController.navigate("analysis") },
                                onNavigateToResults = { navController.navigate("results") }
                            )
                        }
                        
                        composable("analysis") {
                            AnalysisScreen(
                                viewModel = viewModel,
                                onNavigateBack = { navController.popBackStack() },
                                onNavigateToResults = { navController.navigate("results") }
                            )
                        }
                        
                        composable("results") {
                            ResultsScreen(
                                viewModel = viewModel,
                                onNavigateBackToLanding = { 
                                    navController.navigate("landing") {
                                        popUpTo("landing") { inclusive = false }
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
