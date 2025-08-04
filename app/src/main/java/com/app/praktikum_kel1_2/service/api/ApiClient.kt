package com.app.praktikum_kel1_2.service.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Singleton object yang menyediakan instance Retrofit untuk berkomunikasi
 * dengan REST API backend.
 *
 * Menggunakan base URL yang telah ditentukan dan converter GSON
 * untuk mengubah JSON menjadi objek Kotlin.
 */
object ApiClient {

    /**
     * URL dasar (base URL) untuk semua endpoint API.
     */
    private const val BASE_URL = "https://notes-app-rosy-phi.vercel.app"

    /**
     * Singleton instance dari [ApiService] yang dibuat oleh Retrofit.
     * Digunakan untuk memanggil endpoint yang tersedia di server.
     */
    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
