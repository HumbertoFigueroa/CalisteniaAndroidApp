package com.example.calistenia

import androidx.room.*
import androidx.sqlite.db.SupportSQLiteDatabase
import androidx.room.migration.Migration
import kotlinx.coroutines.flow.Flow

// ─── Entidades (tablas) ───────────────────────────────

@Entity(tableName = "perfil")
data class PerfilEntity(
    @PrimaryKey val id: Int = 1,
    val peso: Float,
    val altura: Float,
    val objetivo: String,
    val diasDisponibles: Int
)

@Entity(tableName = "rutinas")
data class RutinaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val descripcion: String
)

@Entity(tableName = "ejercicios_rutina")
data class EjercicioRutinaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val rutinaId: Int,
    val ejercicioNombre: String,
    val ejercicioBloque: String,
    val series: Int,
    val repeticiones: Int,
    val segundos: Int
)

@Entity(tableName = "sesiones")
data class SesionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val fecha: Long,
    val rutinaId: Int,
    val rutinaNombre: String,
    val duracionMinutos: Int,
    val ejerciciosCompletados: Int
)

// ─── DAOs (acceso a datos) ────────────────────────────

@Dao
interface PerfilDao {
    @Query("SELECT * FROM perfil WHERE id = 1")
    suspend fun obtenerPerfil(): PerfilEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarPerfil(perfil: PerfilEntity)
}

@Dao
interface RutinaDao {
    @Query("SELECT * FROM rutinas")
    fun obtenerTodas(): Flow<List<RutinaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(rutina: RutinaEntity): Long

    @Delete
    suspend fun eliminar(rutina: RutinaEntity)

    @Query("DELETE FROM rutinas WHERE id = :id")
    suspend fun eliminarPorId(id: Int)
}

@Dao
interface EjercicioRutinaDao {
    @Query("SELECT * FROM ejercicios_rutina WHERE rutinaId = :rutinaId")
    suspend fun obtenerEjercicios(rutinaId: Int): List<EjercicioRutinaEntity>

    @Insert
    suspend fun insertar(ejercicio: EjercicioRutinaEntity)

    @Query("DELETE FROM ejercicios_rutina WHERE rutinaId = :rutinaId")
    suspend fun eliminarDeRutina(rutinaId: Int)
}

@Dao
interface SesionDao {
    @Query("SELECT * FROM sesiones ORDER BY fecha DESC")
    fun obtenerTodas(): Flow<List<SesionEntity>>

    @Query("SELECT COUNT(*) FROM sesiones")
    suspend fun totalSesiones(): Int

    @Query("SELECT SUM(duracionMinutos) FROM sesiones")
    suspend fun totalMinutos(): Int?

    @Query("SELECT COUNT(*) FROM sesiones WHERE fecha >= :desde")
    suspend fun sesionesDesde(desde: Long): Int

    @Insert
    suspend fun insertar(sesion: SesionEntity)
}

// ─── Migración ────────────────────────────────────────

val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL(
            "CREATE TABLE IF NOT EXISTS sesiones (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL," +
                    "fecha INTEGER NOT NULL," +
                    "rutinaId INTEGER NOT NULL," +
                    "rutinaNombre TEXT NOT NULL," +
                    "duracionMinutos INTEGER NOT NULL," +
                    "ejerciciosCompletados INTEGER NOT NULL)"
        )
    }
}

// ─── Base de datos ────────────────────────────────────

@Database(
    entities = [
        PerfilEntity::class,
        RutinaEntity::class,
        EjercicioRutinaEntity::class,
        SesionEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class CalisteniaDatabase : RoomDatabase() {
    abstract fun perfilDao(): PerfilDao
    abstract fun rutinaDao(): RutinaDao
    abstract fun ejercicioRutinaDao(): EjercicioRutinaDao
    abstract fun sesionDao(): SesionDao

    companion object {
        @Volatile
        private var INSTANCE: CalisteniaDatabase? = null

        fun obtener(context: android.content.Context): CalisteniaDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    CalisteniaDatabase::class.java,
                    "calistenia_db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build().also { INSTANCE = it }
            }
        }
    }
}