package com.example.kavya_kanajanationalpride.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kavya_kanajanationalpride.ui.theme.DarkBrown
import com.example.kavya_kanajanationalpride.ui.theme.LightBrown
import com.example.kavya_kanajanationalpride.ui.theme.WarmGold

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProjectOverviewScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Project Overview",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold
                        )
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            Text(
                text = "Project Title : 76",
                style = MaterialTheme.typography.titleMedium,
                color = LightBrown
            )
            Text(
                text = "Android App Development using GenAI- Kavya-Kanaja (National Pride)",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    color = DarkBrown
                ),
                modifier = Modifier.padding(vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            SectionItem(title = "1. The Problem Statement", content = "Karnataka has a rich literary history, but the younger generation finds it difficult to access these poems or understand the \"Old Kannada\" meanings. Literary pride is fading among Gen-Z.")
            
            SectionItem(title = "2. Detailed Description (The Vision)", content = "Kavya-Kanaja (Poetry Granary) is a \"Literary Revival\" app. It makes Kannada poetry \"Cool\" again. It provides a daily poem, audio recitations by famous voices (simulated), and a \"Word Meanings\" feature. It's like \"Duolingo for Kannada Literature,\" helping users appreciate the beauty of the language.")

            SectionItem(title = "3. App Usage & User Flow", content = "• Poem of the Day: A beautiful card with a famous verse.\n• Listen & Learn: Play the audio while reading the text.\n• Bhavartha: A simple explanation of deep philosophical poems.\n• Poet's Corner: Biographies and famous works of Jnanpith awardees.")

            SectionItem(title = "4. Technical Implementation & Hints", content = "• UI: Use Jetpack Compose to create elegant, book-like typography.\n• Media: Use MediaPlayer for audio recitations.\n• Data: Store a collection of 50+ poems in a local JSON file.")

            SectionItem(title = "5. Impact Goals", content = "• Cultural Renaissance: Reconnecting youth with their linguistic roots.\n• Educational Enrichment: Helping students with their Kannada literature curriculum.\n• Soft Power: Preserving and promoting one of the world's oldest living languages.")

            SectionItem(title = "6. Success Criteria for Students", content = "• The \"Poem of the Day\" must change automatically based on the date.\n• The \"Word Meanings\" must pop up when a user taps a difficult word.\n• The UI must be distraction-free and aesthetically pleasing.")

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun SectionItem(title: String, content: String) {
    Column(modifier = Modifier.padding(vertical = 12.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold,
                color = DarkBrown,
                fontSize = 18.sp
            )
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = content,
            style = MaterialTheme.typography.bodyLarge.copy(
                lineHeight = 26.sp,
                color = Color.Black.copy(alpha = 0.8f)
            ),
            textAlign = TextAlign.Justify
        )
        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))
    }
}
