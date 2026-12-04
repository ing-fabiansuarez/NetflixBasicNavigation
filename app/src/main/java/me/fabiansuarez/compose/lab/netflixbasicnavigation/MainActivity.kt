package me.fabiansuarez.compose.lab.netflixbasicnavigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.navigation.Home
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.navigation.Login
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.navigation.RegisterStep1
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.navigation.RegisterStep2
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.navigation.RegisterStep3
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.screen.HomeScreen
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.screen.LoginScreen
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.screen.RegisterScreen
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.screen.RegisterStep2Screen
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.screen.RegisterStep3Screen
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.theme.NetflixBasicNavigationTheme
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.viewmodel.RegistrationViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NetflixBasicNavigationTheme {
                val navController = rememberNavController()
                
                // Shared ViewModel for the entire registration flow
                val registrationViewModel: RegistrationViewModel = viewModel()
                
                NavHost(navController = navController, startDestination = Login) {
                    composable<Login> {
                        LoginScreen(
                            onLoginClick = {
                                navController.navigate(Home) {
                                    popUpTo<Login> { inclusive = true }
                                }
                            },
                            onRegisterClick = {
                                navController.navigate(RegisterStep1)
                            }
                        )
                    }
                    composable<RegisterStep1> {
                        RegisterScreen(
                            viewModel = registrationViewModel,
                            onBackClick = {
                                navController.popBackStack()
                            },
                            onNextClick = {
                                navController.navigate(RegisterStep2)
                            },
                            onLoginClick = {
                                navController.navigate(Login) {
                                    popUpTo<Login> { inclusive = true }
                                }
                            }
                        )
                    }
                    composable<RegisterStep2> {
                        RegisterStep2Screen(
                            viewModel = registrationViewModel,
                            onBackClick = {
                                navController.popBackStack()
                            },
                            onNextClick = {
                                navController.navigate(RegisterStep3)
                            }
                        )
                    }
                    composable<RegisterStep3> {
                        RegisterStep3Screen(
                            viewModel = registrationViewModel,
                            onBackClick = {
                                navController.popBackStack()
                            },
                            onNextClick = {
                                navController.navigate(Home) {
                                    popUpTo<Login> { inclusive = true }
                                }
                            }
                        )
                    }
                    composable<Home> {
                        HomeScreen()
                    }
                }
            }
        }
    }
}
