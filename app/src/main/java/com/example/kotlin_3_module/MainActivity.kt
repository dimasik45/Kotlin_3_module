package com.example.kotlin_3_module

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kotlin_3_module.ui.theme.Kotlin_3_moduleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Kotlin_3_moduleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CardListScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

data class CardItem(
    @DrawableRes val image: Int,
    val title: String,
    val description: String
)

val cardList = listOf(
    CardItem(R.drawable.ru_1, "Title 1", "Description of the first card"),
    CardItem(R.drawable.ru_2, "Title 2", "Description of the second card"),
    CardItem(R.drawable.ru_3, "Title 3", "Description of the third card"),
    CardItem(R.drawable.ru_4, "Title 4", "Description of the fourth card"),
    CardItem(R.drawable.ru_5, "Title 5", "Description of the fifth card"),
    CardItem(R.drawable.ru_6, "Title 6", "Description of the sixth card"),
    CardItem(R.drawable.ru_1, "Title 7", "Description of the seventh card"),
    CardItem(R.drawable.ru_2, "Title 8", "Description of the eighth card")
)


@Composable
fun CardListScreen(modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(items = cardList) { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp, horizontal = 12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = item.image),
                        contentDescription = item.title,
                        modifier = Modifier
                            .size(128.dp)
                            .clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Column(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            text = item.description,
                            modifier = Modifier.padding(top = 4.dp),
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CardListScreenPreview() {
    Kotlin_3_moduleTheme {
        CardListScreen()
    }
}
