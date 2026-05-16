package com.example.kavya_kanajanationalpride.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Create
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kavya_kanajanationalpride.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(2500) // Show splash for 2.5 seconds
        onTimeout()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground),
        contentAlignment = Alignment.Center
    ) {
        // Subtle background pattern (optional, can be added with paths)
        
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(24.dp)
        ) {
            // Main Icon Group
            Box(
                modifier = Modifier.size(200.dp),
                contentAlignment = Alignment.Center
            ) {
                // Character "ಕ"
                Text(
                    text = "ಕ",
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = 120.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkBrown,
                        fontFamily = FontFamily.Serif
                    ),
                    modifier = Modifier.offset(y = (-40).dp)
                )
                
                // Open Book (Symbolic)
                Icon(
                    imageVector = Icons.Default.Book,
                    contentDescription = null,
                    modifier = Modifier.size(100.dp).offset(y = 40.dp),
                    tint = DarkBrown
                )
                
                // Quill (Symbolic)
                Icon(
                    imageVector = Icons.Default.Create,
                    contentDescription = null,
                    modifier = Modifier.size(60.dp).offset(x = 50.dp, y = 10.dp),
                    tint = WarmGold
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Title
            Text(
                text = "Kavya-Kanaja",
                style = MaterialTheme.typography.displaySmall.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = DarkBrown
                )
            )

            Text(
                text = "Rediscover Kannada Poetry",
                style = MaterialTheme.typography.titleMedium.copy(
                    color = LightBrown,
                    fontWeight = FontWeight.Normal
                ),
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Kannada Quote
            Text(
                text = "ನಮ್ಮ ನುಡಿ, ನಮ್ಮ ಹೆಮ್ಮೆ\nನಮ್ಮ ಸಾಹಿತ್ಯ, ನಮ್ಮ ಆತ್ಮ",
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = DarkBrown,
                    textAlign = TextAlign.Center,
                    lineHeight = 28.sp,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                )
            )
        }

        // Bottom Illustration Placeholder (Temple)
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(150.dp)
                .background(Color.Gray.copy(alpha = 0.05f)) // Visual hint for illustration
        ) {
            Text(
                text = "🏛️🏛️🏛️",
                modifier = Modifier.align(Alignment.Center).alpha(0.2f),
                fontSize = 40.sp
            )
        }
    }
}
