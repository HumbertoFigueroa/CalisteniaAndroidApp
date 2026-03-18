package com.example.calistenia

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Pantalla(val ruta: String, val titulo: String, val icono: ImageVector) {
    object Inicio : Pantalla("inicio", "Inicio", Icons.Filled.Home)
    object Biblioteca : Pantalla("biblioteca", "Biblioteca", Icons.Filled.List)
    object Rutinas : Pantalla("rutinas", "Rutinas", Icons.Filled.FitnessCenter)
    object Progreso : Pantalla("progreso", "Progreso", Icons.Filled.BarChart)
}

@Composable
fun AppNavegacion(viewModel: RutinaViewModel) {
    var pantallaActual by remember { mutableStateOf<Pantalla>(Pantalla.Inicio) }
    val pantallas = listOf(Pantalla.Inicio, Pantalla.Biblioteca, Pantalla.Rutinas, Pantalla.Progreso)

    Scaffold(
        bottomBar = {
            NavigationBar {
                pantallas.forEach { pantalla ->
                    NavigationBarItem(
                        selected = pantallaActual == pantalla,
                        onClick = { pantallaActual = pantalla },
                        icon = { Icon(pantalla.icono, contentDescription = pantalla.titulo) },
                        label = { Text(pantalla.titulo) }
                    )
                }
            }
        }
    ) { innerPadding ->
        when (pantallaActual) {
            Pantalla.Inicio -> PantallaInicio(viewModel)
            Pantalla.Biblioteca -> PantallaBiblioteca()
            Pantalla.Rutinas -> PantallaRutinas(viewModel)
            Pantalla.Progreso -> PantallaProgreso(viewModel)

        }
    }
}