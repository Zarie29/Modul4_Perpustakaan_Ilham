package com.ilham.perpustakaanmini.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ilham.perpustakaanmini.model.Book

@Composable
fun BookListScreen(
    books: List<Book>,
    searchQuery: String,
    favoriteIds: Set<String>,
    onlyAvailable: Boolean,
    onQueryChange: (String) -> Unit,
    onBookClick: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onToggleAvailableFilter: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        Text(
            text = "Katalog Buku",
            style = MaterialTheme.typography.headlineSmall
        )

        // Kolom pencarian buku
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onQueryChange,
            label = {
                Text("Cari judul atau penulis")
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        // Filter hanya buku yang tersedia
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = onlyAvailable,
                onCheckedChange = {
                    onToggleAvailableFilter()
                }
            )

            Text(
                text = "Hanya tersedia"
            )
        }

        Text(
            text = "${books.size} buku ditemukan"
        )

        // Menampilkan daftar buku
        if (books.isEmpty()) {

            Text(
                text = "Tidak ada buku yang sesuai dengan pencarian atau filter."
            )

        } else {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                items(
                    items = books,
                    key = { it.id }
                ) { book ->

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {

                            Text(
                                text = book.title,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = "Penulis: ${book.author}"
                            )

                            Text(
                                text = "Kategori: ${book.category}"
                            )

                            Text(
                                text = "Stok: ${book.stock}"
                            )

                            Button(
                                onClick = {
                                    onBookClick(book.id)
                                }
                            ) {
                                Text("Lihat Detail")
                            }

                            Button(
                                onClick = {
                                    onToggleFavorite(book.id)
                                }
                            ) {

                                Text(
                                    if (book.id in favoriteIds)
                                        "Hapus Favorit"
                                    else
                                        "Tambah Favorit"
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}