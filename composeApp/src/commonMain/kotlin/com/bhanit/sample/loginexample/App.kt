package com.bhanit.sample.loginexample

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.bhanit.sample.loginexample.dashboard.DashboardView
import com.bhanit.sample.loginexample.navigation.Screen
import com.bhanit.sample.loginexample.registrationAndLogin.LoginView
import com.bhanit.sample.loginexample.registrationAndLogin.RegisterView
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        val navController = rememberNavController()
        
        NavHost(navController = navController, startDestination = Screen.Splash) {
            composable<Screen.Splash> {
                SplashScreen(
                    onNavigate = { shouldShowLogin ->
                        if (shouldShowLogin) {
                            navController.navigate(Screen.Login) {
                                popUpTo<Screen.Splash> { inclusive = true }
                            }
                        } else {
                            navController.navigate(Screen.Register) {
                                popUpTo<Screen.Splash> { inclusive = true }
                            }
                        }
                    }
                )
            }
            
            composable<Screen.Login> {
                LoginView(
                    onLoginSuccess = { username ->
                        navController.navigate(Screen.Dashboard(data = username)) {
                            popUpTo<Screen.Login> { inclusive = true }
                        }
                    },
                    onNavigateToRegister = {
                        navController.navigate(Screen.Register) {
                             popUpTo<Screen.Login> { inclusive = true }
                        }
                    }
                )
            }
            
            composable<Screen.Register> {
                RegisterView(
                    onRegisterSuccess = {
                        // After register, we could go to Dashboard or Login. 
                        // Assuming auto-login and go to Dashboard.
                        // Ideally we pass username here too or get it from VM/DataStore.
                        // For demo, passing generic string or retrieving last saved logic helper if needed.
                        // But Dashboard requires data.
                        // Let's pass "New User" or static. 
                        // Better: RegisterView passes username.
                        // But RegisterView onRegisterSuccess is () -> Unit.
                        // I'll update it to pass username or just navigate to Login.
                        // Or navigate to Dashboard with "Welcome".
                        navController.navigate(Screen.Dashboard("New User")) {
                            popUpTo<Screen.Register> { inclusive = true }
                        }
                    },
                    onNavigateToLogin = {
                        navController.navigate(Screen.Login) {
                            popUpTo<Screen.Register> { inclusive = true }
                        }
                    }
                )
            }

            composable<Screen.Dashboard> { backStackEntry ->
                val dashboard: Screen.Dashboard = backStackEntry.toRoute()
                DashboardView(dashboard.data)
            }
        }
    }
}