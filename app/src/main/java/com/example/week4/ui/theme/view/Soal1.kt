package com.example.week4.ui.theme.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposeCompilerApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.week4.R
import kotlin.coroutines.coroutineContext
import com.example.week4.ui.theme.GameDataSource


@Composable
fun Soal1View(){
    var selected by remember { mutableStateOf("App") }
    val recommendedGames = GameDataSource().loadRecommendedGames()
    val newGame = GameDataSource().loadNewGames()
    val popularGames = GameDataSource().loadPopularGames()

    Column {
        Column (
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .background(Color(0xFF109D58))
        ){
            Row (
                modifier = Modifier
                    .size(400.dp, 80.dp)
                    .padding(20.dp, 30.dp, 20.dp, 0.dp)
                    .clip(RoundedCornerShape(9.dp))
                    .background(Color.White),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,

                ){
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "menu"
                )
                Text("Boogle Play")
                Spacer(Modifier.width(200.dp))
                Icon(
                    imageVector = Icons.Default.Mic,
                    contentDescription = "mic"

                )
            }
            Row(
                modifier = Modifier
                    .padding(10.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable { selected = "App" }
                ) {
                    Text("App & Games", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(Modifier.height(10.dp))
                    Box(
                        modifier = Modifier
                            .height(3.dp)
                            .width(100.dp)
                            .background(if (selected == "App") Color.White else Color.Transparent)
                    )
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable { selected = "Movie" }
                ) {
                    Text("Movie, Music, Book", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Box(
                        modifier = Modifier
                            .height(3.dp)
                            .width(150.dp)
                            .background(if (selected == "Movie") Color.White else Color.Transparent)
                    )
                }
            }

        }

        Column (
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .fillMaxWidth()
        ){
            Row (
                modifier = Modifier
                    .horizontalScroll(rememberScrollState())
            ){
                Text("TOP CHART",
                    Modifier
                        .padding(10.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFF109D58))
                        .padding(15.dp, 5.dp, 20.dp, 5.dp),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp)


                Text("ACTION",
                    Modifier
                        .padding(10.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFF109D58))
                        .padding(15.dp, 5.dp, 20.dp, 5.dp),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp)
                Text("PUZZLE",
                    Modifier
                        .padding(10.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFF109D58))
                        .padding(15.dp, 5.dp, 20.dp, 5.dp),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp)
                Text("ADVENTURE",
                    Modifier
                        .padding(10.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFF109D58))
                        .padding(15.dp, 5.dp, 20.dp, 5.dp),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp)
                Text("ADVENTURE",
                    Modifier
                        .padding(10.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFF109D58))
                        .padding(15.dp, 5.dp, 20.dp, 5.dp),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp)
                Text("ADVENTURE",
                    Modifier
                        .padding(10.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFF109D58))
                        .padding(15.dp, 5.dp, 20.dp, 5.dp),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp)
                Text("ADVENTURE",
                    Modifier
                        .padding(10.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFF109D58))
                        .padding(15.dp, 5.dp, 20.dp, 5.dp),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp)
            }
            Column{
                Column(
                    modifier = Modifier
                        .padding(5.dp)
                        .height(220.dp)
                        .shadow(8.dp )
                        .background(Color.White )
                        .padding(10.dp)
                ) {
                    Text("recommended games",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold)
                    LazyRow {

                        items(recommendedGames.size) { index ->
                            val game = recommendedGames[index]
                            Column(
                                modifier = Modifier
                                    .padding(8.dp)
                                    .width(120.dp),
                                horizontalAlignment = Alignment.CenterHorizontally

                            ) {
                                Image(
                                    painter = painterResource(id = game.image),
                                    contentDescription = game.name,
                                    modifier = Modifier
                                        .size(100.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                )
                                Spacer(Modifier.height(10.dp))
                                Row {
                                    Text(
                                        game.name,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(top = 4.dp)
                                    )
                                    Icon(
                                        imageVector = Icons.Default.MoreVert,
                                        contentDescription = "menu",
                                        Modifier.size(20.dp)
                                    )
                                }
                                Spacer(Modifier.height(10.dp))
                                Row (
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ){
                                    Text(
                                        "${game.rating} ⭐",
                                        fontSize = 15.sp
                                    )
                                    if (game.isReady) {
                                        Text(
                                            "FREE",
                                            fontSize = 15.sp,
                                            color = Color.Green
                                        )
                                    } else {
                                        Text(
                                            "PAID",
                                            fontSize = 15.sp,
                                            color = Color.Red
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .padding(5.dp)
                        .height(220.dp)
                        .shadow(8.dp )
                        .background(Color.White )
                        .padding(10.dp)
                ) {
                    Text("New Games",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold)
                    LazyRow {

                        items(newGame.size) { index ->
                            val game = newGame[index]
                            Column(
                                modifier = Modifier
                                    .padding(8.dp)
                                    .width(120.dp),
                                horizontalAlignment = Alignment.CenterHorizontally

                            ) {
                                Image(
                                    painter = painterResource(id = game.image),
                                    contentDescription = game.name,
                                    modifier = Modifier
                                        .size(100.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                )
                                Spacer(Modifier.height(10.dp))
                                Row {
                                    Text(
                                        game.name,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(top = 4.dp)
                                    )
                                    Icon(
                                        imageVector = Icons.Default.MoreVert,
                                        contentDescription = "menu",
                                        Modifier.size(20.dp)
                                    )
                                }
                                Spacer(Modifier.height(10.dp))
                                Row (
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ){
                                    Text(
                                        "${game.rating} ⭐",
                                        fontSize = 15.sp
                                    )
                                    if (game.isReady) {
                                        Text(
                                            "FREE",
                                            fontSize = 15.sp,
                                            color = Color.Green
                                        )
                                    } else {
                                        Text(
                                            "PAID",
                                            fontSize = 15.sp,
                                            color = Color.Red
                                        )
                                    }
                                }
                            }
                        }
                    }
                }


                Column(
                    modifier = Modifier
                        .padding(5.dp)
                        .height(220.dp)
                        .shadow(8.dp )
                        .background(Color.White )
                        .padding(10.dp)
                ) {
                    Text("Popular Games",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold)
                    LazyRow {

                        items(popularGames.size) { index ->
                            val game = popularGames[index]
                            Column(
                                modifier = Modifier
                                    .padding(8.dp)
                                    .width(120.dp),
                                horizontalAlignment = Alignment.CenterHorizontally

                            ) {
                                Image(
                                    painter = painterResource(id = game.image),
                                    contentDescription = game.name,
                                    modifier = Modifier
                                        .size(100.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                )
                                Spacer(Modifier.height(10.dp))
                                Row {
                                    Text(
                                        game.name,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(top = 4.dp)
                                    )
                                    Icon(
                                        imageVector = Icons.Default.MoreVert,
                                        contentDescription = "menu",
                                        Modifier.size(20.dp)
                                    )
                                }
                                Spacer(Modifier.height(10.dp))
                                Row (
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ){
                                    Text(
                                        "${game.rating} ⭐",
                                        fontSize = 15.sp
                                    )
                                    if (game.isReady) {
                                        Text(
                                            "FREE",
                                            fontSize = 15.sp,
                                            color = Color.Green
                                        )
                                    } else {
                                        Text(
                                            "PAID",
                                            fontSize = 15.sp,
                                            color = Color.Red
                                        )
                                    }
                                }
                            }
                        }
                    }
                }


            }
        }


    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun Soal1Preview(){
    Soal1View()
}



