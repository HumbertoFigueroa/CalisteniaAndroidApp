package com.example.calistenia

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun PantallaProgreso(viewModel: RutinaViewModel) {
    val totalSesiones by viewModel.totalSesiones
    val totalMinutos by viewModel.totalMinutos
    val sesionesEstaSemana by viewModel.sesionesEstaSemana
    val sesiones = viewModel.sesiones
    val perfil by viewModel.perfil

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GrisClaro)
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(AzulOscuro)
                .padding(horizontal = 24.dp, vertical = 20.dp)
                .padding(top = 8.dp)
        ) {
            Column {
                Text("Progreso 📈", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Blanco)
                Text("Tu historial de entrenamientos", fontSize = 13.sp, color = TextoSecundario)
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // Stats principales
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatCardGrande("$totalSesiones", "Sesiones\ntotales", Naranja, Modifier.weight(1f))
                    StatCardGrande("$sesionesEstaSemana", "Esta\nsemana", Color(0xFF4361EE), Modifier.weight(1f))
                    StatCardGrande("${totalMinutos}m", "Minutos\ntotales", Color(0xFF7209B7), Modifier.weight(1f))
                }
            }

            // Perfil del usuario
            perfil?.let { p ->
                item {
                    val imc = p.peso / (p.altura * p.altura)
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Blanco),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Tu perfil", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AzulOscuro)
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                DatoPerfilItem("⚖️", "${p.peso}kg", "Peso")
                                DatoPerfilItem("📏", "${p.altura}m", "Altura")
                                DatoPerfilItem("🎯", "%.1f".format(imc), "IMC")
                                DatoPerfilItem("📅", "${p.diasDisponibles}d", "Días/sem")
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color(0xFFF0F4FF))
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    "🎯 Objetivo: ${p.objetivo.titulo}",
                                    fontSize = 13.sp,
                                    color = Color(0xFF4361EE),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Historial de sesiones
            item {
                Text(
                    "Historial de sesiones",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AzulOscuro
                )
            }

            if (sesiones.isEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Blanco)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("🏃", fontSize = 40.sp)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    "Aún no hay sesiones",
                                    fontWeight = FontWeight.Bold,
                                    color = AzulOscuro
                                )
                                Text(
                                    "Completa tu primer entrenamiento",
                                    fontSize = 13.sp,
                                    color = TextoSecundario
                                )
                            }
                        }
                    }
                }
            } else {
                items(sesiones) { sesion ->
                    TarjetaSesion(sesion)
                }
            }

            // Botón para registrar sesión de prueba
            item {
                Spacer(modifier = Modifier.height(4.dp))
                if (viewModel.rutinas.isNotEmpty()) {
                    Button(
                        onClick = {
                            val rutina = viewModel.rutinas.first()
                            viewModel.registrarSesion(
                                rutinaId = rutina.id,
                                rutinaNombre = rutina.nombre,
                                duracionMinutos = (20..60).random(),
                                ejerciciosCompletados = rutina.ejercicios.size
                            )
                        },
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Naranja)
                    ) {
                        Text("✅ Registrar sesión completada", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun StatCardGrande(valor: String, etiqueta: String, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(valor, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Blanco)
            Spacer(modifier = Modifier.height(4.dp))
            Text(etiqueta, fontSize = 11.sp, color = Blanco.copy(alpha = 0.8f))
        }
    }
}

@Composable
fun DatoPerfilItem(emoji: String, valor: String, etiqueta: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(emoji, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(4.dp))
        Text(valor, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = AzulOscuro)
        Text(etiqueta, fontSize = 11.sp, color = TextoSecundario)
    }
}

@Composable
fun TarjetaSesion(sesion: Sesion) {
    val fecha = SimpleDateFormat("dd MMM yyyy · HH:mm", Locale("es")).format(Date(sesion.fecha))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Blanco),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFFF0E8)),
                contentAlignment = Alignment.Center
            ) {
                Text("✅", fontSize = 22.sp)
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(sesion.rutinaNombre, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = AzulOscuro)
                Text(fecha, fontSize = 12.sp, color = TextoSecundario)
            }

            Column(horizontalAlignment = Alignment.End) {
                Text("${sesion.duracionMinutos} min", fontWeight = FontWeight.Bold, color = Naranja, fontSize = 14.sp)
                Text("${sesion.ejerciciosCompletados} ejerc.", fontSize = 11.sp, color = TextoSecundario)
            }
        }
    }
}