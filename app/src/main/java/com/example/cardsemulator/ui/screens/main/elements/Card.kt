package com.example.cardsemulator.ui.screens.main.elements

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cardsemulator.R

@Preview
@Composable
fun Preview(){
    Box(modifier = Modifier.fillMaxWidth().height(300.dp)){
        CardFront(
            style = CardStyles.HEAVEN,
            number = "1234567890123456",
            name = "John Doe",
            expirationDate = "01/25"
        )
    }
}

@Composable
fun CardFront(style: CardStyles, number: String, name: String, expirationDate: String){

    val textNumber = number.chunked(4)

    Card(modifier = Modifier.fillMaxSize(),
        shape = RoundedCornerShape(24.dp),
    ) {
        Box(modifier = Modifier.fillMaxSize()){
            Image( modifier = Modifier.fillMaxSize(),
                painter = painterResource(style.imageRes),
                contentDescription = "",
                contentScale = ContentScale.Crop)
            Column(modifier = Modifier.fillMaxSize()) {
                Box(modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.CenterStart){
                    Image(
                        modifier = Modifier.height(75.dp),
                        painter = painterResource(R.drawable.ic_city),
                        contentDescription = "")
                }
                Box(modifier = Modifier.fillMaxWidth()
                    .padding(start = 20.dp, top = 20.dp),
                    contentAlignment = Alignment.CenterStart,){
                    Image(
                        modifier = Modifier.height(35.dp),
                        painter = painterResource(R.drawable.card_chip),
                        contentDescription = "")
                }
                LazyRow(modifier = Modifier
                    .padding(start = 20.dp, top = 30.dp)) {
                    items(textNumber){ item ->
                        Text(modifier = Modifier
                            .padding(end = 15.dp),
                            text = item,
                            fontSize = 20.sp,
                            color = style.infoColor)
                    }
                }
                Box(modifier = Modifier.fillMaxWidth()
                    .padding(top = 20.dp),
                    contentAlignment = Alignment.Center){
                    Text(text = expirationDate, color = style.infoColor)
                }
                Text(modifier = Modifier.fillMaxWidth()
                    .padding(start = 20.dp, top = 20.dp),
                    text = name,
                    color = style.infoColor,
                    fontSize = 16.sp)
            }
        }

    }
}

enum class CardStyles(
    @DrawableRes val imageRes: Int,
    val infoColor: Color
){
    FEATURE(
        imageRes = R.drawable.bg_card_1,
        infoColor = Color.White
    ),
    WINDOW(
        imageRes = R.drawable.bg_card_2,
        infoColor = Color.White
    ),
    LIGHT(
        imageRes = R.drawable.bg_card_3,
        infoColor = Color.Black
    ),
    HEAVEN(
        imageRes = R.drawable.bg_card_4,
        infoColor = Color.White
    ),
    CAT(
        imageRes = R.drawable.bg_card_5,
        infoColor = Color.White
    ),
    MOON(
        imageRes = R.drawable.bg_card_6,
        infoColor = Color.White
    )
}