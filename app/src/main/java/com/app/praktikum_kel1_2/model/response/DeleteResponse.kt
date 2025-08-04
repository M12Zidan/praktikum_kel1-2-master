package com.app.praktikum_kel1_2.model.response

/**
 * Response dari server setelah mencoba menghapus sebuah note.
 *
 * @property code Kode status (biasanya 200 jika sukses).
 * @property message Pesan status dari server.
 */
data class NoteDeleteResponse(
    val code: Int,
    val message: String
)
