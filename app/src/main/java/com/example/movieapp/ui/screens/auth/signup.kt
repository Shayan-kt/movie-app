package com.example.movieapp.ui.screens.auth

import android.widget.Toast
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.movieapp.R
import com.example.movieapp.navigation.navModels.authNav.AuthNav
import com.example.movieapp.ui.screens.intro.Skip
import com.example.movieapp.viewModel.auth.SignupViewModel


@Composable
fun SignUpScreen(
    navController: NavController,
    viewModel: SignupViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xff121011)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Skip(navController)
        Spacer(Modifier.height(40.dp))
        Text(
            text = "Sign Up",
            fontSize = 20.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, bottom = 20.dp),
            color = Color.White,
            fontFamily = FontFamily(Font(R.font.popins_regular))
        )
        OutlinedTextField(
            value = viewModel.email.value ,
            onValueChange = {
                viewModel.email.value = it
            },
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            label = {
                Text(
                    text = "E-mail",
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
            ),
        )
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = viewModel.password.value,
            onValueChange = {
                viewModel.password.value = it
            },
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            label = {
                Text(
                    text = "password",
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
                focusedLabelColor = Color.White,
                unfocusedLabelColor = Color(0xff575757),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            trailingIcon = {
                IconButton(onClick = {}) {
                    Image(
                        painter = painterResource(R.drawable.input),
                        contentDescription = "",
                        modifier = Modifier.size(24.dp)
                    )
                }
            },
        )
        Spacer(Modifier.height(20.dp))
        Button(
            onClick = {
                if (viewModel.email.value.isNotEmpty() && viewModel.password.value.isNotEmpty()) {
                    if (viewModel.email.value.contains("@gmail.com")) {
                        navController.navigate(AuthNav.InformationModal) {
                            popUpTo<AuthNav.SignUpModal> {
                                inclusive = true
                            }
                        }
                    } else {
                        Toast.makeText(context, "fill email in correctly form", Toast.LENGTH_SHORT)
                            .show()
                    }
                } else {
                    if (viewModel.email.value.isBlank()&&viewModel.password.value.isBlank()){
                        Toast.makeText(
                            context,
                            "you must insert email & password",
                            Toast.LENGTH_SHORT
                        ).show()
                    }else{
                        if (viewModel.email.value.isBlank()) {
                            Toast.makeText(context, "fill the email field", Toast.LENGTH_SHORT).show()
                        }
                        if (viewModel.password.value.isBlank()) {
                            Toast.makeText(context, "fill the password field", Toast.LENGTH_SHORT)
                                .show()
                        }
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
                text = "Sign Up",
                fontSize = 16.sp,
                color = Color.White
            )
        }
        Spacer(Modifier.height(10.dp))
        Text(
            text = "By clicking the “sign up” button, you accept the terms",
            fontSize = 11.sp,
            color = Color(0xff979797),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 25.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 25.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "of the",
                fontSize = 12.sp,
                color = Color(0xff979797),
            )
            Text(
                text = "privacy policy",
                fontSize = 12.sp,
                color = Color.White,
                modifier = Modifier.padding(start = 5.dp)
            )
        }
        Spacer(Modifier.height(30.dp))
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            HorizontalDivider(
                thickness = 1.dp,
                modifier = Modifier.weight(.4f),
                color = Color(0xff404040)
            )
            Text(
                text = "or",
                fontSize = 16.sp,
                modifier = Modifier.padding(5.dp),
                color = Color(0xff404040),
                fontFamily = FontFamily(
                    Font(R.font.popins_regular)
                )
            )
            HorizontalDivider(
                thickness = 1.dp,
                modifier = Modifier.weight(.4f),
                color = Color(0xff404040)
            )
        }
        Spacer(Modifier.height(30.dp))
        Row(
            modifier = Modifier.width(430.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .padding(end = 10.dp)
                    .width(105.dp)
                    .height(51.dp)
                    .background(color = Color(0xff1E1E1E), shape = RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.g),
                    contentDescription = "",
                    modifier = Modifier.size(25.dp)
                )
            }
            Box(
                modifier = Modifier
                    .padding(end = 10.dp)
                    .width(105.dp)
                    .height(51.dp)
                    .background(color = Color(0xff1E1E1E), shape = RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.apple),
                    contentDescription = "",
                    modifier = Modifier.size(25.dp)
                )
            }
            Box(
                modifier = Modifier
                    .width(105.dp)
                    .height(51.dp)
                    .background(color = Color(0xff1E1E1E), shape = RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.group),
                    contentDescription = "",
                    modifier = Modifier.size(25.dp)
                )
            }
        }

        Box(
            Modifier
                .fillMaxSize()
                .padding(bottom = 40.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(30.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Already have an account ?",
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(R.font.avnier_regular)),
                    color = Color(0xff979797)
                )
                Text(
                    "Sign In",
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.avnier_regular)),
                    color = Color(0xffFFFFFF),
                    modifier = Modifier.clickable {
                        navController.navigate(AuthNav.LoginModal) {
                            popUpTo<AuthNav.SignUpModal> {
                                inclusive = true
                            }
                        }
                    }
                )
            }
        }

    }
}