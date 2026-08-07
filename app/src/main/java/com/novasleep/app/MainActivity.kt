package com.novasleep.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Цветовая палитра Nova Sleep
val DeepBlack = Color(0xFF000000)
val DarkSurface = Color(0xFF121214)
val OrangePrimary = Color(0xFFFF7A00)
val OrangeAccent = Color(0xFFFF9500)
val TextWhite = Color(0xFFEEEEEE)
val TextMuted = Color(0xFF888888)

data class SoundItem(val id: String, val name: String, val icon: String)

val soundList = listOf(
    SoundItem("rain", "Дождь", "🌧"),
    SoundItem("brown_noise", "Коричневый шум", "🔊"),
    SoundItem("fire", "Костер", "🔥"),
    SoundItem("wind", "Ветер", "💨"),
    SoundItem("waves", "Океан", "🌊"),
    SoundItem("night", "Сверчки", "🌙")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NovaSleepTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun NovaSleepTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            background = DeepBlack,
            surface = DarkSurface,
            primary = OrangePrimary,
            onBackground = TextWhite
        ),
        content = content
    )
}

@Composable
fun MainScreen() {
    var activeSound by remember { mutableStateOf<String?>(null) }
    var volume by remember { mutableFloatStateOf(0.7f) }
    var isPlaying by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepBlack)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "NOVA SLEEP",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = OrangePrimary,
            letterSpacing = 4.sp
        )

        Text(
            text = "Выбери атмосферу для сна",
            fontSize = 14.sp,
            color = TextMuted,
            modifier = Modifier.padding(top = 4.dp, bottom = 32.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(soundList.size) { index ->
                val sound = soundList[index]
                val isSelected = activeSound == sound.id

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (isSelected) OrangePrimary.copy(alpha = 0.2f) else DarkSurface)
                        .clickable {
                            activeSound = sound.id
                            isPlaying = true
                        }
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = sound.icon, fontSize = 32.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = sound.name,
                            color = if (isSelected) OrangeAccent else TextWhite,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }

        if (activeSound != null) {
            Card(
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Громкость",
                            color = TextWhite,
                            fontSize = 14.sp
                        )
                        Button(
                            onClick = { isPlaying = !isPlaying },
                            colors = ButtonDefaults.buttonColors(containerColor = OrangePrimary),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(if (isPlaying) "Пауза" else "Играть", color = DeepBlack, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Slider(
                        value = volume,
                        onValueChange = { volume = it },
                        colors = SliderDefaults.colors(
                            thumbColor = OrangeAccent,
                            activeTrackColor = OrangePrimary,
                            inactiveTrackColor = DeepBlack
                        )
                    )
                }
            }
        }
    }
}
