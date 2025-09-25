package com.example.movieapp.data.repository

import android.util.Log
import coil.network.HttpException
import com.google.gson.JsonSyntaxException
import okio.IOException
import java.net.SocketTimeoutException
import javax.inject.Inject

class ApiRepository @Inject constructor() {

    suspend fun <T> safeGetData(request: suspend () -> T): Result<T> {
        return try {
            val response = request()
            Result.success(response)
        } catch (e: Exception) {
            when (e) {
                is SocketTimeoutException -> Log.e("API-ERROR", "Timeout")
                is IOException -> Log.e("API-ERROR", "Connection exception")
                is HttpException -> Log.e("API-ERROR", "Http ${e.hashCode()}:${e.message}")
                is JsonSyntaxException -> Log.e("API-ERROR", "Malformed JSON")
                else -> Log.e("API-ERROR", "Unknown Error")
            }
            Result.failure(e)
        }
    }

}