package com.sample.home.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sample.domain.model.MovieOverview

@Composable
fun MovieList(
    items: List<MovieOverview>,
    modifier: Modifier = Modifier,
    onItemClick: (Int) -> Unit = {},
) {
    val currentOnItemClick by rememberUpdatedState(onItemClick)

    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(space = 8.dp),
        contentPadding = PaddingValues(vertical = 24.dp)
    ) {
        items(
            items = items,
            key = MovieOverview::id
        ) { movie ->
            MovieCard(
                title = movie.title,
                rating = movie.rating,
                onClick = { currentOnItemClick(movie.id) },
            )
        }
    }
}

@Composable
private fun MovieCard(
    title: String,
    rating: Float,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(space = 2.dp)
        ) {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                style = MaterialTheme.typography.bodyLarge,
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(space = 4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    modifier = Modifier.size(size = 16.dp)
                )

                Text(
                    text = rememberFormattedRating(rating),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
private fun rememberFormattedRating(rating: Float): String {
    return remember(rating) { "%.1f".format(rating) }
}

@Preview
@Composable
private fun DefaultPreview() {
    val data = List(size = 16) { index ->
        MovieOverview(
            id = index + 1,
            title = "Movie $index",
            posterUrl = null,
            rating = 7.03f
        )
    }

    MaterialTheme {
        MovieList(items = data)
    }
}
