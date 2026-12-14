package com.example.componentkit.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.componentkit.ui.theme.AppTheme

@Composable
fun KitRatingBar(
    rating: Int,
    onRatingChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    maxStars: Int = 5
) {
    Row(modifier = modifier) {
        for (star in 1..maxStars) {
            IconButton(onClick = { onRatingChange(if (rating == star) 0 else star) }) {
                Icon(
                    imageVector = if (star <= rating) Icons.Filled.Star else Icons.Outlined.StarOutline,
                    contentDescription = "Rate $star of $maxStars",
                    tint = MaterialTheme.colorScheme.tertiary
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitRatingBarPreview() {
    AppTheme(dynamicColor = false) {
        Surface { KitRatingBar(rating = 3, onRatingChange = {}) }
    }
}