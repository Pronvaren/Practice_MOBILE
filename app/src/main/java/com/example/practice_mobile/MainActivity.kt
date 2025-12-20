package com.example.practice_mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practice_mobile.ui.ProfileViewModel
import com.example.practice_mobile.ui.screen.CatalogScreen
import com.example.practice_mobile.ui.screen.CreateNewPasswordScreen
import com.example.practice_mobile.ui.screen.EditProfileScreen
import com.example.practice_mobile.ui.screen.FavoriteScreen
import com.example.practice_mobile.ui.screen.ForgPassScreen
import com.example.practice_mobile.ui.screen.HomeScreen
import com.example.practice_mobile.ui.screen.OnboardingScreen
import com.example.practice_mobile.ui.screen.ProfileScreen
import com.example.practice_mobile.ui.screen.SignInScreen
import com.example.practice_mobile.ui.screen.SignUpScreen
import com.example.practice_mobile.ui.screen.VerficationScreen
import com.example.practice_mobile.ui.theme.Practice_MobileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashscreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practice_MobileTheme {
                val navController = rememberNavController()
                val profileViewModel: ProfileViewModel = viewModel()

                NavHost(
                    navController = navController,
                    startDestination = "onboarding"
                ) {
                    composable("onboarding") {
                        OnboardingScreen(
                            images = listOf(
                                R.drawable.one_step,
                                R.drawable.two_step,
                                R.drawable.three_step,
                                R.drawable.empty_step
                            )
                        ) {
                            navController.navigate("sign_up") {
                                popUpTo("onboarding") { inclusive = true }
                            }
                        }
                    }
                    composable("sign_in") {
                        SignInScreen(
                            onGoBack = { navController.popBackStack() },
                            onGoToSignUp = { navController.navigate("sign_up") },
                            onGoToForgPass = { navController.navigate("forg_pass") },
                            onGoToHomeScreen = {  navController.navigate("home_screen") },
                        )
                    }
                    composable("sign_up") {
                        SignUpScreen(
                            onGoToSignIn = {  navController.navigate("sign_in") },
                            onGoBack = { navController.popBackStack() }
                        )
                    }
                    composable("forg_pass") {
                        ForgPassScreen(
                            onGoToVerScreen = {  navController.navigate("ver_screen") },
                            onGoBack = { navController.popBackStack() }
                        )
                    }
                    composable("ver_screen") {
                        VerficationScreen(
                            onGoBack = { navController.popBackStack() }
                        )
                    }
                    composable("create_pass_screen") {
                        CreateNewPasswordScreen(
                            onGoToSignIn = {  navController.navigate("sign_in") },
                            onGoBack = { navController.popBackStack() }
                        )
                    }
                    composable("home_screen") {
                        HomeScreen(
                            onOutdoorClick = {
                                navController.navigate("catalog_screen")
                            },
                            onProfileClick = {
                                navController.navigate("profile_screen")
                            },
                            onFavClick = {
                                navController.navigate("favorite_screen")
                            },
                        )
                    }
                    composable("profile_screen") {
                        ProfileScreen(
                            state = profileViewModel.uiState,
                            onEditClick = {
                                navController.navigate("edit_profile_screen")
                            },
                            onHomeClick = { navController.navigate("home_screen") }
                        )
                    }
                    composable("edit_profile_screen") {
                        EditProfileScreen(
                            state = profileViewModel.uiState,
                            onSave = { newState ->
                                profileViewModel.update(
                                    firstName = newState.firstName,
                                    lastName = newState.lastName,
                                    address = newState.address,
                                    phone = newState.phone,
                                    photo = newState.photo
                                )
                                navController.popBackStack()
                            }
                        )
                    }

                    composable("catalog_screen") {
                        CatalogScreen(
                            onAllClick = {
                                navController.navigate("home_screen")
                            },
                            onBackClick = { navController.popBackStack() }
                        )
                    }
                    composable("favorite_screen") {
                        FavoriteScreen(
                            onProfileClick = {
                                navController.navigate("profile_screen")
                            },
                            onFavClick = {
                                navController.navigate("favorite_screen")
                            },
                            onBackClick = { navController.popBackStack() }
                        )
                    }

                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Practice_MobileTheme {
        Greeting("Android")
    }
}