package com.example.movieapp.ui.screens.app

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.example.movieapp.viewModel.app.SearchViewModel


@Composable
fun SearchScreen(
    navController: NavController,
    viewModel: SearchViewModel = hiltViewModel()
) {

    /*val filterMovie = remember(viewModel.searchValue.value) {
        if (viewModel.searchValue.value.isBlank())
            viewModel.allMovies
        else {
            viewModel.allMovies.filter {
                it.title.contains(viewModel.searchValue.value, ignoreCase = true)
            }
        }
    }
*/
    val filterMovie = viewModel.setFilterMovie()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xff121011)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row(
            Modifier
                .fillMaxWidth()
                .padding(vertical = 40.dp, horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {

            IconButton(
                onClick = {
                    navController.navigate(AppNav.HomeModal()) {
                        popUpTo<AppNav.HomeModal> { inclusive = true }
                    }
                },
                modifier = Modifier.size(50.dp),
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = Color(0xff1E1E1E)
                )
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBackIosNew,
                    contentDescription = "",
                    modifier = Modifier.size(24.dp),
                    tint = Color.White
                )
            }
            Spacer(Modifier.width(10.dp))
            TextField(
                value = viewModel.searchValue.value,
                onValueChange = {
                    viewModel.searchValue.value = it
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 15.dp),
                shape = RoundedCornerShape(22.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xff1E1E1E),
                    unfocusedContainerColor = Color(0xff1E1E1E),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedPlaceholderColor = Color(0xff939392),
                    unfocusedPlaceholderColor = Color(0xff939392),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    errorIndicatorColor = Color.Transparent
                ),
                placeholder = {
                    Text(
                        text = "Search any movies name here",
                        fontSize = 12.sp
                    )
                },
                trailingIcon = {
                    Image(
                        painter = painterResource(R.drawable.filter),
                        contentDescription = "",
                        modifier = Modifier.size(25.dp)
                    )
                }
            )

        }
        Text(
            text = if (viewModel.searchValue.value.isBlank()) {
                "Recent search"
            } else {
                "Search Results"
            },
            fontSize = 16.sp,
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 15.dp, bottom = 15.dp)
        )
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 15.dp)
        ) {
            items(filterMovie) { movie ->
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
                            movie.title,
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
}