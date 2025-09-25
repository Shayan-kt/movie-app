package com.example.movieapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import androidx.navigation.toRoute
import com.example.movieapp.navigation.navModels.appNav.AppNav
import com.example.movieapp.navigation.navModels.authNav.AuthNav
import com.example.movieapp.navigation.navModels.introNav.IntroNav
import com.example.movieapp.ui.screens.app.DetailsScreen
import com.example.movieapp.ui.screens.app.HomeScreen
import com.example.movieapp.ui.screens.app.SearchScreen
import com.example.movieapp.ui.screens.auth.InformationScreen
import com.example.movieapp.ui.screens.auth.LoginScreen
import com.example.movieapp.ui.screens.auth.SignUpScreen
import com.example.movieapp.ui.screens.intro.FavoriteMovieGenresScreen
import com.example.movieapp.ui.screens.intro.SelectFavoriteMovieGenresScreen
import com.example.movieapp.ui.screens.intro.SplashScreen
import kotlinx.serialization.Serializable

@Composable
fun MainNavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = SplashScreenModal
    ) {

        composable<SplashScreenModal> {
            SplashScreen(navController)
        }

        navigation(
            startDestination = IntroNav.FavoriteMovieGenres.ROUTE,
            route = IntroNav.ROUTE
        ) {
            composable<IntroNav.FavoriteMovieGenres> {
                FavoriteMovieGenresScreen(navController)
            }
            composable<IntroNav.SelectFavoriteMovieGenres> {
                SelectFavoriteMovieGenresScreen(navController)
            }
        }

        navigation(
            startDestination = AuthNav.LoginModal.ROUTE,
            route = AuthNav.ROUTE
        ) {
            composable<AuthNav.LoginModal> {
                LoginScreen(navController)
            }
            composable<AuthNav.SignUpModal> {
                SignUpScreen(navController)
            }
            composable<AuthNav.InformationModal> {
                InformationScreen(navController)
            }
        }

        navigation(
            startDestination = AppNav.HomeModal.ROUTE,
            route = AppNav.ROUTE
        ){
            composable <AppNav.HomeModal>{
                HomeScreen(navController)
            }
            composable <AppNav.DetailsModal>{
                val args = it.toRoute<AppNav.DetailsModal>()
                DetailsScreen(
                    navController = navController,
                    id = args.id
                )
            }
            composable <AppNav.SearchModal>{
                SearchScreen(navController)
            }
        }


    }
}

@Serializable
object SplashScreenModal {
    const val ROUTE = "splash"
}