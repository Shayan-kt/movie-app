package com.example.movieapp.viewModel.app

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.model.Data
import com.example.movieapp.data.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    val searchValue = mutableStateOf("")

    private val _allMovies = mutableStateListOf<Data>()
    val allMovies = _allMovies



    init {
        setAllMovies()
    }

    private fun setAllMovies(){
        viewModelScope.launch {
            for (i in 1..25){
                repository.safeGetMovies(i).onSuccess { movies->
                    _allMovies.addAll(movies.data)
                }
            }
        }
    }

    fun setFilterMovie(): List<Data> {
        val filterMovie = if (searchValue.value.isBlank())
            _allMovies
        else {
            _allMovies.filter {
                it.title.contains(searchValue.value, ignoreCase = true)
            }
        }
        return filterMovie
    }




}