package com.example.movieapp.ui.screens.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.movieapp.R
import com.example.movieapp.navigation.navModels.appNav.AppNav
import com.example.movieapp.viewModel.app.DetailsViewModel

@Composable
fun DetailsScreen(
    navController: NavController, id: Int,
    viewModel: DetailsViewModel= hiltViewModel()
) {
    viewModel.setMovieInfo(id)
    val movieInfo = viewModel.movieInfo.value
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xff121011)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(600.dp),
                contentAlignment = Alignment.TopCenter
            ) {
                AsyncImage(
                    model = movieInfo.poster,
                    contentDescription = "",
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(bottomStart = 22.dp, bottomEnd = 22.dp)),
                    contentScale = ContentScale.FillBounds,
                    placeholder = painterResource(R.drawable.poster),
                    error = painterResource(R.drawable.poster)
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 50.dp, horizontal = 15.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = {
                            navController.navigate(AppNav.HomeModal()){
                                popUpTo<AppNav.HomeModal>{inclusive=true}
                            }
                        },
                        modifier = Modifier.size(50.dp),
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = Color(
                                0xff1E1E1E
                            )
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBackIosNew,
                            contentDescription = "",
                            modifier = Modifier.size(25.dp),
                            tint = Color.White
                        )
                    }
                    IconButton(
                        onClick = {},
                        modifier = Modifier.size(50.dp),
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = Color(
                                0xff1E1E1E
                            )
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "",
                            modifier = Modifier.size(25.dp),
                            tint = Color.White
                        )
                    }
                }
            }
            Box(
                modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(570.dp)
                        .padding(start = 15.dp, end = 15.dp),
                    shape = RoundedCornerShape(25.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xff1E1E1E).copy(.9f))
                ) {
                    Column(
                        Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                    ) {
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .padding(vertical = 20.dp, horizontal = 15.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                Modifier.weight(.5f)
                            ) {
                                Text(
                                    text = movieInfo.title,
                                    color = Color.White,
                                    fontSize = 16.sp
                                )
                                Text(
                                    text = "HORHOR 2D.3D.4DX", color = Color.White, fontSize = 13.sp
                                )
                            }
                            Button(
                                onClick = {},
                                modifier = Modifier
                                    .width(130.dp)
                                    .height(35.dp)
                                    .background(
                                        brush = Brush.linearGradient(
                                            listOf(
                                                Color(0xff1F1F1F), Color(0xff333333)
                                            )
                                        ), shape = RoundedCornerShape(22.dp)
                                    ),
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
                            ) {
                                Row(
                                    Modifier.fillMaxSize(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Watch Trailer",
                                        color = Color.White,
                                        fontSize = 10.sp
                                    )
                                    Spacer(Modifier.width(5.dp))
                                    Icon(
                                        imageVector = Icons.Outlined.PlayArrow,
                                        contentDescription = "",
                                        tint = Color.White,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                            }
                        }
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = Color.White,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp)
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 15.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    "Censor Rating", fontSize = 14.sp, color = Color.White
                                )
                                Text(
                                    movieInfo.imdb_rating, fontSize = 14.sp, color = Color.White
                                )
                            }
                            Column {
                                Text(
                                    "Duration", fontSize = 14.sp, color = Color.White
                                )
                                Text(
                                    movieInfo.runtime, fontSize = 14.sp, color = Color.White
                                )
                            }
                            Column {
                                Text(
                                    "Release date", fontSize = 14.sp, color = Color.White
                                )
                                Text(
                                    movieInfo.released, fontSize = 14.sp, color = Color.White
                                )
                            }
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 20.dp, end = 20.dp, bottom = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column {
                                Text(
                                    "Actors : ", fontSize = 14.sp, color = Color.White
                                )
                                Text(
                                    movieInfo.actors, fontSize = 12.sp, color = Color.White
                                )
                            }
                        }
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = Color.White,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp)
                        )
                        Text(
                            text = "Story Plot",
                            fontSize = 16.sp,
                            color = Color.White,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 20.dp, top = 10.dp)
                        )
                        Text(
                            text = movieInfo.plot,
                            fontSize = 14.sp,
                            color = Color.White,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 20.dp, end = 20.dp, top = 5.dp, bottom = 8.dp)
                        )
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = Color.White,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp)
                        )
                        Text(
                            text = "Cast",
                            fontSize = 16.sp,
                            color = Color.White,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 20.dp, top = 10.dp)
                        )
                        LazyRow(
                            Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 10.dp)
                        ) {
                            items(movieInfo.images) { image ->
                                AsyncImage(
                                    model = image,
                                    contentDescription = "",
                                    modifier = Modifier
                                        .padding(end = 10.dp)
                                        .width(63.dp)
                                        .height(70.dp)
                                        .clip(
                                            RoundedCornerShape(10.dp)
                                        ),
                                    contentScale = ContentScale.Crop,
                                    error = painterResource(R.drawable.home_screen),
                                    placeholder = painterResource(R.drawable.home_screen)
                                )
                            }
                        }
                    }
                }
            }
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
                Card(
                    modifier = Modifier
                        .padding(start = 30.dp, end = 30.dp, bottom = 60.dp)
                        .fillMaxWidth()
                        .height(76.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xff1E1E1E))
                ) {
                    Button(
                        onClick = {},
                        modifier = Modifier
                            .padding(vertical = 10.dp, horizontal = 15.dp)
                            .fillMaxWidth()
                            .height(62.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xffEB2F3D)),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Text(
                            text = "Book Tickets",
                            fontSize = 18.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}