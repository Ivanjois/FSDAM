package com.ivanpoyda.filmoteca.data

import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText

class GhibliApiService {
    private val client = HttpClient(Android) {
        expectSuccess = true
    }

    suspend fun getFilmsJson(): String =
        client.get("https://ghibliapi.vercel.app/films").bodyAsText()
}