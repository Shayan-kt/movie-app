package com.example.movieapp.ui.screens.intro

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.movieapp.R
import com.example.movieapp.navigation.navModels.appNav.AppNav
import com.example.movieapp.navigation.navModels.introNav.IntroNav
import com.example.movieapp.viewModel.intro.FavoriteMovieGenresViewModel

@Composable
fun FavoriteMovieGenresScreen(
    navController: NavController,
    viewModel: FavoriteMovieGenresViewModel = hiltViewModel()
) {
    val movies = viewModel.movies
    val movieList = viewModel.movieList

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xff121011)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Skip(navController)
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp, bottom = 10.dp),
        ) {
            items(movies){movie->
                AsyncImage(
                    model = movie.poster,
                    contentDescription = movie.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .padding(horizontal = 10.dp)
                        .width(133.dp)
                        .height(183.dp)
                        .clip(RoundedCornerShape(8.dp))
                )
            }
        }
        Spacer(Modifier.height(20.dp))
        LazyRow(
            modifier = Modifier
                .fillMaxWidth(),
        ) {
            itemsIndexed(movieList) { index, movie ->
                AsyncImage(
                    model = movie.poster,
                    contentDescription = movie.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .padding(horizontal = 10.dp)
                        .width(133.dp)
                        .height(183.dp)
                        .clip(RoundedCornerShape(8.dp))
                )
            }
        }
        Spacer(Modifier.height(50.dp))
        Text(
            text = "Tell us about your\n" +
                    "favorite movie genres",
            fontSize = 20.sp,
            color = Color.White,
            textAlign = TextAlign.Center,
            fontFamily = FontFamily(Font(R.font.popins_regular))
        )
        Spacer(Modifier.height(40.dp))
        Button(
            onClick = {
                navController.navigate(IntroNav.SelectFavoriteMovieGenres) {
                    popUpTo<IntroNav.FavoriteMovieGenres> {
                        inclusive = true
                    }
                }
            },
            modifier = Modifier
                .width(340.dp)
                .height(53.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xffEB2F3D))
        ) {
            Text(
                text = "Next",
                fontSize = 16.sp,
                color = Color.White
            )
        }
        Spacer(Modifier.height(20.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            HorizontalDivider(
                color = Color(0xffEB2F3D),
                thickness = 2.dp,
                modifier = Modifier.width(50.dp)
            )
            Spacer(Modifier.width(9.dp))
            HorizontalDivider(
                color = Color.LightGray.copy(.5f),
                thickness = 2.dp,
                modifier = Modifier.width(50.dp)
            )
        }

    }
}

@Composable
fun Skip(navController: NavController) {
    Text(
        text = "skip",
        fontSize = 18.sp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 40.dp, end = 20.dp, start = 10.dp, bottom = 20.dp)
            .clickable {
                navController.navigate(AppNav.HomeModal()) {
                    popUpTo<IntroNav.FavoriteMovieGenres> {
                        inclusive = true
                    }
                }
            },
        textAlign = TextAlign.Right,
        color = Color(0xffD4D4D4).copy(.5f)
    )
}