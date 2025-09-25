package com.example.movieapp.data.repository

import com.example.movieapp.data.remote.MovieApiService
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MovieRepository @Inject constructor(
    private val apiRepository: ApiRepository,
    private val movieApiService: MovieApiService
) {

    suspend fun safeGetMovieGenres() = apiRepository.safeGetData {
        movieApiService.getMovieGenres()
    }

    suspend fun safeGetMovies(page: Int? = 1) = apiRepository.safeGetData {
        movieApiService.getMovies(page)
    }

    suspend fun safeGetMovieInformation(id: Int) = apiRepository.safeGetData {
        movieApiService.getMovieInformation(id)
    }

}