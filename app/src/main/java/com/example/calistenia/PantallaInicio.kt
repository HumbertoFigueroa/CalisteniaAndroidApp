package com.example.calistenia

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Colores de la app
val AzulOscuro = Color(0xFF0D1B2A)
val AzulMedio = Color(0xFF1B2E4B)
val Naranja = Color(0xFFFF6B35)
val NaranjaClaro = Color(0xFFFF8C5A)
val Blanco = Color(0xFFFFFFFF)
val GrisClaro = Color(0xFFF0F4F8)
val TextoSecundario = Color(0xFF8899AA)

@Composable
fun PantallaInicio(viewModel: RutinaViewModel? = null) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(GrisClaro)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // ── Header con gradiente ──
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(AzulOscuro, AzulMedio)
                        )
                    )
                    .padding(24.dp)
                    .padding(top = 16.dp)
            ) {
                Column {
                    Text(
                        text = "Buenos días 👋",
                        color = TextoSecundario,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "¡A entrenar!",
                        color = Blanco,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    // Stats rápidos
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        StatChip(
                            icono = Icons.Filled.Star,
                            valor = "3",
                            etiqueta = "Racha días",
                            modifier = Modifier.weight(1f)
                        )
                        StatChip(
                            icono = Icons.Filled.FitnessCenter,
                            valor = "12",
                            etiqueta = "Entrenamientos",
                            modifier = Modifier.weight(1f)
                        )
                        StatChip(
                            icono = Icons.Filled.Timer,
                            valor = "45m",
                            etiqueta = "Promedio",
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ── Entrenamiento del día ──
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Text(
                    text = "Entrenamiento de hoy",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AzulOscuro
                )

                Spacer(modifier = Modifier.height(12.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Blanco),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Full Body",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp,
                                    color = AzulOscuro
                                )
                                Text(
                                    text = "3 ejercicios · ~30 min",
                                    fontSize = 13.sp,
                                    color = TextoSecundario
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .background(Naranja),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.Filled.FitnessCenter,
                                    contentDescription = null,
                                    tint = Blanco,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        HorizontalDivider(color = GrisClaro)
                        Spacer(modifier = Modifier.height(16.dp))

                        // Ejercicios
                        EjercicioItem("Push-ups", "3 × 15", "Pectoral y tríceps")
                        EjercicioItem("Sentadillas", "3 × 20", "Cuádriceps y glúteos")
                        EjercicioItem("Plancha", "3 × 30 seg", "Core")

                        Spacer(modifier = Modifier.height(20.dp))

                        // Botón iniciar
                        Button(
                            onClick = { },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Naranja
                            )
                        ) {
                            Text(
                                text = "Iniciar entrenamiento",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Blanco
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // ── Accesos rápidos ──
                Text(
                    text = "Accesos rápidos",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AzulOscuro
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AccesoRapido(
                        titulo = "Biblioteca",
                        subtitulo = "125 ejercicios",
                        color = Color(0xFF4361EE),
                        modifier = Modifier.weight(1f)
                    )
                    AccesoRapido(
                        titulo = "Mis rutinas",
                        subtitulo = "Ver todas",
                        color = Color(0xFF7209B7),
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun StatChip(icono: ImageVector, valor: String, etiqueta: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White.copy(alpha = 0.1f))
            .padding(10.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icono, contentDescription = null, tint = Naranja, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text(valor, color = Blanco, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(etiqueta, color = TextoSecundario, fontSize = 10.sp)
        }
    }
}

@Composable
fun EjercicioItem(nombre: String, series: String, musculos: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(Naranja)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(nombre, fontWeight = FontWeight.Medium, fontSize = 15.sp, color = AzulOscuro)
            Text(musculos, fontSize = 12.sp, color = TextoSecundario)
        }
        Text(series, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Naranja)
    }
}

@Composable
fun AccesoRapido(titulo: String, subtitulo: String, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(80.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(titulo, color = Blanco, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text(subtitulo, color = Blanco.copy(alpha = 0.7f), fontSize = 12.sp)
        }
    }
}