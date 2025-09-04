package com.example.ticketswap.search.presentation.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun CustomText(text: String?, fallbackText: String = "Unknown", isTitle: Boolean = false) {
    Text(
        text = text ?: fallbackText,
        textAlign = TextAlign.Center,
        style = if(isTitle) MaterialTheme.typography.titleLarge else MaterialTheme.typography.bodyMedium,
        fontWeight = if(isTitle) FontWeight.Bold else FontWeight.Normal,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}
