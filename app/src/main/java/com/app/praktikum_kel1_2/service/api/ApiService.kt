package com.app.praktikum_kel1_2.service.api

import retrofit2.Response
import retrofit2.http.*
import com.app.praktikum_kel1_2.model.request.*
import com.app.praktikum_kel1_2.model.response.*

/**
 * Interface Retrofit yang mendefinisikan endpoint-endpoint untuk komunikasi dengan REST API backend.
 * Berisi fungsi untuk login, register, dan mengambil daftar catatan.
 */
interface ApiService {

    /**
     * Mengirim permintaan registrasi pengguna baru ke backend.
     *
     * @param request Data registrasi dalam bentuk [RegisterRequest].
     * @return Response HTTP yang membungkus [RegisterResponse] dari server.
     */
    @POST("/api/register")
    suspend fun register(@Body request: RegisterRequest): Response<RegisterResponse>

    /**
     * Mengirim permintaan login ke backend menggunakan username dan password.
     *
     * @param request Data login dalam bentuk [LoginRequest].
     * @return Response HTTP yang membungkus [LoginResponse] dari server.
     */
    @POST("/api/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    /**
     * Mengambil semua catatan (notes) yang tersedia dari server.
     * Biasanya membutuhkan autentikasi (token), tergantung konfigurasi backend.
     *
     * @return Objek [NotesResponse] yang berisi daftar catatan.
     */
    @GET("/api/notes")
    suspend fun getAllNotes(): NotesResponse

    @POST("/api/notes")
    suspend fun createNote(
        @Header("Authorization") token: String,
        @Body request: NoteCreateRequest
    ): Response<NoteCreateResponse>

    @PUT("/api/notes")
    suspend fun updateNote(
        @Header("Authorization") token: String,
        @Body request: NoteUpdateRequest
    ): Response<NoteUpdateResponse>

    /**
     * Menghapus catatan (note) berdasarkan ID milik user yang sedang login.
     * Endpoint ini memerlukan token Authorization dalam header.
     *
     * @param token Token Bearer yang diambil saat login.
     * @param request Objek [NoteDeleteRequest] yang berisi ID note yang ingin dihapus.
     * @return Response HTTP dari server yang membungkus [NoteDeleteResponse].
     */
    @HTTP(method = "DELETE", path = "/api/notes", hasBody = true)
    suspend fun deleteNote(
        @Header("Authorization") token: String,
        @Body request: NoteDeleteRequest
    ): Response<NoteDeleteResponse>

}
