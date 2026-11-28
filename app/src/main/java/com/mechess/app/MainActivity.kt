
package com.mechess.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DarkBackground = Color(0xFF101820)
private val CardBackground = Color(0xFF1D2A35)
private val Accent = Color(0xFF55C59A)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MechessApp()
        }
    }
}

data class ChessBot(
    val name: String,
    val elo: String
)

@Composable
fun MechessApp() {
    var selectedTab by remember { mutableStateOf("Ana Sayfa") }
    var language by remember { mutableStateOf("TR") }

    val bots = listOf(
        ChessBot("Yeni Başlayan Emre", "350"),
        ChessBot("Orta Seviye Emre", "850"),
        ChessBot("İyi Oyuncu Ferhat", "1300"),
        ChessBot("Efsane Oyuncu", "2600"),
        ChessBot("İnanılmaz Oyuncu", "3250"),
        ChessBot("Ayarlı Oyuncu", "250-3250"),
        ChessBot("Kaan", "1200"),
        ChessBot("Engin", "3200")
    )

    MaterialTheme {
        Scaffold(
            containerColor = DarkBackground,
            bottomBar = {
                NavigationBar(
                    containerColor = CardBackground
                ) {
                    listOf(
                        "Ana Sayfa",
                        "Botlar",
                        "Analiz",
                        "Bulmacalar",
                        "Hesap"
                    ).forEach { tab ->
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            icon = {},
                            label = { Text(tab) }
                        )
                    }
                }
            }
        ) { padding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(DarkBackground)
                    .padding(padding)
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "MECHESS",
                        color = Accent,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )

                    TextButton(
                        onClick = {
                            language = if (language == "TR") "EN" else "TR"
                        }
                    ) {
                        Text(language, color = Color.White)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                when (selectedTab) {
                    "Ana Sayfa" -> {
                        Text(
                            "Satranç dünyana hoş geldin.",
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        FeatureCard("Yeni Oyun", "Bilgisayara karşı satranç oyna.")
                        FeatureCard("Ücretsiz Analiz", "Hamlelerini incele.")
                        FeatureCard("Satranç Bulmacaları", "Satranç becerilerini geliştir.")
                        FeatureCard("Açılışlar", "Satranç açılışlarını öğren.")
                    }

                    "Botlar" -> {
                        Text(
                            "Satranç Botları",
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )

                        LazyColumn {
                            items(bots) { bot ->
                                FeatureCard(bot.name, "${bot.elo} Elo")
                            }
                        }
                    }

                    "Analiz" -> {
                        Text(
                            "Hamle Analizi",
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                        FeatureCard("Ücretsiz Analiz", "Satranç analiz sistemi yakında.")
                    }

                    "Bulmacalar" -> {
                        Text(
                            "Satranç Bulmacaları",
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                        FeatureCard("Günlük Bulmaca", "Bulmaca sistemi yakında.")
                    }

                    "Hesap" -> {
                        Text(
                            "Mechess Hesabı",
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                        FeatureCard("Kullanıcı Hesabı", "Kayıt sistemi yakında.")
                    }
                }
            }
        }
    }
}

@Composable
fun FeatureCard(title: String, description: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardBackground
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                title,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                description,
                color = Color.LightGray,
                fontSize = 14.sp
            )
        }
    }
}
