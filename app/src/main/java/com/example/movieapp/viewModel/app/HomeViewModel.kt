package com.example.movieapp.viewModel.app

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.model.Data
import com.example.movieapp.data.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    private val _recommendedMovies = mutableStateListOf<Data>()
    val recommendedMovies = _recommendedMovies


    init {
        getAllMovies()
    }

    private fun getAllMovies() {
        viewModelScope.launch {
            for (i in 1..25) {
                repository.safeGetMovies(i).onSuccess { movie ->
                    movie.data.filter { it.imdb_rating.toDouble() >= 8.0 }.forEach { item ->
                        _recommendedMovies.add(item)
                    }
                }
            }
        }
    }
}