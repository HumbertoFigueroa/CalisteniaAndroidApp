package com.example.calistenia

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PantallaOnBoarding(onCompletado: (PerfilUsuario) -> Unit) {
    var paso by remember { mutableStateOf(1) }
    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var objetivoSeleccionado by remember { mutableStateOf<Objetivo?>(null) }
    var diasSeleccionados by remember { mutableStateOf(3) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            repeat(3) { index ->
                Surface(
                    modifier = Modifier.weight(1f).height(4.dp),
                    shape = RoundedCornerShape(2.dp),
                    color = if (index < paso) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.surfaceVariant
                ) {}
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        when (paso) {
            1 -> {
                Text("¡Bienvenido! 👋", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text("Cuéntanos sobre ti para personalizar tu entrenamiento.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant)

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = peso, onValueChange = { peso = it },
                    label = { Text("Tu peso (kg)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth(), singleLine = true
                )
                OutlinedTextField(
                    value = altura, onValueChange = { altura = it },
                    label = { Text("Tu altura (metros, ej: 1.75)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth(), singleLine = true
                )

                val pesoF = peso.toFloatOrNull()
                val alturaF = altura.toFloatOrNull()
                if (pesoF != null && alturaF != null && alturaF > 0) {
                    val imc = pesoF / (alturaF * alturaF)
                    val categoria = when {
                        imc < 18.5 -> "Bajo peso"
                        imc < 25 -> "Peso normal ✅"
                        imc < 30 -> "Sobrepeso"
                        else -> "Obesidad"
                    }
                    Card(colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Tu IMC", fontWeight = FontWeight.Bold)
                            Text("%.1f".format(imc), fontSize = 32.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary)
                            Text(categoria)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { paso = 2 },
                    enabled = peso.toFloatOrNull() != null && altura.toFloatOrNull() != null,
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp)
                ) { Text("Continuar", fontSize = 16.sp) }
            }

            2 -> {
                Text("¿Cuál es tu objetivo? 🎯", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text("Generaremos una rutina personalizada para ti.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant)

                Spacer(modifier = Modifier.height(8.dp))

                Objetivo.entries.forEach { objetivo ->
                    val seleccionado = objetivoSeleccionado == objetivo
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (seleccionado)
                                MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.surface),
                        onClick = { objetivoSeleccionado = objetivo }
                    ) {
                        Row(modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            RadioButton(selected = seleccionado,
                                onClick = { objetivoSeleccionado = objetivo })
                            Column(modifier = Modifier.padding(start = 8.dp)) {
                                Text(objetivo.titulo, fontWeight = FontWeight.Bold)
                                Text(objetivo.descripcion, fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { paso = 3 },
                    enabled = objetivoSeleccionado != null,
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp)
                ) { Text("Continuar", fontSize = 16.sp) }
            }

            3 -> {
                Text("¿Cuántos días entrenas? 📅", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text("Organizaremos tu semana de entrenamiento.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant)

                Spacer(modifier = Modifier.height(24.dp))

                Text("$diasSeleccionados días por semana",
                    fontSize = 48.sp, fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.align(Alignment.CenterHorizontally))

                Slider(
                    value = diasSeleccionados.toFloat(),
                    onValueChange = { diasSeleccionados = it.toInt() },
                    valueRange = 1f..6f, steps = 4,
                    modifier = Modifier.fillMaxWidth()
                )

                Row(modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("1 día", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("6 días", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }

                Spacer(modifier = Modifier.height(16.dp))
                Card(colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                    Column(modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Resumen de tu perfil", fontWeight = FontWeight.Bold)
                        Text("⚖️ Peso: $peso kg · Altura: $altura m")
                        Text("🎯 Objetivo: ${objetivoSeleccionado?.titulo}")
                        Text("📅 Días: $diasSeleccionados por semana")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        onCompletado(PerfilUsuario(
                            peso = peso.toFloat(),
                            altura = altura.toFloat(),
                            objetivo = objetivoSeleccionado!!,
                            diasDisponibles = diasSeleccionados
                        ))
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp)
                ) { Text("¡Generar mi rutina! 💪", fontSize = 16.sp) }
            }
        }
    }
}