package com.example.medidoresapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * ENTIDAD: Define la estructura de la tabla en SQLite.
 * Cada instancia de esta clase será una fila en la  base de datos.
 */
@Entity(tableName = "tabla_mediciones")
data class Medicion(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,                // El ID se genera solo para no repetir registros

    val nombreMedidor: String,      // Ej: "Medidor de Agua", "Luz cocina"
    val valorMedicion: Int,         // El valor marcado (usamos Int si son números enteros)
    val fechaRegistro: String,      // Fecha en formato texto (ej: "2024-05-08")
    val tipoMedidor: String         // Para clasificar: "Agua", "Luz" o "Gas"
)
