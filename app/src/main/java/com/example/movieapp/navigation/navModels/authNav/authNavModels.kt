package com.example.movieapp.navigation.navModels.authNav

import kotlinx.serialization.Serializable

//مودال های مرتبط با صفحات لاگین
@Serializable
object AuthNav {

    const val ROUTE = "auth"

    @Serializable
    object LoginModal {
        const val ROUTE = "login"
    }

    @Serializable
    object SignUpModal {
        const val ROUTE = "signup"
    }

    @Serializable
    object InformationModal {
        const val ROUTE = "information"
    }
}
