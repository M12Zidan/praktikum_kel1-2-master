package com.app.praktikum_kel1_2.model.request

/**
 * Data class untuk request penghapusan note.
 * Berisi ID note yang akan dihapus.
 */
data class NoteDeleteRequest(
    val id_notes: String
)