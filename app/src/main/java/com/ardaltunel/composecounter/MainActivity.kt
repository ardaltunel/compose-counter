package com.ardaltunel.composecounter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class AppScreen {
    Home,
    Counter
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Scaffold(
                modifier = Modifier.fillMaxSize()
            ) { innerPadding ->
                MyApp(
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}

@Composable
fun MyApp(modifier: Modifier = Modifier) {
    val currentScreenState = remember { mutableStateOf(AppScreen.Home) }

    Surface(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF7F2FF)),
        color = Color(0xFFF7F2FF)
    ) {
        when (currentScreenState.value) {
            AppScreen.Home -> HomeScreen(
                onNavigateToCounter = { currentScreenState.value = AppScreen.Counter }
            )

            AppScreen.Counter -> CounterScreen(
                onBack = { currentScreenState.value = AppScreen.Home }
            )
        }
    }
}

@Composable
fun HomeScreen(
    onNavigateToCounter: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Mobil Programlama Temelleri",
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            textAlign = TextAlign.Center
        )

        Text(
            text =
                "Arda Altunel\n" +
                        "Mobil Teknolojileri\n" +
                        "25MY93004\n\n" +
                        "Bu uygulamada sayaç ekranına geçerek artırma, azaltma ve sıfırlama işlemlerini deneyebilirsin.",
            fontSize = 16.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 40.dp),
            textAlign = TextAlign.Center
        )

        Button(
            onClick = onNavigateToCounter,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(26.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF6750A4),
                contentColor = Color.White
            )
        ) {
            Text(
                text = "Sayaç Ekranına Git",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun CounterScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit
) {
    val countState = remember { mutableIntStateOf(0) }
    val count = countState.intValue

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Sayaç Ekranı",
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            textAlign = TextAlign.Center
        )

        Text(
            text = "Sayaç Değeri: $count",
            fontSize = 20.sp,
            modifier = Modifier
                .padding(bottom = 28.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { countState.intValue++ },
                shape = RoundedCornerShape(20.dp)
            ) {
                Text("Arttır")
            }

            Button(
                onClick = {
                    if (countState.intValue > 0) {
                        countState.intValue--
                    }
                },
                shape = RoundedCornerShape(20.dp)
            ) {
                Text("Azalt")
            }

            Button(
                onClick = { countState.intValue = 0 },
                shape = RoundedCornerShape(20.dp)
            ) {
                Text("Sıfırla")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFCCC2DC),
                contentColor = Color(0xFF21005D)
            )
        ) {
            Text(text = "Geri Dön")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        MyApp(
            modifier = Modifier.padding(innerPadding)
        )
    }
}
