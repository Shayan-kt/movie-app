package com.example.movieapp.viewModel.auth

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class InformationViewModel @Inject constructor(

) : ViewModel(){
    private val _name = mutableStateOf("")
    val name = _name

    private val _phone = mutableStateOf("")
    val phone = _phone

    private val _pinCode = mutableStateOf("")
    val pinCode = _pinCode
}