package com.example.movieapp.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.movieapp.R
import com.example.movieapp.navigation.navModels.appNav.AppNav
import com.example.movieapp.navigation.navModels.authNav.AuthNav
import com.example.movieapp.viewModel.auth.InformationViewModel


@Composable
fun InformationScreen(
    navController: NavController,
    viewModel: InformationViewModel = hiltViewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xff121011)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(100.dp))
        Text(
            text = "Sign Up successfully!",
            fontSize = 20.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, bottom = 10.dp),
            color = Color.White,
            fontFamily = FontFamily(Font(R.font.popins_regular))
        )
        Text(
            text = "Tell us more about you",
            fontSize = 14.sp,
            color = Color(0xff979797),
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, bottom = 25.dp),
        )
        OutlinedTextField(
            value = viewModel.name.value,
            onValueChange = {
                viewModel.name.value = it
            },
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .fillMaxWidth()
                .height(70.dp),
            shape = RoundedCornerShape(18.dp),
            label = {
                Text(
                    text = "your name",
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.popins_regular))
                )
            },
            singleLine = true,
            maxLines = 1,
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color(0xff575757).copy(.5f),
                unfocusedIndicatorColor = Color(0xff575757).copy(.5f),
                focusedContainerColor = Color(0xff121011),
                unfocusedContainerColor = Color(0xff121011),
                focusedLabelColor = Color(0xff575757),
                unfocusedLabelColor = Color(0xff575757),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            )
        )
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = viewModel.phone.value,
            onValueChange = {
                viewModel.phone.value = it
            },
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .fillMaxWidth()
                .height(70.dp),
            shape = RoundedCornerShape(18.dp),
            label = {
                Text(
                    text = "your phone number",
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.popins_regular))
                )
            },
            singleLine = true,
            maxLines = 1,
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color(0xff575757).copy(.5f),
                unfocusedIndicatorColor = Color(0xff575757).copy(.5f),
                focusedContainerColor = Color(0xff121011),
                unfocusedContainerColor = Color(0xff121011),
                focusedLabelColor = Color(0xff575757),
                unfocusedLabelColor = Color(0xff575757),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            )
        )
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = viewModel.pinCode.value,
            onValueChange = {
                viewModel.pinCode.value = it
            },
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .fillMaxWidth()
                .height(70.dp),
            shape = RoundedCornerShape(18.dp),
            label = {
                Text(
                    text = "Current City/pincode",
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.popins_regular))
                )
            },
            singleLine = true,
            maxLines = 1,
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color(0xff575757).copy(.5f),
                unfocusedIndicatorColor = Color(0xff575757).copy(.5f),
                focusedContainerColor = Color(0xff121011),
                unfocusedContainerColor = Color(0xff121011),
                focusedLabelColor = Color(0xff575757),
                unfocusedLabelColor = Color(0xff575757),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            )
        )

        Box(
            Modifier
                .fillMaxSize()
                .padding(bottom = 80.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            Button(
                onClick = {
                    navController.navigate(AppNav.HomeModal()) {
                        popUpTo<AuthNav.InformationModal> {
                            inclusive = true
                        }
                    }
                },
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth()
                    .height(53.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xffEB2F3D))
            ) {
                Text(
                    text = "continue",
                    fontSize = 16.sp,
                    color = Color.White
                )
            }
        }
    }
}