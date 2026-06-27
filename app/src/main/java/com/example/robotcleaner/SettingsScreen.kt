package com.example.robotcleaner

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen(onGoHome: () -> Unit) {
    var turbo by remember { mutableStateOf(false) }
    var dryWipe by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 18.dp, vertical = 25.dp)
    ) {
        // Верхняя панель с кнопкой "назад"
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Canvas(modifier = Modifier.size(24.dp).clickable { onGoHome() }) {
                drawLine(Color(0xFF073A55), start = Offset(9f, 0f), end = Offset(0f, 7f), strokeWidth = 2.2f, cap = StrokeCap.Round)
                drawLine(Color(0xFF073A55), start = Offset(0f, 7f), end = Offset(9f, 14f), strokeWidth = 2.2f, cap = StrokeCap.Round)
                drawLine(Color(0xFF073A55), start = Offset(1f, 7f), end = Offset(14f, 7f), strokeWidth = 2.2f, cap = StrokeCap.Round)
            }
            Text("Settings", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Color(0xFF073A55))
            Spacer(modifier = Modifier.width(24.dp))
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Список настроек
        SettingRow(label = "Name", value = "Enter name here", chevron = false)
        SettingRow(label = "Time", value = "09:30", chevron = true)
        SettingRow(label = "Repeat", value = "Mo", chevron = true)
        SettingRow(label = "Area size", value = "23.0 m²", chevron = true)
        SettingRow(label = "Cleaning\npattern", value = "Combine modes", chevron = true)
        SettingRow(
            label = "Turbo",
            value = "",
            toggle = true,
            checked = turbo,
            onCheckedChange = { turbo = it }
        )
        SettingRow(
            label = "Dry wipe",
            value = "",
            toggle = true,
            checked = dryWipe,
            onCheckedChange = { dryWipe = it }
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "Discard Schedule",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E7FC5),
            modifier = Modifier
                .fillMaxWidth()
                .clickable { /* действие */ }
                .padding(vertical = 16.dp),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )

        // Кнопка Save schedule
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .shadow(elevation = 17.dp, shape = RoundedCornerShape(8.dp), clip = false)
                .background(Color(0xFF1E7FC5), shape = RoundedCornerShape(8.dp))
                .clickable { onGoHome() },
            contentAlignment = Alignment.Center
        ) {
            Text("Save schedule", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }
    }
}

@Composable
fun SettingRow(
    label: String,
    value: String,
    chevron: Boolean = false,
    toggle: Boolean = false,
    checked: Boolean = false,
    onCheckedChange: ((Boolean) -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .background(Color(0xFFEAF3FA), shape = RoundedCornerShape(7.dp))
            .height(52.dp)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Левая часть: label (может быть с переносом)
        if (label.contains("\n")) {
            Column {
                Text(label.split("\n")[0], fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFFB5D2E5))
                Text(label.split("\n")[1], fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFFB5D2E5))
            }
        } else {
            Text(label, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = if (toggle && checked) Color(0xFF1E7FC5) else Color(0xFFB5D2E5))
        }

        if (toggle) {
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = Color(0xFF1E7FC5),
                    uncheckedThumbColor = Color.White,
                    uncheckedTrackColor = Color(0xFFBAC9D6)
                )
            )
        } else {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(value, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E7FC5))
                if (chevron) {
                    Canvas(modifier = Modifier.size(16.dp)) {
                        drawLine(
                            color = Color(0xFF1E7FC5),
                            start = Offset(0f, 0f),
                            end = Offset(6f, 6f),
                            strokeWidth = 2f,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = Color(0xFF1E7FC5),
                            start = Offset(6f, 6f),
                            end = Offset(0f, 12f),
                            strokeWidth = 2f,
                            cap = StrokeCap.Round
                        )
                    }
                }
            }
        }
    }
}