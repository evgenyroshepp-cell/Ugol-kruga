package com.example.ugol_kruga

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.asin
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { UgolKrugaTheme { Surface { CalculatorScreen() } } }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen() {
    var hypotenuse by remember { mutableStateOf("") }
    var opposite by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var joke by remember { mutableStateOf("") }

    val jokes = listOf(
        "Угол найден. Оператор — нет.",
        "Гипотенуза длиннее катета. Как смена длиннее обеда.",
        "Если угол не сошёлся — виноват программист, а не станок.",
        "90 градусов — это не угол, это уже прямой намёк.",
        "Синус сошёлся с первого раза. Чудо. Запиши в журнал.",
        "Катет противолежит. Как и ты — противолежишь и не лезешь.",
        "Угол посчитан. Осталось объяснить это наладчику."
    )

    fun calculate() {
        val h = hypotenuse.toDoubleOrNull()
        val o = opposite.toDoubleOrNull()

        when {
            h == null || o == null -> {
                result = "Станок ругается: введи числа, а не буквы."
                joke = ""
            }
            h <= 0 || o <= 0 -> {
                result = "Станок ругается: отрицательная длина — это уже не геометрия."
                joke = ""
            }
            o > h -> {
                result = "Станок ругается: катет длиннее гипотенузы. Так не бывает даже в понедельник."
                joke = ""
            }
            else -> {
                val angleDeg = Math.toDegrees(asin(o / h))
                result = "Угол: ${angleDeg.roundToInt()}° (${String.format("%.2f", angleDeg)}°)"
                joke = jokes.random()
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "УГОЛ КРУГА",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            "Калькулятор для тех, кто помнит, что синус — это катет на гипотенузу, а не имя кота.",
            fontSize = 14.sp
        )

        OutlinedTextField(
            value = hypotenuse,
            onValueChange = { hypotenuse = it.filter { c -> c.isDigit() || c == '.' } },
            label = { Text("Гипотенуза, мм") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = opposite,
            onValueChange = { opposite = it.filter { c -> c.isDigit() || c == '.' } },
            label = { Text("Противолежащий катет, мм") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { calculate() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("СЧИТАТЬ (и не сломать станок)")
        }

        if (result.isNotEmpty()) {
            Text(
                result,
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
        }
        if (joke.isNotEmpty()) {
            Text(
                joke,
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.secondary
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text(
            "Если угол вышел 0° — ты ввёл ноль. Или это уже не треугольник, а точка.",
            fontSize = 12.sp
        )
    }
}

@Composable
fun UgolKrugaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(),
        content = content
    )
}