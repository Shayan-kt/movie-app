package com.example.movieapp.data.remote

import com.example.movieapp.data.model.MovieGenres
import com.example.movieapp.data.model.MovieInformationModel
import com.example.movieapp.data.model.MovieModel
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MovieApiService {

    @GET("genres")
    suspend fun getMovieGenres() : List<MovieGenres>

    @GET("movies")
    suspend fun getMovies(
        @Query("page") page : Int?=1
    ): MovieModel

    @GET("movies/{movie_id}")
    suspend fun getMovieInformation(
        @Path("movie_id") id : Int
    ) : MovieInformationModel


}