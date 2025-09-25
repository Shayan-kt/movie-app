package com.example.movieapp.viewModel.intro

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.model.Data
import com.example.movieapp.data.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoriteMovieGenresViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    private val _movies = mutableStateListOf<Data>()
    val movies = _movies

    private val _movieList = mutableStateListOf<Data>()
    val movieList = _movieList

    init {
        setMovies()
    }

    private fun setMovies() {
        viewModelScope.launch {
            launch {
                for (i in 1..10) {
                    repository.safeGetMovies(i).onSuccess { items ->
                        items.data.filter { it.id<=100 }.forEach { movie->
                            _movies.add(movie)
                        }
                    }
                }
            }
            launch {
                for (i in 10..25) {
                    repository.safeGetMovies(i).onSuccess { items ->
                        items.data.filter { it.id > 100 }.forEach { item ->
                            movieList.add(item)
                        }
                    }
                }
            }
        }
    }


}