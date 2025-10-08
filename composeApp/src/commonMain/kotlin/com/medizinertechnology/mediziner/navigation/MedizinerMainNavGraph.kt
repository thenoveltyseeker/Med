package com.medizinertechnology.mediziner.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.medizinertechnology.mediziner.auth.CompleteRegistrationScreen
import com.medizinertechnology.mediziner.auth.LoginScreen
import com.medizinertechnology.mediziner.auth.SignUpScreen
import com.medizinertechnology.mediziner.auth.VerifyOtpScreen

sealed class MedizinerDestination(val route: String) {
    data object SignUp : MedizinerDestination("signup")
    data object Registration : MedizinerDestination("registration")
    data object Otp : MedizinerDestination("otp/{otpId}")
    data object Home : MedizinerDestination("home")
    data object Login : MedizinerDestination("login")
}

@OptIn(ExperimentalComposeUiApi::class, ExperimentalMaterialApi::class)
@Composable
fun MedizinerMainNavGraph(
    modifier: Modifier = Modifier,
    startDestination: MedizinerDestination = MedizinerDestination.SignUp,
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        modifier = Modifier.then(modifier),
        startDestination = startDestination.route,
        navController = navController,
    ) {
//        galleryGraph(navController)
        composable(MedizinerDestination.SignUp.route) { entry ->
            SignUpScreen(
                onSignUpClick = { otpId ->
                    navController.navigate("otp/$otpId")
                },
                onLoginClick = {
                    navController.navigate(MedizinerDestination.Login.route)
                }
            )
        }

        composable(MedizinerDestination.Otp.route) { entry ->
            val otpId = entry.arguments
                ?.getString("otpId")
                ?.let(::requireNotNull)
                .orEmpty()
            VerifyOtpScreen(otpId = otpId) {
                navController.navigate(MedizinerDestination.Home.route)
            }
        }

        composable(MedizinerDestination.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(MedizinerDestination.Registration.route)
                },
                onSignUpClick = {
                    navController.navigate(MedizinerDestination.SignUp.route)
                }
            )
        }

        composable(MedizinerDestination.Registration.route) {
            CompleteRegistrationScreen()
        }

        composable(MedizinerDestination.Home.route) {
            HomeScreen()
        }
    }
}

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Welcome to Home Screen")
    }
}

///**
// * Defines the navigation graph for the gallery feature.
// */
//fun NavGraphBuilder.signupGraph(
//    navController: NavHostController
//) {
//    navigation(
//        route = MedizinerDestination.SignUp.route,
//        startDestination = MedizinerDestination.ArtsScreen.route
//    ) {
//        composable(MedizinerDestination.ArtsScreen.route) { entry ->
//            val viewModel = entry.sharedViewModel<GalleryViewModel>(navController)
//            ArtsScreenRoute(viewModel) {
//                navController.navigate(MedizinerDestination.CollectionScreen.route)
//            }
//        }
//
//        composable(MedizinerDestination.CollectionScreen.route) { entry ->
//            val viewModel = entry.sharedViewModel<GalleryViewModel>(navController)
//            CollectionScreenRoute(
//                viewModel = viewModel,
//                onBackClick = { navController.popBackStack() },
//                onArtClick = { id ->
//                    navController.navigate("detail/$id")
//                }
//            )
//        }
//    }
//}

//@Composable
//inline fun <reified T: ViewModel> koinViewModel(): T {
//    val scope = currentKoinScope()
//    return viewModel {
//        scope.get<T>()
//    }
//}