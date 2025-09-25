package com.example.movieapp.viewModel.intro

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.model.MovieGenres
import com.example.movieapp.data.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SelectMovieGenresViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    private val _movieGenres = mutableStateListOf<MovieGenres>()
    val movieGenres = _movieGenres

    val selectedGenre = mutableStateListOf<Int>()

    init {
        setMovieGenres()
    }

    private fun setMovieGenres(){
        viewModelScope.launch {
            repository.safeGetMovieGenres().onSuccess {
                _movieGenres.addAll(it)
            }
        }
    }

}