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
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.week4.R

@Composable
fun Soal2() {
    val categories = listOf("All", "Favorite", "Anxious", "Sleep", "Music")
    var selectedCategory by remember { mutableStateOf("All") }
    val meditationItems = listOf(
        MeditationItem(R.drawable.meditation_1, "Focus", "MEDITATION 3-10 MIN"),
        MeditationItem(R.drawable.being_happy_1, "Happy", "MEDITATION 3-10 MIN"),
        MeditationItem(R.drawable.meditation_1, "Focus", "MEDITATION 3-10 MIN")
    )
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xffdedede))
                .padding(16.dp, 80.dp, 16.dp, 16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                "Good Morning, Jennie!",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(5.dp))
            Text(
                "we wish you have a good day",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Gray
            )
            //pilihan awal
            Spacer(Modifier.height(40.dp))
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState())
            ) {
                categories.forEach { category ->
                    Text(
                        text = category,
                        modifier = Modifier
                            .padding(2.dp)
                            .clip(RoundedCornerShape(15.dp))
                            .background(
                                if (selectedCategory == category) Color(0xFF414155) else Color.Transparent
                            )
                            .clickable { selectedCategory = category }
                            .padding(20.dp, 10.dp, 20.dp, 10.dp),
                        color = if (selectedCategory == category) Color.White else Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                }
            }
            Spacer(Modifier.height(30.dp))
            Row {
                Column(
                    modifier = Modifier

                        .background(Color(0xff8c96fa))
                        .padding(15.dp)

                ) {
                    Image(
                        painter = painterResource(R.drawable.heart_face),
                        contentDescription = "face",
                        Modifier
                            .size(140.dp)
                            .padding(10.dp, 0.dp, 20.dp, 10.dp)
                    )
                    Text(
                        "Bassic",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "COURSE",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier
                            .width(150.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically

                    ) {
                        Text(
                            "3-10 MIN",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            "START",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier
                                .background(
                                    Color.White.copy(alpha = 0.5f),
                                    shape = RoundedCornerShape(20.dp)
                                )
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }

                }
                Spacer(Modifier.width(10.dp))
                Column(
                    modifier = Modifier

                        .background(Color(0xffffc87d))
                        .padding(15.dp)

                ) {
                    Image(
                        painter = painterResource(R.drawable.reading_a_book),
                        contentDescription = "face",
                        Modifier
                            .size(140.dp)
                            .padding(10.dp, 0.dp, 20.dp, 10.dp)
                    )
                    Text(
                        "Bassic",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "COURSE",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier
                            .width(150.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically

                    ) {
                        Text(
                            "3-10 MIN",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            "START",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier
                                .background(
                                    Color.White.copy(alpha = 0.5f),
                                    shape = RoundedCornerShape(20.dp)
                                )
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }

                }
            }
            Spacer(Modifier.height(25.dp))
            Row(
                modifier = Modifier

                    .background(Color(0xFF414155))
                    .padding(10.dp, 10.dp, 10.dp, 10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Column {
                        Text(
                            "Daily Thought",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Text(
                            "MEDITATION 3-5 MIN",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }

                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "play",
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(50)) // bikin bundar
                            .background(Color.White)       // background putih
                            .padding(8.dp)                 // kasih padding biar icon nggak nempel
                    )
                }

            }
            Spacer(Modifier.height(20.dp))
            Text("Recomended for you")
            Spacer(Modifier.height(10.dp))

            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(meditationItems.size) { index ->
                    val item = meditationItems[index]
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = painterResource(id = item.image),
                            contentDescription = item.title,
                            modifier = Modifier
                                .height(200.dp)
                                .shadow(8.dp, RoundedCornerShape(10.dp))
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xFFe1e1e6))
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(item.title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text(
                            item.subtitle,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                    }
                }
            }
        }
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color(0xFF414155))
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Home", color = Color.White)
            Text("Meditation", color = Color.White)
            Text("Profile", color = Color.White)
        }
    }
}
data class MeditationItem(val image: Int, val title: String, val subtitle: String)

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Soal2Preview() {
    Soal2()
}