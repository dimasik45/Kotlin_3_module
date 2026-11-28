package com.example.kotlin_3_module

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.kotlin_3_module.ui.theme.Kotlin_3_moduleTheme
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp


data class CardItem(
    @DrawableRes val image: Int,
    val title: String,
    val description: String
)

var CardList = listOf(
    CardItem(R.drawable.ru_1, "Заголовок 1", "Описание первой карточки"),
    CardItem(R.drawable.ru_2, "Заголовок 2", "Описание второй карточки"),
    CardItem(R.drawable.ru_3, "Заголовок 3", "Описание третьей карточки"),
    CardItem(R.drawable.ru_4, "Заголовок 4", "Описание четвёртой карточки"),
    CardItem(R.drawable.ru_5, "Заголовок 5", "Описание пятой карточки"),
    CardItem(R.drawable.ru_6, "Заголовок 6", "Описание шестой карточки"),
    CardItem(R.drawable.ru_1, "Заголовок 7", "Описание седьмой карточки"),
    CardItem(R.drawable.ru_2, "Заголовок 8", "Описание восьмой карточки"),

    )

@Composable
fun CardListScreen(modifier: Modifier = Modifier){
    LazyColumn(modifier = modifier) {
        items(items = CardList) { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp, horizontal = 12.dp)
            ) {
                Row {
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
    CardListScreen()
}