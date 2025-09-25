package com.example.movieapp.ui.screens.app

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.movieapp.R
import com.example.movieapp.navigation.navModels.appNav.AppNav
import com.example.movieapp.viewModel.app.HomeViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel : HomeViewModel = hiltViewModel()
) {

    val recommendedMovies = viewModel.recommendedMovies

    Box(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(color = Color(0xff121011)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp, start = 20.dp, end = 20.dp)
            ) {
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(Modifier.weight(.5f)) {
                        Text(
                            text = "Hey, Sarthak",
                            fontSize = 16.sp,
                            color = Color.White
                        )
                        Text(
                            text = "Karangamal",
                            fontSize = 14.sp,
                            color = Color(0xffEB2F3D)
                        )
                    }
                    Row(
                        Modifier.weight(.5f),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = {
                                navController.navigate(AppNav.SearchModal()){
                                    popUpTo<AppNav.HomeModal>{
                                        inclusive = true
                                    }
                                }
                            },
                            modifier = Modifier.size(50.dp),
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = Color(
                                    0xff1E1E1E
                                )
                            )
                        ) {
                            Image(
                                painter = painterResource(R.drawable.search),
                                contentDescription = "",
                                modifier = Modifier.size(30.dp)
                            )
                        }
                        Spacer(Modifier.width(8.dp))
                        IconButton(
                            onClick = {},
                            modifier = Modifier.size(50.dp),
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = Color(
                                    0xff1E1E1E
                                )
                            )
                        ) {
                            Image(
                                painter = painterResource(R.drawable.user),
                                contentDescription = "",
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
            Box(
                modifier = Modifier
                    .width(353.dp)
                    .height(320.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                    AsyncImage(
                        model = "https://moviesapi.ir/images/tt0111161_poster.jpg",
                        contentScale = ContentScale.FillBounds,
                        contentDescription = "",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(279.dp)
                            .clip(RoundedCornerShape(18.dp)),
                        placeholder = painterResource(R.drawable.home_screen)
                    )
                }
                Card(
                    modifier = Modifier
                        .width(330.dp)
                        .height(120.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xff1E1E1E)),
                    shape = RoundedCornerShape(18)
                ) {
                    Row(
                        Modifier
                            .fillMaxSize()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(Modifier.weight(.7f)) {
                            Text(
                                text = "Trending",
                                color = Color.White,
                                fontSize = 12.sp,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Text(
                                text = "evil dead rise",
                                color = Color.White,
                                fontSize = 16.sp,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Text(
                                text = " A . english",
                                color = Color.White,
                                fontSize = 12.sp,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Text(
                                text = "HORHOR",
                                color = Color.White,
                                fontSize = 12.sp,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        Column(
                            Modifier
                                .weight(.3f)
                                .fillMaxWidth()
                                .fillMaxHeight(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Button(
                                onClick = {},
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                                modifier = Modifier
                                    .background(
                                        brush = Brush.linearGradient(
                                            listOf(
                                                Color(0xff323232),
                                                Color(0xff767676),
                                                Color(0xff363535),
                                            )
                                        ),
                                        shape = RoundedCornerShape(50)
                                    )
                            ) {
                                Text(
                                    text = "Book",
                                    fontSize = 16.sp,
                                    color = Color.White
                                )
                            }
                            Text(
                                text = "2D.3D.4DX",
                                color = Color.White,
                                fontSize = 12.sp
                            )
                        }
                    }
                }

            }

            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(top = 30.dp, end = 20.dp, start = 20.dp, bottom = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Recommended Movies",
                    fontSize = 16.sp,
                    color = Color.White
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "See All",
                        fontSize = 13.sp,
                        color = Color.Red
                    )
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowRight,
                        contentDescription = "",
                        tint = Color.Red
                    )
                }
            }
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
            ) {
                items(recommendedMovies){movie->
                    Box(
                        Modifier
                            .width(153.dp)
                            .height(215.dp)
                            .padding(end = 13.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.BottomEnd
                    ) {
                        Column {
                            AsyncImage(
                                model = movie.poster,
                                contentDescription = movie.title,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(14.dp))
                                    .width(153.dp)
                                    .height(186.dp)
                            )

                            Spacer(Modifier.height(5.dp))

                            Text(
                                text = movie.title,
                                fontSize = 13.sp,
                                color = Color.White,
                                modifier = Modifier
                                    .weight(.2f)
                                    .fillMaxWidth()
                                    .basicMarquee(),
                                textAlign = TextAlign.Center
                            )
                        }
                        IconButton(
                            onClick = {
                                navController.navigate(AppNav.DetailsModal(id = movie.id))
                            },
                            modifier = Modifier
                                .padding(bottom = 40.dp, end = 10.dp)
                                .size(40.dp),
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = Color(0xff1E1E1E)
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PlayArrow,
                                contentDescription = "",
                                tint = Color.White
                            )
                        }
                    }
                }
            }


        }
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomEnd) {
            FloatingActionButton(
                onClick = {},
                modifier = Modifier
                    .padding(bottom = 150.dp, end = 30.dp)
                    .size(51.dp),
                containerColor = Color(0xffEB2F3D)
            ) {
                Icon(
                    painter = painterResource(R.drawable.floating_button),
                    contentDescription = "",
                    tint = Color.White
                )
            }
        }
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
            BottomBarMovieApp()
        }
    }
}

@Composable
fun BottomBarMovieApp() {
    val bottomBarItems = listOf(
        R.drawable.bottomitem1,
        R.drawable.bottomitem2,
        R.drawable.bottomitem3
    )
    Card(
        modifier = Modifier
            .padding(start = 20.dp, end = 20.dp, bottom = 60.dp)
            .fillMaxWidth()
            .height(80.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xff1E1E1E)
        ),
        shape = RoundedCornerShape(22.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .width(115.dp)
                    .height(58.dp)
                    .background(color = Color(0xffEB2F3D), shape = RoundedCornerShape(18.dp))
            ) {
                Row(
                    Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.splash),
                        contentDescription = ""
                    )
                    Spacer(Modifier.width(5.dp))
                    Text(
                        text = "Movies",
                        fontSize = 12.sp,
                        color = Color.White
                    )
                }
            }
            Spacer(Modifier.width(5.dp))
            bottomBarItems.forEachIndexed { _, item ->
                Box(
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .size(58.dp)
                        .background(
                            brush = Brush.linearGradient(
                                listOf(
                                    Color(0xff1F1F1F),
                                    Color(0xff333333)
                                )
                            ),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(item),
                        contentDescription = "",
                        modifier = Modifier.size(29.dp)
                    )
                }
            }
        }
    }
}