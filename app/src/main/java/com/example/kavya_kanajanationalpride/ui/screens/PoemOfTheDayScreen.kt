package com.example.kavya_kanajanationalpride.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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
import com.example.kavya_kanajanationalpride.ui.theme.*

@Composable
fun PoemOfTheDayScreen(
    poem: Poem?, 
    audioPlayer: AudioPlayer, 
    onReadFullPoem: (Poem) -> Unit,
    onCategoryClick: (String) -> Unit
) {
    var selectedWord by remember { mutableStateOf<String?>(null) }
    var showMeaningDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (poem != null) {
            PoemOfTheDayCard(poem, audioPlayer, onReadFullPoem, onWordClick = { word ->
                selectedWord = word
                showMeaningDialog = true
            })
            
            Spacer(modifier = Modifier.height(24.dp))
            
            DailyWordSection()
            
            Spacer(modifier = Modifier.height(24.dp))
            
            ExploreCategoriesSection(onCategoryClick)
        } else {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "No poem for today. Check back later!", color = DarkBrown)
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

@Composable
fun PoemOfTheDayCard(
    poem: Poem, 
    audioPlayer: AudioPlayer, 
    onReadFullPoem: (Poem) -> Unit,
    onWordClick: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(bottom = 12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.WbSunny,
                        contentDescription = null,
                        tint = WarmGold,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Poem of the Day",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = DarkBrown
                        )
                    )
                }

                // Title and Author
                Text(
                    text = poem.title,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif,
                        color = DarkBrown
                    )
                )
                Text(
                    text = "- ${poem.author}",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = LightBrown
                    ),
                    modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
                )

                // Content Preview with clickable words
                Column(modifier = Modifier.padding(bottom = 16.dp)) {
                    poem.content.lines().take(2).forEach { line ->
                        Row {
                            line.split(Regex("\\s+")).forEach { word ->
                                val cleanWord = word.replace(Regex("[^\\u0C80-\\u0CFF]"), "")
                                val hasMeaning = poem.wordMeanings.containsKey(cleanWord)
                                Text(
                                    text = "$word ",
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontFamily = FontFamily.Serif,
                                        lineHeight = 20.sp,
                                        color = if (hasMeaning) WarmGold else DarkBrown,
                                        textDecoration = if (hasMeaning) TextDecoration.Underline else TextDecoration.None
                                    ),
                                    modifier = Modifier.clickable(enabled = hasMeaning) {
                                        onWordClick(cleanWord)
                                    }
                                )
                            }
                        }
                    }
                }

                // Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { onReadFullPoem(poem) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = DarkBrown),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(vertical = 8.dp)
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Read", fontSize = 12.sp)
                    }

                    OutlinedButton(
                        onClick = {
                            audioPlayer.play(poem.audioFileName, poem.content)
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = DarkBrown),
                        border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.dp),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(vertical = 8.dp)
                    ) {
                        Icon(
                            Icons.Default.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Listen", fontSize = 12.sp)
                    }
                }
            }

            // Image on the right
            if (poem.imageUrl != null) {
                AsyncImage(
                    model = poem.imageUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .width(100.dp)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp))
                )
            }
        }
    }
}

@Composable
fun DailyWordSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.AutoStories,
                    contentDescription = null,
                    tint = DarkBrown,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Daily Kannada Word",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = DarkBrown
                    )
                )
            }

            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
            Spacer(modifier = Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "ಭಾವಾರ್ಥ",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = DarkBrown
                    )
                )
                Spacer(modifier = Modifier.width(12.dp))
                Icon(
                    Icons.Default.VolumeUp, 
                    contentDescription = null, 
                    tint = DarkBrown,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Meaning: Explanation / Interpretation",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = DarkBrown
                )
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Text(
                text = "Example: ಈ ಕವನದ ಭಾವಾರ್ಥ ತುಂಬಾ ಸುಂದರವಾಗಿದೆ.",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = LightBrown
                )
            )
        }
    }
}

@Composable
fun ExploreCategoriesSection(onCategoryClick: (String) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Explore Categories",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = DarkBrown
                )
            )
            Text(
                text = "View All",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = LightBrown,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.clickable { onCategoryClick("All") }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            CategoryItem("Nature", Icons.Default.Eco, CategoryNature, onCategoryClick)
            CategoryItem("Patriotism", Icons.Default.Flag, CategoryPatriotism, onCategoryClick)
            CategoryItem("Devotion", Icons.Default.AccountBalance, CategoryDevotion, onCategoryClick)
            CategoryItem("Motivation", Icons.Default.Whatshot, CategoryMotivation, onCategoryClick)
            CategoryItem("Classic", Icons.Default.Book, CategoryClassic, onCategoryClick)
        }
    }
}

@Composable
fun CategoryItem(name: String, icon: ImageVector, color: Color, onClick: (String) -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(64.dp)
            .clickable { onClick(name) }
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(color),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = name,
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = name,
            style = MaterialTheme.typography.bodySmall.copy(
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = color
            ),
            textAlign = TextAlign.Center
        )
    }
}
