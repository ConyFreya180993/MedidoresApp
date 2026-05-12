package com.example.medidoresapp.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.medidoresapp.model.Medicion
import com.example.medidoresapp.dao.MedicionDao

/**
 * DATABASE: La clase principal que expone la base de datos al resto de la app.
 * Definimos qué entidades contiene y la versión.
 */
@Database(entities = [Medicion::class], version = 1, exportSchema = false)
abstract class MedicionDatabase : RoomDatabase() {

    // Aquí conectamos el DAO
    abstract fun medicionDao(): MedicionDao

    companion object {
        @Volatile
        private var INSTANCE: MedicionDatabase? = null

        /**
         * Patrón Singleton: Asegura que solo exista UNA instancia de la base de datos
         * abierta en toda la aplicación para evitar errores de corrupción.
         */
        fun getDatabase(context: Context): MedicionDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MedicionDatabase::class.java,
                    "medidores_database" // Nombre del archivo físico
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}