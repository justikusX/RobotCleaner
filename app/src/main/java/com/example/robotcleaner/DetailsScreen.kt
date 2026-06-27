package com.example.robotcleaner

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DetailsScreen(onGoHome: () -> Unit, onGoToSettings: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF083850)) // deepBlue
            .clip(RoundedCornerShape(30.dp))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 17.dp, vertical = 33.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Верхняя панель: меню, заголовок, батарея
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Меню (три линии) – клик для возврата
                Canvas(modifier = Modifier.size(24.dp).clickable { onGoHome() }) {
                    drawLine(Color.White, Offset(0f, 2f), Offset(size.width, 2f), strokeWidth = 2.1f, cap = StrokeCap.Round)
                    drawLine(Color.White, Offset(8f, 10f), Offset(size.width, 10f), strokeWidth = 2.1f, cap = StrokeCap.Round)
                    drawLine(Color.White, Offset(0f, 18f), Offset(size.width, 18f), strokeWidth = 2.1f, cap = StrokeCap.Round)
                }

                Text(
                    text = "Cleaning Details",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Image(
                    painter = painterResource(id = R.drawable.ic_battery_ref),
                    contentDescription = "Battery",
                    modifier = Modifier.size(25.dp, 14.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Основная панель
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(Color(0xFF104B69), shape = RoundedCornerShape(25.dp))
                    .padding(16.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("09:30", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("Start Time", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White.copy(alpha = 0.23f))

                    // Карта
                    Image(
                        painter = painterResource(id = R.drawable.cleaning_map),
                        contentDescription = "Map",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .padding(vertical = 8.dp),
                        contentScale = ContentScale.Fit
                    )
                    // Точка на карте
                    Image(
                        painter = painterResource(id = R.drawable.map_dot_ref),
                        contentDescription = "",
                        modifier = Modifier
                            .size(20.dp)
                            .offset(x = 80.dp, y = (-30).dp) // примерное позиционирование
                    )

                    // Иконки grid и gear
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_grid_ref),
                            contentDescription = "Grid",
                            modifier = Modifier.size(26.dp)
                        )
                        // Информационная точка
                        Canvas(modifier = Modifier.size(24.dp)) {
                            drawCircle(Color(0xFF0A3B57), radius = size.width / 2f)
                            drawCircle(Color(0xFF1E7FC5), radius = 4.dp.toPx(), center = Offset(size.width / 2f, size.height * 0.2f))
                            drawLine(Color(0xFF1E7FC5), start = Offset(size.width / 2f, size.height * 0.35f), end = Offset(size.width / 2f, size.height * 0.8f), strokeWidth = 3f, cap = StrokeCap.Round)
                        }
                        Image(
                            painter = painterResource(id = R.drawable.ic_gear_ref),
                            contentDescription = "Settings",
                            modifier = Modifier.size(24.dp).clickable { onGoToSettings() }
                        )
                    }

                    // Метрики
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        MetricItem("23.0", "m²", "Cleaning\nArea")
                        MetricItem("20", "min", "Cleaning\nTime")
                    }
                }
            }
        }
    }
}

@Composable
fun MetricItem(value: String, unit: String, label: String) {
    Column(horizontalAlignment = Alignment.Start) {
        Text(
            text = value,
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            text = unit,
            fontSize = 11.sp,
            color = Color.White,
            modifier = Modifier.offset(x = 40.dp, y = (-8).dp)
        )
        Text(
            text = label.split("\n")[0],
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White.copy(alpha = 0.35f)
        )
        Text(
            text = label.split("\n")[1],
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White.copy(alpha = 0.35f)
        )
    }
}