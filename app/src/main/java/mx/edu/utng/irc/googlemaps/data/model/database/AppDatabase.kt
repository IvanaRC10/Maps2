package mx.edu.utng.irc.googlemaps.data.model.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import mx.edu.utng.irc.googlemaps.data.model.PlaceEntity
import mx.edu.utng.irc.googlemaps.data.model.dao.PlaceDao

/**
 * Base de datos principal de la aplicación Room.
 * Singleton: solo existe una instancia en toda la app (como un único archivo maestro).
 */
@Database(
    entities = [PlaceEntity::class],
    version = 1, // La versión actual de la base de datos
    exportSchema = false // Por ahora, la dejamos en false para no exportar el esquema JSON
)
abstract class AppDatabase : RoomDatabase() {

    /**
     * Define el acceso a la capa de datos (DAO) para los lugares.
     */
    abstract fun placeDao(): PlaceDao

    companion object {
        // @Volatile asegura que todos los threads vean la misma instancia
        // Esto es crucial para el patrón Singleton
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * Obtener o crear la base de datos (patrón Singleton).
         * @param context El contexto de la aplicación.
         * @return La única instancia de AppDatabase.
         */
        fun getDatabase(context: Context): AppDatabase {
            // Si la instancia ya existe, la devuelve
            return INSTANCE ?: synchronized(this) {
                // Si no existe, la crea dentro de un bloque sincronizado para seguridad de hilos
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "dolores_hidalgo_tourism_db" // Nombre del archivo de la base de datos
                )
                    .fallbackToDestructiveMigration() // Opción temporal: destruye y recrea la DB si la versión cambia
                    // NOTA: En una app de producción con datos reales, debes usar migraciones adecuadas.
                    .build()

                INSTANCE = instance
                // Devuelve la instancia recién creada
                instance
            }
        }
    }
}