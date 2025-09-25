package com.example.movieapp.navigation.navModels.appNav

import kotlinx.serialization.Serializable

//مودال های مرتبط با صفحات اصلی خود اپلیکیشن
@Serializable
object AppNav {

    const val ROUTE = "app"

    @Serializable
    data class HomeModal(
        val email: String? = "",
        val name: String? = ""
    ) {
        companion object {
            const val ROUTE = "home"
        }
    }

    @Serializable
    data class SearchModal(
        val email: String? = "",
        val name: String? = ""
    ){
        companion object{
            const val ROUTE = "search"
        }
    }

    @Serializable
    data class DetailsModal(
        val id: Int
    ){
        companion object{
            const val ROUTE = "details"
        }
    }

}