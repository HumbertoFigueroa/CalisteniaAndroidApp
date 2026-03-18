package com.example.calistenia

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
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

@Composable
fun PantallaBiblioteca() {
    var bloqueSeleccionado by remember { mutableStateOf("Flexiones") }
    var nivelSeleccionado by remember { mutableStateOf(0) }

    val ejerciciosFiltrados = remember(bloqueSeleccionado, nivelSeleccionado) {
        if (nivelSeleccionado == 0)
            BibliotecaEjercicios.porBloque(bloqueSeleccionado)
        else
            BibliotecaEjercicios.porBloqueYDificultad(bloqueSeleccionado, nivelSeleccionado)
    }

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
                Text(
                    text = "Biblioteca 📚",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Blanco
                )
                Text(
                    text = "${BibliotecaEjercicios.todos.size} ejercicios disponibles",
                    fontSize = 13.sp,
                    color = TextoSecundario
                )
            }
        }

        // Filtro bloques
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(BibliotecaEjercicios.bloques) { bloque ->
                val seleccionado = bloqueSeleccionado == bloque
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (seleccionado) Naranja else Blanco)
                        .clickable { bloqueSeleccionado = bloque }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = bloque,
                        color = if (seleccionado) Blanco else AzulOscuro,
                        fontWeight = if (seleccionado) FontWeight.Bold else FontWeight.Normal,
                        fontSize = 14.sp
                    )
                }
            }
        }

        // Filtro dificultad
        LazyRow(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                NivelChip("Todos", nivelSeleccionado == 0) { nivelSeleccionado = 0 }
            }
            items(BibliotecaEjercicios.niveles.entries.toList()) { (nivel, nombre) ->
                NivelChip(nombre, nivelSeleccionado == nivel) { nivelSeleccionado = nivel }
            }
        }

        // Lista
        LazyColumn(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(ejerciciosFiltrados) { ejercicio ->
                TarjetaEjercicioMejorada(ejercicio)
            }
        }
    }
}

@Composable
fun NivelChip(texto: String, seleccionado: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (seleccionado) AzulMedio else Blanco)
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 6.dp)
    ) {
        Text(
            text = texto,
            color = if (seleccionado) Blanco else TextoSecundario,
            fontSize = 12.sp,
            fontWeight = if (seleccionado) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
fun TarjetaEjercicioMejorada(ejercicio: Ejercicio) {
    var expandido by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expandido = !expandido },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Blanco),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Número de dificultad
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(nivelColorFondo(ejercicio.dificultad)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${ejercicio.dificultad}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = nivelColorTexto(ejercicio.dificultad)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = ejercicio.nombre,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = AzulOscuro
                    )
                    Text(
                        text = ejercicio.musculos,
                        fontSize = 12.sp,
                        color = TextoSecundario
                    )
                }

                // Badge nivel
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(nivelColorFondo(ejercicio.dificultad))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = BibliotecaEjercicios.niveles[ejercicio.dificultad] ?: "",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = nivelColorTexto(ejercicio.dificultad)
                    )
                }
            }

            if (expandido) {
                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = GrisClaro)
                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = ejercicio.descripcion,
                    fontSize = 13.sp,
                    color = AzulOscuro,
                    lineHeight = 20.sp
                )

                if (ejercicio.progresionDe.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF4361EE))
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Viene de: ${ejercicio.progresionDe}",
                            fontSize = 12.sp,
                            color = Color(0xFF4361EE)
                        )
                    }
                }

                if (ejercicio.progresionPara.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(Naranja)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Progresa a: ${ejercicio.progresionPara}",
                            fontSize = 12.sp,
                            color = Naranja
                        )
                    }
                }
            }
        }
    }
}

fun nivelColorFondo(dificultad: Int): Color = when (dificultad) {
    1 -> Color(0xFFE8F5E9)
    2 -> Color(0xFFF1F8E9)
    3 -> Color(0xFFFFF8E1)
    4 -> Color(0xFFFFF3E0)
    5 -> Color(0xFFFFEBEE)
    else -> GrisClaro
}

fun nivelColorTexto(dificultad: Int): Color = when (dificultad) {
    1 -> Color(0xFF2E7D32)
    2 -> Color(0xFF558B2F)
    3 -> Color(0xFFF57F17)
    4 -> Color(0xFFE65100)
    5 -> Color(0xFFC62828)
    else -> TextoSecundario
}