package com.example.movieapp.ui.screens.intro

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.movieapp.R
import com.example.movieapp.data.model.MovieGenres
import com.example.movieapp.navigation.navModels.authNav.AuthNav
import com.example.movieapp.navigation.navModels.introNav.IntroNav
import com.example.movieapp.viewModel.intro.SelectMovieGenresViewModel


@Composable
fun SelectFavoriteMovieGenresScreen(
    navController: NavController,
    viewModel: SelectMovieGenresViewModel = hiltViewModel()
) {
    val movieGenres = viewModel.movieGenres
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xff121011)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Skip(navController)
        Box(Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 80.dp),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    ShowMovieGenre(4, movieGenres, 0,viewModel)
                    ShowMovieGenre(8, movieGenres, 4,viewModel)
                    ShowMovieGenre(12, movieGenres, 8,viewModel)
                    ShowMovieGenre(15, movieGenres, 12,viewModel)
                    ShowMovieGenre(18, movieGenres, 15,viewModel)
                }
            }
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
                Column(
                    Modifier
                        .fillMaxSize()
                        .padding(bottom = 100.dp),
                    verticalArrangement = Arrangement.Bottom,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Select the genres you\n" +
                                "like to watch",
                        fontSize = 20.sp,
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        fontFamily = FontFamily(Font(R.font.popins_regular))
                    )
                    Spacer(Modifier.height(40.dp))
                    Button(
                        onClick = {
                            navController.navigate(AuthNav.LoginModal) {
                                popUpTo<IntroNav.SelectFavoriteMovieGenres> {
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
                            color = Color.LightGray.copy(.5f),
                            thickness = 2.dp,
                            modifier = Modifier.width(50.dp)
                        )
                        Spacer(Modifier.width(9.dp))
                        HorizontalDivider(
                            color = Color(0xffEB2F3D),
                            thickness = 2.dp,
                            modifier = Modifier.width(50.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ShowMovieGenre(
    until: Int,
    movieGenres: List<MovieGenres>,
    from: Int,
    viewModel: SelectMovieGenresViewModel
) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 5.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        movieGenres.forEachIndexed { index, item ->
            if (index in from until until) {
                Text(
                    text = item.name,
                    fontSize = 14.sp,
                    color = Color.White,
                    modifier = Modifier
                        .padding(end = 10.dp)
                        .background(
                            color = if (viewModel.selectedGenre.contains(index)) {
                                Color(0xffEB2F3D)
                            } else {
                                Color(0xff1E1E1E)
                            },
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(10.dp)
                        .clickable {
                            if (viewModel.selectedGenre.contains(index))
                                viewModel.selectedGenre.remove(index)
                            else
                                viewModel.selectedGenre.add(index)
                        }
                )
            }
        }
    }
}