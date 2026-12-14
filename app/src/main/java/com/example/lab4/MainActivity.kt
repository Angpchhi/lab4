package com.example.lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab4.ui.theme.Lab4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab4Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Variant9Screen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Variant9Screen(modifier: Modifier = Modifier) {
    var inputN by remember { mutableStateOf("") }
    var resultText by remember { mutableStateOf("") }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = inputN,
            onValueChange = {
                inputN = it
                resultText = "" // сбрасываем старый результат при изменении ввода
            },
            label = { Text("Введите натуральное число n") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val n = inputN.toIntOrNull()
                if (n == null || n <= 0) {
                    resultText = "Ошибка: введите натуральное число больше 0"
                } else {
                    // Считаем факториал n! циклом for
                    var fact = java.math.BigInteger.ONE
                    for (i in 2..n) {
                        fact = fact.multiply(java.math.BigInteger.valueOf(i.toLong()))
                    }

                    // Ищем три последовательных числа циклом while
                    var low = java.math.BigInteger.ONE
                    var high = fact
                    var foundK: java.math.BigInteger? = null

                    while (low <= high) {
                        val mid = low.add(high).divide(java.math.BigInteger.valueOf(2))
                        val product = mid
                            .multiply(mid.add(java.math.BigInteger.ONE))
                            .multiply(mid.add(java.math.BigInteger.valueOf(2)))

                        if (product == fact) {
                            foundK = mid
                            break // нашли — прерываем цикл
                        } else if (product < fact) {
                            low = mid.add(java.math.BigInteger.ONE)
                        } else {
                            high = mid.subtract(java.math.BigInteger.ONE)
                        }
                    }

                    // Выводим факториал и результат проверки
                    resultText = if (foundK != null) {
                        val k = foundK
                        "$n! = $fact\nМожно: $k * ${k + java.math.BigInteger.ONE} * ${k + java.math.BigInteger.valueOf(2)}"
                    } else {
                        "n! = $fact\nНельзя"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Проверить")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = resultText, fontSize = 20.sp)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Variant9Preview() {
    Lab4Theme {
        Variant9Screen()
    }
}