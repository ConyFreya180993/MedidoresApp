package com.example.medidoresapp.repository

import com.example.medidoresapp.dao.MedicionDao
import com.example.medidoresapp.model.Medicion
import kotlinx.coroutines.flow.Flow

/**
 * REPOSITORY: Actúa como mediador entre el DAO y el ViewModel.
 * Es una buena práctica para separar de dónde vienen los datos.
 */
class MedicionRepository(private val medicionDao: MedicionDao) {

    // Traer la lista de mediciones
    val todasLasMediciones: Flow<List<Medicion>> = medicionDao.obtenerTodas()

    // Operación para insertar
    suspend fun insertar(medicion: Medicion) {
        medicionDao.insertar(medicion)
    }

    // Operación para borrar
    suspend fun eliminar(medicion: Medicion) {
        medicionDao.eliminar(medicion)
    }
}

/**
 * NOTA:
 * Este Repository sigue el patrón recomendado por Google en la guía oficial
 * de arquitectura de Android (Android Developers).
 *
 * Ventajas:
 * - La UI (ViewModel/Compose) no interactúa directamente con Room.
 * - Si mañana cambiamos la base de datos local por una API en internet,
 *   solo habría que modificar este Repository y no toda la aplicación.
 *
 * Fuente:
 * - Android Developers: "Guide to app architecture"
 *   https://developer.android.com/topic/architecture
 * - Android Architecture Samples (Google GitHub)
 *   https://github.com/android/architecture-samples
 */


