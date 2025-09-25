package com.example.movieapp.ui.screens.intro

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.movieapp.R
import com.example.movieapp.navigation.SplashScreenModal
import com.example.movieapp.navigation.navModels.introNav.IntroNav
import kotlinx.coroutines.delay


@Composable
fun SplashScreen(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xffEB2F3D))
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.splash),
                contentDescription = "",
                modifier = Modifier
                    .width(90.dp)
                    .height(76.dp)
            )
        }
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.BottomCenter
        ) {
            Text(
                text = "Version 1.0.1",
                fontSize = 14.sp,
                color = Color.White,
                modifier = Modifier.padding(bottom = 80.dp)
            )
        }
    }
    LaunchedEffect(Unit) {
        try {
            delay(3000)
            navController.navigate(IntroNav.FavoriteMovieGenres) {
                popUpTo<SplashScreenModal> { inclusive = true }
            }
        }catch (e: Exception){
            Log.e("ErrorHandler",e.message.toString())
        }
    }
}