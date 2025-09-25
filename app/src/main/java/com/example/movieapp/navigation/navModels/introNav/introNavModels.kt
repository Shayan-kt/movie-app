package com.example.movieapp.navigation.navModels.introNav

import kotlinx.serialization.Serializable


//intro nav graph models
@Serializable
object IntroNav {

    const val ROUTE = "intro"

    @Serializable
    object FavoriteMovieGenres {
        const val ROUTE = "movieGenre"
    }

    @Serializable
    object SelectFavoriteMovieGenres {
        const val ROUTE = "selectedMovieGenre"
    }

}