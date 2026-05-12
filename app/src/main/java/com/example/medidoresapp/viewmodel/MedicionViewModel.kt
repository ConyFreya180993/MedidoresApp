package com.example.medidoresapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.medidoresapp.model.Medicion
import com.example.medidoresapp.repository.MedicionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

/**
 * VIEWMODEL: El intermediario entre la UI (Compose) y los datos (Repository).
 * Mantiene el estado de la interfaz y sobrevive a cambios de configuración.
 */
class MedicionViewModel(private val repository: MedicionRepository) : ViewModel() {

    // Esta variable es la que "observará" tu LazyColumn en la pantalla
    val mediciones: Flow<List<Medicion>> = repository.todasLasMediciones

    /**
     * Función para agregar una nueva medición desde el formulario.
     * Usamos viewModelScope.launch para que se ejecute en un hilo secundario.
     */
    fun agregarMedicion(nombre: String, valor: Int, fecha: String, tipo: String) {
        viewModelScope.launch {
            val nueva = Medicion(
                nombreMedidor = nombre,
                valorMedicion = valor,
                fechaRegistro = fecha,
                tipoMedidor = tipo
            )
            repository.insertar(nueva)
        }
    }

    /**
     * Función para borrar una medición (por ejemplo, al deslizar o clickear un botón).
     */
    fun borrarMedicion(medicion: Medicion) {
        viewModelScope.launch {
            repository.eliminar(medicion)
        }
    }
}

/**
 * NOTA:
 * Este ViewModel sigue el patrón recomendado por Google en la guía oficial
 * de arquitectura de Android (Android Developers).
 *
 * Ventajas:
 * - Mantiene el estado de la interfaz y sobrevive a cambios de configuración
 *   (por ejemplo, rotación de pantalla).
 * - La UI observa directamente los datos expuestos aquí, sin preocuparse de
 *   cómo se obtienen o gestionan.
 *
 * Fuente:
 * - Android Developers: "Guide to app architecture"
 *   https://developer.android.com/topic/architecture
 */
