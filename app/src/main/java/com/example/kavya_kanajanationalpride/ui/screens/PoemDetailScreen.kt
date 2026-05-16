package com.example.kavya_kanajanationalpride.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.kavya_kanajanationalpride.audio.AudioPlayer
import com.example.kavya_kanajanationalpride.data.Poem
import com.example.kavya_kanajanationalpride.ui.theme.DarkBrown
import com.example.kavya_kanajanationalpride.ui.theme.LightBrown
import com.example.kavya_kanajanationalpride.ui.theme.WarmGold

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PoemDetailScreen(
    poem: Poem?, 
    audioPlayer: AudioPlayer,
    isFavorite: Boolean,
    onToggleFavorite: (Int) -> Unit
) {
    var selectedWord by remember { mutableStateOf<String?>(null) }
    var showMeaningDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (poem != null) {
            // Hero Image
            if (poem.imageUrl != null) {
                AsyncImage(
                    model = poem.imageUrl,
                    contentDescription = poem.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                )
            }

            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    IconButton(
                        onClick = { onToggleFavorite(poem.id) },
                        modifier = Modifier.align(Alignment.TopEnd)
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = if (isFavorite) "Remove from Favorites" else "Add to Favorites",
                            tint = if (isFavorite) Color.Red else DarkBrown
                        )
                    }

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = poem.title,
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Serif,
                                color = DarkBrown
                            ),
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "— ${poem.author}",
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontStyle = FontStyle.Italic,
                                color = LightBrown
                            ),
                            modifier = Modifier.padding(top = 8.dp, bottom = 32.dp)
                        )
                    }
                }

                // Poem Content with clickable words
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    poem.content.lines().forEach { line ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            line.split(Regex("\\s+")).forEach { word ->
                                val cleanWord = word.replace(Regex("[^\\u0C80-\\u0CFF]"), "")
                                val hasMeaning = poem.wordMeanings.containsKey(cleanWord)
                                
                                Text(
                                    text = "$word ",
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        fontSize = 20.sp,
                                        fontFamily = FontFamily.Serif,
                                        lineHeight = 32.sp,
                                        color = if (hasMeaning) WarmGold else DarkBrown,
                                        textDecoration = if (hasMeaning) TextDecoration.Underline else TextDecoration.None
                                    ),
                                    modifier = Modifier.clickable(enabled = hasMeaning) {
                                        selectedWord = cleanWord
                                        showMeaningDialog = true
                                    }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Audio Play Button
                Button(
                    onClick = { 
                        audioPlayer.play(poem.audioFileName, poem.content)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DarkBrown),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.height(56.dp).fillMaxWidth(0.6f)
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Listen Audio")
                }

                Spacer(modifier = Modifier.height(40.dp))

                // Bhavartha Section
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.AutoMirrored.Filled.VolumeUp, 
                                contentDescription = null, 
                                tint = WarmGold,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "Bhavartha (Meaning)",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = DarkBrown
                                )
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = poem.bhavartha,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                lineHeight = 24.sp,
                                color = DarkBrown
                            ),
                            textAlign = TextAlign.Justify
                        )
                    }
                }
            }
        }
    }

    if (showMeaningDialog && selectedWord != null) {
        AlertDialog(
            onDismissRequest = { showMeaningDialog = false },
            containerColor = MaterialTheme.colorScheme.surface,
            title = { 
                Text(
                    text = selectedWord!!, 
                    color = DarkBrown,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif
                ) 
            },
            text = { 
                Text(
                    text = poem?.wordMeanings?.get(selectedWord) ?: "Meaning not found",
                    color = DarkBrown
                ) 
            },
            confirmButton = {
                TextButton(onClick = { showMeaningDialog = false }) {
                    Text("OK", color = WarmGold, fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}
