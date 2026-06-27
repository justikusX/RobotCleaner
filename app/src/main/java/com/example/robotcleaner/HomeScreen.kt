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
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(onGoToDetails: () -> Unit, onGoToSettings: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEAF3FA)) // ice
    ) {
        // Верхняя закруглённая область с градиентом
        Canvas(modifier = Modifier
            .fillMaxWidth()
            .height(557.dp) // пропорционально 557/754 от высоты, но для примера фикс
            .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
        ) {
            val gradient = Brush.verticalGradient(
                colors = listOf(Color(0xFF2372BF), Color(0xFF0796D2))
            )
            drawRect(brush = gradient)
        }

        // Основной контент поверх
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Верхняя панель с меню и батареей
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp, vertical = 27.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Меню (три линии)
                Canvas(modifier = Modifier.size(24.dp)) {
                    drawLine(
                        color = Color.White,
                        start = Offset(0f, 2f),
                        end = Offset(size.width, 2f),
                        strokeWidth = 2.1f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = Color.White,
                        start = Offset(8f, 10f),
                        end = Offset(size.width, 10f),
                        strokeWidth = 2.1f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = Color.White,
                        start = Offset(0f, 18f),
                        end = Offset(size.width, 18f),
                        strokeWidth = 2.1f,
                        cap = StrokeCap.Round
                    )
                }

                // Иконка батареи
                Image(
                    painter = painterResource(id = R.drawable.ic_battery_ref),
                    contentDescription = "Battery",
                    modifier = Modifier.size(25.dp, 14.dp)
                )
            }

            // Заголовок
            Text(
                text = "Robot Cleaner",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(top = 20.dp)
            )
            Text(
                text = "The bin is empty!",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White.copy(alpha = 0.56f)
            )

            // Изображение робота
            Image(
                painter = painterResource(id = R.drawable.robot_cleaner),
                contentDescription = "Robot",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(337.dp)
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                contentScale = ContentScale.Fit
            )

            Text(
                text = "Charging completed",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(top = 16.dp)
            )

            // Три круглые кнопки внизу
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp, vertical = 24.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                // Кнопка Alarm (будильник)
                CircleIconButton(
                    icon = {
                        Canvas(modifier = Modifier.size(48.dp)) {
                            // Рисуем будильник
                            drawCircle(
                                color = Color(0xFF8CB8D7),
                                radius = size.width * 0.43f,
                                center = Offset(size.width / 2f, size.height * 0.6f),
                                style = Stroke(width = 3.6f)
                            )
                            // линии звонков
                            drawLine(
                                color = Color(0xFF8CB8D7),
                                start = Offset(size.width * 0.2f, size.height * 0.2f),
                                end = Offset(size.width * 0.08f, size.height * 0.38f),
                                strokeWidth = 3.6f,
                                cap = StrokeCap.Round
                            )
                            drawLine(
                                color = Color(0xFF8CB8D7),
                                start = Offset(size.width * 0.8f, size.height * 0.2f),
                                end = Offset(size.width * 0.92f, size.height * 0.38f),
                                strokeWidth = 3.6f,
                                cap = StrokeCap.Round
                            )
                            // стрелки
                            drawLine(
                                color = Color(0xFF8CB8D7),
                                start = Offset(size.width / 2f, size.height / 2f),
                                end = Offset(size.width / 2f, size.height * 0.3f),
                                strokeWidth = 3.6f,
                                cap = StrokeCap.Round
                            )
                            drawLine(
                                color = Color(0xFF8CB8D7),
                                start = Offset(size.width / 2f, size.height / 2f),
                                end = Offset(size.width * 0.7f, size.height * 0.45f),
                                strokeWidth = 3.6f,
                                cap = StrokeCap.Round
                            )
                        }
                    },
                    backgroundColor = Color(0xFFDDEBF5),
                    onClick = { /* действие */ }
                )

                // Кнопка Power (включения)
                CircleIconButton(
                    icon = {
                        Canvas(modifier = Modifier.size(48.dp)) {
                            drawLine(
                                color = Color(0xFF1E7FC5),
                                start = Offset(size.width / 2f, size.height * 0.15f),
                                end = Offset(size.width / 2f, size.height * 0.45f),
                                strokeWidth = 4.5f,
                                cap = StrokeCap.Round
                            )
                            drawArc(
                                color = Color(0xFF1E7FC5),
                                startAngle = 140f,
                                sweepAngle = 260f,
                                useCenter = false,
                                style = Stroke(width = 4.5f),
                                topLeft = Offset(size.width * 0.1f, size.height * 0.1f),
                                size = Size(size.width * 0.8f, size.height * 0.8f)
                            )
                        }
                    },
                    backgroundColor = Color(0xFFF8FCFF),
                    onClick = onGoToDetails,
                    shadow = true
                )

                // Кнопка Calendar (календарь)
                CircleIconButton(
                    icon = {
                        Canvas(modifier = Modifier.size(48.dp)) {
                            val rect = Rect(
                                offset = Offset(size.width * 0.1f, size.height * 0.15f),
                                size = Size(size.width * 0.8f, size.height * 0.7f)
                            )
                            drawRoundRect(
                                color = Color(0xFF8CB8D7),
                                topLeft = rect.topLeft,
                                size = rect.size,
                                cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()),
                                style = Stroke(width = 3.4f)
                            )
                            // верхняя линия
                            drawLine(
                                color = Color(0xFF8CB8D7),
                                start = Offset(rect.left, rect.top + rect.height * 0.3f),
                                end = Offset(rect.right, rect.top + rect.height * 0.3f),
                                strokeWidth = 3.4f
                            )
                            // засечки
                            drawLine(
                                color = Color(0xFF8CB8D7),
                                start = Offset(rect.left + rect.width * 0.2f, rect.top - 10.dp.toPx()),
                                end = Offset(rect.left + rect.width * 0.2f, rect.top + 10.dp.toPx()),
                                strokeWidth = 3.4f
                            )
                            drawLine(
                                color = Color(0xFF8CB8D7),
                                start = Offset(rect.right - rect.width * 0.2f, rect.top - 10.dp.toPx()),
                                end = Offset(rect.right - rect.width * 0.2f, rect.top + 10.dp.toPx()),
                                strokeWidth = 3.4f
                            )
                            // точки-дни
                            for (i in 0..2) {
                                for (j in 0..1) {
                                    drawCircle(
                                        color = Color(0xFF8CB8D7).copy(alpha = 0.6f),
                                        radius = 2.dp.toPx(),
                                        center = Offset(
                                            rect.left + rect.width * 0.25f + i * rect.width * 0.24f,
                                            rect.top + rect.height * 0.45f + j * rect.height * 0.22f
                                        )
                                    )
                                }
                            }
                        }
                    },
                    backgroundColor = Color(0xFFDDEBF5),
                    onClick = { /* действие */ }
                )
            }


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Clean", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFFB3D1E5))
                Text("Enter device", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E7FC5))
            }


        }
    }
}

@Composable
fun CircleIconButton(
    icon: @Composable () -> Unit,
    backgroundColor: Color,
    onClick: () -> Unit,
    shadow: Boolean = false
) {
    Box(
        modifier = Modifier
            .size(68.dp)
            .clip(RoundedCornerShape(50))
            .background(
                if (shadow) Color(0xFFF8FCFF) else backgroundColor,
                shape = RoundedCornerShape(50)
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        icon()
    }
}

// Добавьте import для clickable
import androidx.compose.foundation.clickable