package com.example.calculator

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculadoraApp() {
    val calculadora = remember { Calculadora() }

    var input01 by rememberSaveable { mutableStateOf("") }
    var input02 by rememberSaveable { mutableStateOf("") }
    var resultado by rememberSaveable { mutableStateOf("0.0") }

    val roxoFundo = Color(0xFF1A132F)
    val roxoCard = Color(0xFF2A1E4A)
    val roxoBotao = Color(0xFF7C3AED)

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = roxoFundo
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            // RESULTADO
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = roxoCard)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                ) {
                    Text("Resultado", color = Color.LightGray)

                    Text(
                        text = resultado,
                        fontSize = 48.sp,
                        color = Color.White,
                        modifier = Modifier.align(Alignment.End)
                    )
                }
            }

            // INPUTS
            Card(
                colors = CardDefaults.cardColors(containerColor = roxoCard)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    OutlinedTextField(
                        value = input01,
                        onValueChange = { input01 = it },
                        label = { Text("Número 1") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = input02,
                        onValueChange = { input02 = it },
                        label = { Text("Número 2") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // BOTÕES
            Column {
                val ops = listOf("+", "-", "*", "/")

                ops.chunked(2).forEach { rowOps ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowOps.forEach { op ->
                            Button(
                                onClick = {
                                    try {
                                        val n1 = input01.toDoubleOrNull() ?: 0.0
                                        val n2 = input02.toDoubleOrNull() ?: 0.0

                                        calculadora.num01 = n1
                                        calculadora.num02 = n2

                                        resultado = when (op) {
                                            "+" -> calculadora.somar().toString()
                                            "-" -> calculadora.subtrair().toString()
                                            "*" -> calculadora.multiplicar().toString()
                                            "/" -> if (n2 == 0.0) "Erro: Div/0"
                                            else calculadora.dividir().toString()
                                            else -> "0.0"
                                        }
                                    } catch (e: Exception) {
                                        resultado = "Erro"
                                    }
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(70.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = roxoBotao)
                            ) {
                                Text(op, fontSize = 22.sp, color = Color.White)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        input01 = ""
                        input02 = ""
                        resultado = "0.0"
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) {
                    Text("Limpar", color = Color.White)
                }
            }
        }
    }
}