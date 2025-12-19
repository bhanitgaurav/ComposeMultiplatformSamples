import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import coil3.ImageLoader
import coil3.compose.setSingletonImageLoaderFactory
import coil3.network.ktor3.KtorNetworkFetcherFactory
import com.bhanit.sample.loginexample.SplashScreen
import com.bhanit.sample.loginexample.dashboard.DashboardView
import com.bhanit.sample.loginexample.features.AppBarView
import com.bhanit.sample.loginexample.features.BadgesView
import com.bhanit.sample.loginexample.features.ButtonsView
import com.bhanit.sample.loginexample.features.CardsView
import com.bhanit.sample.loginexample.features.CarouselView
import com.bhanit.sample.loginexample.features.CheckboxView
import com.bhanit.sample.loginexample.features.ChipsView
import com.bhanit.sample.loginexample.features.DateTimePickerView
import com.bhanit.sample.loginexample.features.DialogsView
import com.bhanit.sample.loginexample.features.ExoPlayerView
import com.bhanit.sample.loginexample.features.GridsView
import com.bhanit.sample.loginexample.features.ListsView
import com.bhanit.sample.loginexample.features.LoadingView
import com.bhanit.sample.loginexample.features.MenusView
import com.bhanit.sample.loginexample.features.NavigationsView
import com.bhanit.sample.loginexample.features.PermissionsView
import com.bhanit.sample.loginexample.features.RadioButtonView
import com.bhanit.sample.loginexample.features.SearchView
import com.bhanit.sample.loginexample.features.SheetsView
import com.bhanit.sample.loginexample.features.SlidersView
import com.bhanit.sample.loginexample.features.SnackbarView
import com.bhanit.sample.loginexample.features.SwitchView
import com.bhanit.sample.loginexample.features.TabsView
import com.bhanit.sample.loginexample.features.TextFieldsView
import com.bhanit.sample.loginexample.features.ToolbarsView
import com.bhanit.sample.loginexample.features.TooltipsView
import com.bhanit.sample.loginexample.navigation.Screen
import com.bhanit.sample.loginexample.registrationAndLogin.LoginView
import com.bhanit.sample.loginexample.registrationAndLogin.RegisterView
import com.bhanit.sample.loginexample.viewmodel.SettingsViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App() {
    setSingletonImageLoaderFactory { context ->
        ImageLoader.Builder(context)
            .components {
                add(KtorNetworkFetcherFactory())
            }
            .build()
    }

    val viewModel: SettingsViewModel = koinViewModel()
    val themeMode by viewModel.themeMode.collectAsState()
    val primaryColor by viewModel.primaryColor.collectAsState()
    val secondaryColor by viewModel.secondaryColor.collectAsState()
    val tertiaryColor by viewModel.tertiaryColor.collectAsState()
    val fontFamilyName by viewModel.fontFamily.collectAsState()

    val colorScheme = when (themeMode) {
        "DARK" -> darkColorScheme()
        "LIGHT" -> lightColorScheme()
        "CUSTOM" -> {
            val primary = Color(primaryColor)
            val secondary = Color(secondaryColor)
            val tertiary = Color(tertiaryColor)

            lightColorScheme(
                primary = primary,
                onPrimary = Color.White,
                primaryContainer = primary.copy(alpha = 0.8f),
                onPrimaryContainer = Color.White,
                secondary = secondary,
                onSecondary = Color.White,
                secondaryContainer = secondary.copy(alpha = 0.8f),
                onSecondaryContainer = Color.White,
                tertiary = tertiary,
                onTertiary = Color.White,
                tertiaryContainer = tertiary.copy(alpha = 0.8f),
                onTertiaryContainer = Color.White,
                // In a real app we'd generate a full palette
            )
        }

        else -> lightColorScheme()
    }


    val selectedFontFamily = when (fontFamilyName) {
        "Serif" -> androidx.compose.ui.text.font.FontFamily.Serif
        "SansSerif" -> androidx.compose.ui.text.font.FontFamily.SansSerif
        "Monospace" -> androidx.compose.ui.text.font.FontFamily.Monospace
        "Cursive" -> androidx.compose.ui.text.font.FontFamily.Cursive
        "Poppins" -> androidx.compose.ui.text.font.FontFamily.Default // Fallback: Font loading issue
        "Merriweather" -> androidx.compose.ui.text.font.FontFamily.Serif // Fallback
        "Roboto" -> androidx.compose.ui.text.font.FontFamily.SansSerif // Fallback
        else -> androidx.compose.ui.text.font.FontFamily.Default
    }

    val typography = androidx.compose.material3.Typography(
        displayLarge = MaterialTheme.typography.displayLarge.copy(fontFamily = selectedFontFamily),
        displayMedium = MaterialTheme.typography.displayMedium.copy(fontFamily = selectedFontFamily),
        displaySmall = MaterialTheme.typography.displaySmall.copy(fontFamily = selectedFontFamily),
        headlineLarge = MaterialTheme.typography.headlineLarge.copy(fontFamily = selectedFontFamily),
        headlineMedium = MaterialTheme.typography.headlineMedium.copy(fontFamily = selectedFontFamily),
        headlineSmall = MaterialTheme.typography.headlineSmall.copy(fontFamily = selectedFontFamily),
        titleLarge = MaterialTheme.typography.titleLarge.copy(fontFamily = selectedFontFamily),
        titleMedium = MaterialTheme.typography.titleMedium.copy(fontFamily = selectedFontFamily),
        titleSmall = MaterialTheme.typography.titleSmall.copy(fontFamily = selectedFontFamily),
        bodyLarge = MaterialTheme.typography.bodyLarge.copy(fontFamily = selectedFontFamily),
        bodyMedium = MaterialTheme.typography.bodyMedium.copy(fontFamily = selectedFontFamily),
        bodySmall = MaterialTheme.typography.bodySmall.copy(fontFamily = selectedFontFamily),
        labelLarge = MaterialTheme.typography.labelLarge.copy(fontFamily = selectedFontFamily),
        labelMedium = MaterialTheme.typography.labelMedium.copy(fontFamily = selectedFontFamily),
        labelSmall = MaterialTheme.typography.labelSmall.copy(fontFamily = selectedFontFamily)
    )

    MaterialTheme(
        colorScheme = colorScheme,
        typography = typography
    ) {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = Screen.Splash,
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(300)
                )
            },
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { -it },
                    animationSpec = tween(300)
                )
            },
            popEnterTransition = {
                slideInHorizontally(
                    initialOffsetX = { -it },
                    animationSpec = tween(300)
                )
            },
            popExitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(300)
                )
            }
        ) {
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
                DashboardView(
                    data = dashboard.data,
                    onNavigate = { featureName ->
                        when (featureName) {
                            "Swipe Refresh" -> navController.navigate(Screen.SwipeRefresh)
                            "Pagination" -> navController.navigate(Screen.Pagination)
                            else -> navController.navigate(Screen.ComponentDetail(featureName))
                        }
                    },
                    onExit = {
                        navController.popBackStack()
                    },
                    onLogout = {
                        navController.navigate(Screen.Login) {
                            popUpTo<Screen.Dashboard> { inclusive = true }
                        }
                    }
                )
            }

            composable<Screen.ComponentDetail> { backStackEntry ->
                val detail: Screen.ComponentDetail = backStackEntry.toRoute()
                // Simple scaffold or just the view. Ideally we'd wrap in a scaffold with back button.
                // For now just showing the view as per user instruction "open a new screen".
                // We'll wrap in a Box/Surface if needed or the views themselves have content.
                // Ideally we should have a back button but user didn't explicitly ask for TopBar yet.
                // But let's assume system back works or add a simple column if needed.
                // Actually, let's just show the content.
                when (detail.name) {
                    "AppBar" -> AppBarView(onBack = { navController.popBackStack() })
                    "Badges" -> BadgesView(onBack = { navController.popBackStack() })
                    "Buttons" -> ButtonsView(onBack = { navController.popBackStack() })
                    "Cards" -> CardsView(onBack = { navController.popBackStack() })
                    "Carousel" -> CarouselView(
                        onBack = { navController.popBackStack() },
                        onImageClick = { url -> navController.navigate(Screen.FullImage(url)) }
                    )
                    "Checkbox" -> CheckboxView(onBack = { navController.popBackStack() })
                    "Chips" -> ChipsView(onBack = { navController.popBackStack() })
                    "Date & Time Picker" -> DateTimePickerView(onBack = { navController.popBackStack() })
                    "Dialogs" -> DialogsView(onBack = { navController.popBackStack() })
                    "ExoPlayer" -> ExoPlayerView(onBack = { navController.popBackStack() })
                    "Grids" -> GridsView(onBack = { navController.popBackStack() })
                    "Lists" -> ListsView(onBack = { navController.popBackStack() })
                    "Loading & Progress" -> LoadingView(onBack = { navController.popBackStack() })
                    "Menus" -> MenusView(onBack = { navController.popBackStack() })
                    "Navigations" -> NavigationsView(onBack = { navController.popBackStack() })
                    "Permissions" -> PermissionsView(onBack = { navController.popBackStack() })
                    "RadioButton" -> RadioButtonView(onBack = { navController.popBackStack() })
                    "Search" -> SearchView(onBack = { navController.popBackStack() })
                    "Sheets" -> SheetsView(onBack = { navController.popBackStack() })
                    "Sliders" -> SlidersView(onBack = { navController.popBackStack() })
                    "Snackbar" -> SnackbarView(onBack = { navController.popBackStack() })
                    "Switch" -> SwitchView(onBack = { navController.popBackStack() })
                    "Tabs" -> TabsView(onBack = { navController.popBackStack() })
                    "TextFields" -> TextFieldsView(onBack = { navController.popBackStack() })
                    "Toolbars" -> ToolbarsView(onBack = { navController.popBackStack() })
                    "Tooltips" -> TooltipsView(onBack = { navController.popBackStack() })
                    else -> Text("Unknown Feature: ${detail.name}")
                }
            }

            composable<Screen.FullImage> { backStackEntry ->
                val fullImage: Screen.FullImage = backStackEntry.toRoute()
                FullImageView(url = fullImage.imageUrl, onBack = { navController.popBackStack() })
            }

            composable<Screen.SwipeRefresh> {
                com.bhanit.sample.loginexample.features.SwipeRefreshView(onBack = { navController.popBackStack() })
            }

            composable<Screen.Pagination> {
                com.bhanit.sample.loginexample.features.PaginationView(onBack = { navController.popBackStack() })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FullImageView(url: String, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Full Image") },
                navigationIcon = {
                    androidx.compose.material3.IconButton(onClick = onBack) {
                        androidx.compose.material3.Icon(
                            imageVector = androidx.compose.material.icons.Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        coil3.compose.AsyncImage(
            model = url,
            contentDescription = null,
            contentScale = androidx.compose.ui.layout.ContentScale.Fit,
            modifier = androidx.compose.ui.Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color.Black)
        )
    }
}