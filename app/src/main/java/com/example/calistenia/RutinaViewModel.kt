package com.example.calistenia

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.Calendar

class RutinaViewModel(application: Application) : AndroidViewModel(application) {

    private val db = CalisteniaDatabase.obtener(application)
    private val rutinaDao = db.rutinaDao()
    private val ejercicioDao = db.ejercicioRutinaDao()
    private val perfilDao = db.perfilDao()
    private val sesionDao = db.sesionDao()

    val rutinas = mutableStateListOf<Rutina>()
    val sesiones = mutableStateListOf<Sesion>()
    var perfil = mutableStateOf<PerfilUsuario?>(null)
    var onboardingCompletado = mutableStateOf(false)

    // Stats calculados
    var totalSesiones = mutableStateOf(0)
    var totalMinutos = mutableStateOf(0)
    var sesionesEstaSemana = mutableStateOf(0)

    init {
        viewModelScope.launch {
            // Cargar perfil
            val perfilGuardado = perfilDao.obtenerPerfil()
            if (perfilGuardado != null) {
                perfil.value = PerfilUsuario(
                    peso = perfilGuardado.peso,
                    altura = perfilGuardado.altura,
                    objetivo = Objetivo.valueOf(perfilGuardado.objetivo),
                    diasDisponibles = perfilGuardado.diasDisponibles
                )
                onboardingCompletado.value = true
            }

            // Cargar rutinas
            rutinaDao.obtenerTodas().collectLatest { lista ->
                rutinas.clear()
                lista.forEach { rutinaEntity ->
                    val ejerciciosEntity = ejercicioDao.obtenerEjercicios(rutinaEntity.id)
                    val ejercicios = ejerciciosEntity.map { e ->
                        val ejercicio = BibliotecaEjercicios.todos.firstOrNull {
                            it.nombre == e.ejercicioNombre
                        } ?: BibliotecaEjercicios.todos.first()
                        EjercicioEnRutina(ejercicio, e.series, e.repeticiones, e.segundos)
                    }
                    rutinas.add(Rutina(rutinaEntity.id, rutinaEntity.nombre, rutinaEntity.descripcion, ejercicios))
                }
            }
        }

        viewModelScope.launch {
            // Cargar sesiones
            sesionDao.obtenerTodas().collectLatest { lista ->
                sesiones.clear()
                lista.forEach { s ->
                    sesiones.add(Sesion(s.id, s.fecha, s.rutinaId, s.rutinaNombre, s.duracionMinutos, s.ejerciciosCompletados))
                }
                // Actualizar stats
                totalSesiones.value = sesionDao.totalSesiones()
                totalMinutos.value = sesionDao.totalMinutos()?.toInt() ?: 0
                val inicioSemana = Calendar.getInstance().apply {
                    set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)
                    set(Calendar.HOUR_OF_DAY, 0)
                    set(Calendar.MINUTE, 0)
                }.timeInMillis
                sesionesEstaSemana.value = sesionDao.sesionesDesde(inicioSemana)
            }
        }
    }

    fun completarOnboarding(perfilUsuario: PerfilUsuario) {
        perfil.value = perfilUsuario
        onboardingCompletado.value = true
        viewModelScope.launch {
            perfilDao.guardarPerfil(
                PerfilEntity(
                    peso = perfilUsuario.peso,
                    altura = perfilUsuario.altura,
                    objetivo = perfilUsuario.objetivo.name,
                    diasDisponibles = perfilUsuario.diasDisponibles
                )
            )
            val rutinasGeneradas = GeneradorRutinas.generarRutinaSemanal(perfilUsuario)
            rutinasGeneradas.forEach { rutina ->
                guardarRutinaEnDB(rutina.nombre, rutina.descripcion, rutina.ejercicios)
            }
        }
    }

    fun registrarSesion(rutinaId: Int, rutinaNombre: String, duracionMinutos: Int, ejerciciosCompletados: Int) {
        viewModelScope.launch {
            sesionDao.insertar(
                SesionEntity(
                    fecha = System.currentTimeMillis(),
                    rutinaId = rutinaId,
                    rutinaNombre = rutinaNombre,
                    duracionMinutos = duracionMinutos,
                    ejerciciosCompletados = ejerciciosCompletados
                )
            )
        }
    }

    fun agregarRutina(nombre: String, descripcion: String, ejercicios: List<EjercicioEnRutina>) {
        viewModelScope.launch {
            guardarRutinaEnDB(nombre, descripcion, ejercicios)
        }
    }

    private suspend fun guardarRutinaEnDB(nombre: String, descripcion: String, ejercicios: List<EjercicioEnRutina>) {
        val rutinaId = rutinaDao.insertar(RutinaEntity(nombre = nombre, descripcion = descripcion))
        ejercicios.forEach { item ->
            ejercicioDao.insertar(
                EjercicioRutinaEntity(
                    rutinaId = rutinaId.toInt(),
                    ejercicioNombre = item.ejercicio.nombre,
                    ejercicioBloque = item.ejercicio.bloque,
                    series = item.series,
                    repeticiones = item.repeticiones,
                    segundos = item.segundos
                )
            )
        }
    }

    fun eliminarRutina(id: Int) {
        viewModelScope.launch {
            ejercicioDao.eliminarDeRutina(id)
            rutinaDao.eliminarPorId(id)
        }
    }
}