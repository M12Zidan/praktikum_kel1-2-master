package com.app.praktikum_kel1_2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.app.praktikum_kel1_2.components.NoteCard
import com.app.praktikum_kel1_2.model.response.NoteItem
import com.app.praktikum_kel1_2.model.viewModel.NotesViewModel
import com.app.praktikum_kel1_2.navigation.Screen

/**
 * Menampilkan daftar catatan pengguna pada layar utama (Home).
 * Menyediakan sambutan di bagian atas dan daftar catatan dalam bentuk [LazyColumn].
 *
 * @param navController Digunakan untuk navigasi antar layar.
 * @param viewModel ViewModel yang menyediakan data catatan.
 */
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: NotesViewModel = viewModel()
) {
    val notesState by viewModel.notes.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 24.dp) // Memberi ruang agar tidak terlalu mepet dengan tepi layar
    ) {
        // Tampilkan loading jika belum ada data
        if (notesState.isEmpty()) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                // Sambutan di bagian atas
                item {
                    Text(
                        text = "📓 Selamat datang di Catatanmu!",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }

                // Menampilkan setiap catatan dalam bentuk kartu
                items(notesState) { note ->
                    NoteCard(note) {
                        navController.navigate(Screen.NoteDetail.passId(note.id_notes))
                    }
                }
            }
        }
    }
}

/**
 * Pratinjau [HomeScreen] menggunakan data dummy tanpa ViewModel.
 * Berguna untuk pengujian UI di Android Studio Preview.
 */
@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    val navController = rememberNavController()
    val dummyNotes = listOf(
        NoteItem(
            nm_lengkap = "Zidan",
            id_notes = "1",
            id_user = "user1",
            title = "📘 Belajar Compose",
            content = "Kita akan belajar membuat UI dengan Jetpack Compose.",
            created_at = "",
            updated_at = ""
        ),
        NoteItem(
            nm_lengkap = "Admin",
            id_notes = "2",
            id_user = "user2",
            title = "🚀 Authentication",
            content = "Kita akan bahas tentang JWT dan login session.",
            created_at = "",
            updated_at = ""
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(dummyNotes) { note ->
                NoteCard(note) {
                    navController.navigate(Screen.NoteDetail.passId(note.id_notes))
                }
            }
        }
    }
}
