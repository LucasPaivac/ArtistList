package com.devspacecomposeinit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.devspacecomposeinit.ui.theme.ComposeInitTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeInitTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val leonardo = Artist(
                        "Leonardo da Vinci",
                        "5 Minutes Ago",
                        R.drawable.ic_leonardo_da_vinci,
                        R.drawable.ic_mona_lisa
                    )
                    val picasso = Artist(
                        "Pablo Picasso",
                        "3 Minutes Ago",
                        R.drawable.ic_pablo_picasso,
                        R.drawable.ic_beijo
                    )
                    val salvador = Artist(
                        "Salvador Dali",
                        "10 Minutes Ago",
                        R.drawable.ic_salvador_dali,
                        R.drawable.ic_persistence_of_memory
                    )
                    val vanGogh = Artist(
                        "Vincent Gogh",
                        "7 Minutes Ago",
                        R.drawable.ic_vincent_van_gogh,
                        R.drawable.ic_starry_night
                    )

                    val artits = mutableListOf<Artist>(leonardo, picasso, salvador, vanGogh)

                    LazyColumn() {
                       items(artits){ artist ->
                           ArtistCard(
                               artist = artist,
                               onClick = {})
                       }
                    }
                }
            }
        }
    }
}

@Composable
fun ArtistCard(
    artist: Artist,
    onClick: () -> Unit) {
    val padding = 8.dp
    Column(
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(padding)
            .fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically) {
                Image(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.FillWidth,
                painter = painterResource(artist.image),
                contentDescription = "Artist image")
                Spacer(Modifier.size(padding))
            Column {
                Text(
                    text = artist.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = artist.lastSeenOline,
                    color = Color.Gray,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                )
            }
        }
        Spacer(Modifier.size(padding))
        Card(
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Image(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop,
                painter = painterResource(artist.art),
                contentDescription = "Arte Monalisa")
        }
    }

}

@Preview(showBackground = true)
@Composable
fun ArtistCardPreview() {
    ComposeInitTheme {
        val leonardo = Artist(
            "Leonardo da Vinci",
            "5 Minutes Ago",
            R.drawable.ic_leonardo_da_vinci,
            R.drawable.ic_mona_lisa
        )
        val picasso = Artist(
            "Pablo Picasso",
            "3 Minutes Ago",
            R.drawable.ic_pablo_picasso,
            R.drawable.ic_beijo
        )
        val salvador = Artist(
            "Salvador Dali",
            "10 Minutes Ago",
            R.drawable.ic_salvador_dali,
            R.drawable.ic_persistence_of_memory
        )
        val vanGogh = Artist(
            "Vincent Gogh",
            "7 Minutes Ago",
            R.drawable.ic_vincent_van_gogh,
            R.drawable.ic_starry_night
        )

        val artits = mutableListOf(leonardo, picasso, salvador, vanGogh)

        LazyColumn() {
            items(artits){ artist ->
                ArtistCard(
                    artist = artist,
                    onClick = {

                    })
            }
        }
    }
}