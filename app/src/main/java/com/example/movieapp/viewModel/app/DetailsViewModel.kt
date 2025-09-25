package com.example.movieapp.viewModel.app

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.model.MovieInformationModel
import com.example.movieapp.data.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    private val _movieInfo = mutableStateOf(
        MovieInformationModel(
            images = listOf(""),
            title = "",
            poster = "",
            plot = "",
            id = 1,
            released = "",
            actors = "",
            year = "",
            country = "",
            type = "",
            rated = "",
            awards = "",
            genres = listOf(""),
            writer = "",
            director = "",
            imdb_id = "",
            runtime = "",
            metascore = "",
            imdb_votes = "",
            imdb_rating = ""
        )
    )
    val movieInfo = _movieInfo


    init {

    }

    fun setMovieInfo(id: Int) {
        viewModelScope.launch {
            repository.safeGetMovieInformation(id).onSuccess { movieInformation ->
                _movieInfo.value = movieInformation
            }
        }
    }

}