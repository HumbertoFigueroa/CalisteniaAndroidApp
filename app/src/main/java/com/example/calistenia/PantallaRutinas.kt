package com.example.calistenia

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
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
fun PantallaRutinas(viewModel: RutinaViewModel) {
    var mostrarDialogo by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(GrisClaro)
            .padding(bottom = 120.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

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
                        text = "Mis Rutinas 🏋️",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = Blanco
                    )
                    Text(
                        text = "${viewModel.rutinas.size} rutinas guardadas",
                        fontSize = 13.sp,
                        color = TextoSecundario
                    )
                }
            }

            if (viewModel.rutinas.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("💪", fontSize = 48.sp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            "Aún no tienes rutinas",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = AzulOscuro
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            "Toca + para crear tu primera rutina",
                            color = TextoSecundario,
                            fontSize = 14.sp
                        )
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(viewModel.rutinas) { rutina ->
                        TarjetaRutinaMejorada(
                            rutina = rutina,
                            onEliminar = { viewModel.eliminarRutina(rutina.id) }
                        )
                    }
                }
            }
        }

        // Botón flotante
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp)
                .size(56.dp)
                .clip(CircleShape)
                .background(Naranja)
                .clickable { mostrarDialogo = true },
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Crear", tint = Blanco)
        }
    }

    if (mostrarDialogo) {
        DialogCrearRutina(
            onConfirmar = { nombre, descripcion, ejercicios ->
                viewModel.agregarRutina(nombre, descripcion, ejercicios)
                mostrarDialogo = false
            },
            onCancelar = { mostrarDialogo = false }
        )
    }
}

@Composable
fun TarjetaRutinaMejorada(rutina: Rutina, onEliminar: () -> Unit) {
    var expandida by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expandida = !expandida },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Blanco),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Icono
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFF0F4FF)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🏋️", fontSize = 22.sp)
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        rutina.nombre,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = AzulOscuro
                    )
                    if (rutina.descripcion.isNotEmpty()) {
                        Text(
                            rutina.descripcion,
                            fontSize = 12.sp,
                            color = TextoSecundario,
                            maxLines = 1
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color(0xFFF0F4FF))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            "${rutina.ejercicios.size} ejercicios",
                            fontSize = 11.sp,
                            color = Color(0xFF4361EE),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                IconButton(onClick = onEliminar) {
                    Icon(
                        Icons.Filled.Delete,
                        contentDescription = "Eliminar",
                        tint = Color(0xFFE57373)
                    )
                }
            }

            if (expandida) {
                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = GrisClaro)
                Spacer(modifier = Modifier.height(12.dp))

                rutina.ejercicios.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(Naranja)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            item.ejercicio.nombre,
                            fontSize = 14.sp,
                            color = AzulOscuro,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            if (item.segundos > 0) "${item.series} × ${item.segundos}seg"
                            else "${item.series} × ${item.repeticiones}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Naranja
                        )
                    }
                }
            }
        }
    }
}
@Composable
fun DialogCrearRutina(
    onConfirmar: (String, String, List<EjercicioEnRutina>) -> Unit,
    onCancelar: () -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var ejerciciosAgregados by remember { mutableStateOf<List<EjercicioEnRutina>>(emptyList()) }
    var mostrarSelectorEjercicio by remember { mutableStateOf(false) }

    if (mostrarSelectorEjercicio) {
        DialogSelectorEjercicio(
            onSeleccionar = { ejercicio, series, reps ->
                ejerciciosAgregados = ejerciciosAgregados + EjercicioEnRutina(ejercicio, series, reps)
                mostrarSelectorEjercicio = false
            },
            onCancelar = { mostrarSelectorEjercicio = false }
        )
    } else {
        AlertDialog(
            onDismissRequest = onCancelar,
            title = { Text("Nueva rutina") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = nombre,
                        onValueChange = { nombre = it },
                        label = { Text("Nombre de la rutina") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = descripcion,
                        onValueChange = { descripcion = it },
                        label = { Text("Descripción (opcional)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (ejerciciosAgregados.isNotEmpty()) {
                        Text("Ejercicios:", fontWeight = FontWeight.Bold)
                        ejerciciosAgregados.forEach { item ->
                            Text("• ${item.ejercicio.nombre} — ${item.series}×${item.repeticiones}",
                                fontSize = 13.sp)
                        }
                    }
                    OutlinedButton(
                        onClick = { mostrarSelectorEjercicio = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Filled.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Agregar ejercicio")
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { onConfirmar(nombre, descripcion, ejerciciosAgregados) },
                    enabled = nombre.isNotEmpty() && ejerciciosAgregados.isNotEmpty(),
                    colors = ButtonDefaults.buttonColors(containerColor = Naranja)
                ) { Text("Guardar") }
            },
            dismissButton = {
                TextButton(onClick = onCancelar) { Text("Cancelar") }
            }
        )
    }
}

@Composable
fun DialogSelectorEjercicio(
    onSeleccionar: (Ejercicio, Int, Int) -> Unit,
    onCancelar: () -> Unit
) {
    var busqueda by remember { mutableStateOf("") }
    var series by remember { mutableStateOf("3") }
    var repeticiones by remember { mutableStateOf("10") }
    var ejercicioSeleccionado by remember { mutableStateOf<Ejercicio?>(null) }

    val ejerciciosFiltrados = remember(busqueda) {
        if (busqueda.isEmpty()) BibliotecaEjercicios.todos.take(20)
        else BibliotecaEjercicios.todos.filter {
            it.nombre.contains(busqueda, ignoreCase = true)
        }
    }

    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text("Seleccionar ejercicio") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = busqueda,
                    onValueChange = { busqueda = it },
                    label = { Text("Buscar ejercicio") },
                    modifier = Modifier.fillMaxWidth()
                )
                LazyColumn(modifier = Modifier.height(200.dp)) {
                    items(ejerciciosFiltrados) { ejercicio ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { ejercicioSeleccionado = ejercicio }
                                .padding(vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = ejercicioSeleccionado == ejercicio,
                                onClick = { ejercicioSeleccionado = ejercicio }
                            )
                            Column {
                                Text(ejercicio.nombre, fontSize = 14.sp)
                                Text(
                                    "💪".repeat(ejercicio.dificultad) + " · " + ejercicio.bloque,
                                    fontSize = 11.sp,
                                    color = TextoSecundario
                                )
                            }
                        }
                    }
                }
                if (ejercicioSeleccionado != null) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = series,
                            onValueChange = { series = it },
                            label = { Text("Series") },
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = repeticiones,
                            onValueChange = { repeticiones = it },
                            label = { Text("Reps") },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    ejercicioSeleccionado?.let {
                        onSeleccionar(it, series.toIntOrNull() ?: 3, repeticiones.toIntOrNull() ?: 10)
                    }
                },
                enabled = ejercicioSeleccionado != null,
                colors = ButtonDefaults.buttonColors(containerColor = Naranja)
            ) { Text("Agregar") }
        },
        dismissButton = {
            TextButton(onClick = onCancelar) { Text("Cancelar") }
        }
    )
}