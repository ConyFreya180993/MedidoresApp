package com.example.medidoresapp.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.medidoresapp.model.Medicion
import kotlinx.coroutines.flow.Flow

/**
 * DAO (Data Access Object): Define cómo interactuamos con la BD.
 * Usamos 'suspend' para que las operaciones pesadas no bloqueen la pantalla.
 */
@Dao
interface MedicionDao {

    // Obtener todas las mediciones (Usamos Flow para que la lista se actualice sola)
    @Query("SELECT * FROM tabla_mediciones ORDER BY id DESC")
    fun obtenerTodas(): Flow<List<Medicion>>

    // Insertar una nueva medición
    @Insert
    suspend fun insertar(medicion: Medicion)

    // Eliminar una medición
    @Delete
    suspend fun eliminar(medicion: Medicion)

    // Si necesitas buscar una específica por ID (opcional para el examen)
    @Query("SELECT * FROM tabla_mediciones WHERE id = :id")
    suspend fun obtenerPorId(id: Int): Medicion?
}
