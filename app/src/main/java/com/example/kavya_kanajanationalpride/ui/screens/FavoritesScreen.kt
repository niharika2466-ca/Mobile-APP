package com.example.kavya_kanajanationalpride.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.kavya_kanajanationalpride.data.Poem
import com.example.kavya_kanajanationalpride.ui.theme.DarkBrown
import com.example.kavya_kanajanationalpride.ui.theme.LightBrown

@Composable
fun FavoritesScreen(favoritePoems: List<Poem>, onPoemClick: (Poem) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Text(
            text = "My Favorites",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontWeight = FontWeight.Bold,
                color = DarkBrown
            ),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (favoritePoems.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = null,
                        tint = LightBrown.copy(alpha = 0.3f),
                        modifier = Modifier.size(80.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "No favorites yet",
                        style = MaterialTheme.typography.bodyLarge,
                        color = LightBrown
                    )
                    Text(
                        text = "Tap the heart on a poem to add it here!",
                        style = MaterialTheme.typography.bodySmall,
                        color = LightBrown
                    )
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(favoritePoems) { poem ->
                    PoemListItem(poem = poem, onClick = { onPoemClick(poem) })
                }
            }
        }
    }
}
