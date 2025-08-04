package com.app.praktikum_kel1_2.model.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.praktikum_kel1_2.model.request.NoteDeleteRequest
import com.app.praktikum_kel1_2.model.request.NoteUpdateRequest
import com.app.praktikum_kel1_2.model.response.NoteItem
import com.app.praktikum_kel1_2.model.response.NoteUpdateResponse
import com.app.praktikum_kel1_2.service.api.ApiClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Response

/**
 * ViewModel yang bertanggung jawab untuk mengambil dan menyimpan data catatan (notes)
 * dari API. Menggunakan [StateFlow] untuk menyediakan data yang dapat diobservasi oleh UI.
 *
 * ViewModel ini akan secara otomatis memuat semua data notes saat inisialisasi.
 */
class NotesViewModel : ViewModel() {

    // State internal yang menyimpan daftar catatan
    private val _notes = MutableStateFlow<List<NoteItem>>(emptyList())

    /**
     * State publik yang dapat diobservasi oleh UI.
     * Berisi daftar catatan yang telah diambil dari API.
     */
    val notes: StateFlow<List<NoteItem>> = _notes

    init {
        getNotes()
    }

    /**
     * Mengambil semua catatan dari API dan memperbarui state [_notes].
     * Jika terjadi error, akan ditangani secara lokal dengan mencetak stack trace.
     */
    fun getNotes() {
        viewModelScope.launch {
            try {
                val response = ApiClient.instance.getAllNotes()
                _notes.value = response.data.notes
            } catch (e: Exception) {
                Log.e("GetNotesErorr", "Gagal Mengambil Data Catatan")
            }
        }
    }

    /**
     * Mengirim permintaan untuk memperbarui catatan dan memperbarui state lokal jika berhasil.
     */
    suspend fun updateNote(token: String, request: NoteUpdateRequest): Response<NoteUpdateResponse>? {
        return try {
            val response = ApiClient.instance.updateNote(token, request)
            if (response.isSuccessful) {
                // Update list lokal
                val updatedList = _notes.value.map {
                    if (it.id_notes == request.id_notes) {
                        it.copy(title = request.title, content = request.content)
                    } else it
                }
                _notes.value = updatedList
            }
            response
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    /**
     * Menghapus catatan berdasarkan ID dan memperbarui state lokal.
     */
    fun deleteNote(token: String, noteId: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                val request = NoteDeleteRequest(id_notes = noteId)
                val response = ApiClient.instance.deleteNote(token, request)
                if (response.isSuccessful) {
                    _notes.value = _notes.value.filter { it.id_notes != noteId }
                    onResult(true)
                } else {
                    onResult(false)
                }
            } catch (e: Exception) {
                e.printStackTrace()
                onResult(false)
            }
        }
    }

}
