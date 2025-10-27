package com.example.examrev1.components
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp





@Composable
fun NewsCard(
    news: News,
    onShowMoreClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            // News Image
            Image(
                painter = painterResource(id = news.imageRes),
                contentDescription = news.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)),
                contentScale = ContentScale.Crop
            )

            // News Content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = news.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = news.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )



            }
        }
    }
}

@Preview(showBackground = true, name = "News Card Preview")
@Composable
fun NewsCardPreview() {
    MaterialTheme {
        NewsCard(
            news = News(
                id = 1,
                title = "Breaking: New Technology Announced",
                description = "A revolutionary new technology has been unveiled today that promises to change the way we interact with our devices. Experts are calling it a game-changer.",
                imageRes = android.R.drawable.ic_menu_gallery // Replace with your actual drawable
            ),
            onShowMoreClick = {}
        )
    }
}

@Preview(showBackground = true, name = "News Card Dark Mode", uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun NewsCardPreviewDark() {
    MaterialTheme {
        NewsCard(
            news = News(
                id = 2,
                title = "Climate Summit Reaches Agreement",
                description = "World leaders have reached a historic agreement on climate action at the international summit held this week.",
                imageRes = android.R.drawable.ic_menu_gallery // Replace with your actual drawable
            ),
            onShowMoreClick = {}
        )
    }
}