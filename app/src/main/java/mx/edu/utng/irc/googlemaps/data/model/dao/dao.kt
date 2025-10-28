package mx.edu.utng.irc.googlemaps.data.model.dao



import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import mx.edu.utng.irc.googlemaps.data.model.PlaceEntity

/**
 * Define todas las operaciones que podemos hacer con los lugares (CRUD y más).
 * Flow nos permite observar cambios en tiempo real (como un notificador automático) en las listas.
 */
@Dao
interface PlaceDao {

    // ------------------- OPERACIONES DE LECTURA (READ) -------------------

    /**
     * Obtener todos los lugares, ordenados por fecha de creación (los más recientes primero).
     * El uso de Flow permite a la UI observar los cambios automáticamente.
     */
    @Query("SELECT * FROM places ORDER BY createdAt DESC")
    fun getAllPlaces(): Flow<List<PlaceEntity>>

    /**
     * Obtener lugares por categoría específica.
     * Ejemplo: Solo mostrar iglesias o solo museos.
     */
    @Query("SELECT * FROM places WHERE category = :category ORDER BY name ASC")
    fun getPlacesByCategory(category: String): Flow<List<PlaceEntity>>

    /**
     * Buscar un lugar específico por ID (operación de un solo uso).
     */
    @Query("SELECT * FROM places WHERE id = :placeId")
    suspend fun getPlaceById(placeId: Int): PlaceEntity?

    // ------------------- OPERACIONES DE ESCRITURA (CREATE, UPDATE, DELETE) -------------------

    /**
     * Insertar un nuevo lugar en la base de datos.
     * Si hay un conflicto (ej. el mismo ID), reemplaza el registro existente.
     * @return el ID del lugar insertado.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlace(place: PlaceEntity): Long

    /**
     * Actualizar un lugar existente.
     * Útil para editar nombre, descripción, coordenadas, etc.
     */
    @Update
    suspend fun updatePlace(place: PlaceEntity)

    /**
     * Eliminar un lugar específico.
     */
    @Delete
    suspend fun deletePlace(place: PlaceEntity)

    /**
     * Eliminar todos los lugares de la tabla 'places'.
     */
    @Query("DELETE FROM places")
    suspend fun deleteAllPlaces()

    /**
     * Actualiza solo el estado de favorito de un lugar específico.
     * Operación más eficiente que actualizar todo el objeto PlaceEntity.
     */
    @Query("UPDATE places SET isFavorite = :isFavorite WHERE id = :placeId")
    suspend fun updateFavoriteStatus(placeId: Int, isFavorite: Boolean)
}
