package mx.edu.utng.irc.googlemaps.data.model.repository


import kotlinx.coroutines.flow.Flow
import mx.edu.utng.irc.googlemaps.data.model.PlaceEntity
import mx.edu.utng.irc.googlemaps.data.model.dao.PlaceDao


/**
 * Repositorio que maneja todas las operaciones de datos de los lugares turísticos.
 * Separa la lógica de acceso a datos (DAO) de la capa de negocio (ViewModel/UI).
 * * @param placeDao El objeto de acceso a datos inyectado.
 */
class PlaceRepository @Inject constructor(private val placeDao: PlaceDao) {

    // ------------------- OPERACIONES DE LECTURA (READ) -------------------

    /**
     * Devuelve un Flow de todos los lugares, que se actualiza automáticamente
     * cuando la base de datos cambia.
     */
    val allPlaces: Flow<List<PlaceEntity>> = placeDao.getAllPlaces()

    /**
     * Obtiene un Flow de lugares filtrados por una categoría específica.
     */
    fun getPlacesByCategory(category: String): Flow<List<PlaceEntity>> {
        return placeDao.getPlacesByCategory(category)
    }

    /**
     * Busca un lugar específico por su ID.
     */
    suspend fun getPlaceById(id: Int): PlaceEntity? {
        return placeDao.getPlaceById(id)
    }

    // ------------------- OPERACIONES DE ESCRITURA (CUD) -------------------

    /**
     * Inserta un nuevo lugar en la base de datos.
     * @return El ID del lugar insertado.
     */
    suspend fun insertPlace(place: PlaceEntity): Long {
        return placeDao.insertPlace(place)
    }

    /**
     * Actualiza un lugar existente.
     */
    suspend fun updatePlace(place: PlaceEntity) {
        placeDao.updatePlace(place)
    }

    /**
     * Elimina un lugar de la base de datos.
     */
    suspend fun deletePlace(place: PlaceEntity) {
        placeDao.deletePlace(place)
    }

    /**
     * Cambia el estado de 'Favorito' de un lugar por su ID.
     */
    suspend fun toggleFavorite(placeId: Int, currentStatus: Boolean) {
        // Invierte el estado actual y lo actualiza en la base de datos.
        placeDao.updateFavoriteStatus(placeId, !currentStatus)
    }

    // ------------------- DATOS INICIALES -------------------

    /**
     * Inserta lugares turísticos predeterminados de Dolores Hidalgo si la DB está vacía.
     * Se ejecuta la primera vez que se abre la app.
     */
    suspend fun insertDefaultPlaces() {
        val defaultPlaces = listOf(
            PlaceEntity(
                name = "Parroquia de Nuestra Señora de los Dolores",
                description = "Emblemático templo donde Miguel Hidalgo dio el Grito de Independencia, marcando el inicio de la Guerra de Independencia de México.",
                latitude = 21.1558,
                longitude = -100.9314,
                category = "Iglesia",
                markerColor = "#FF6B35" // Naranja
            ),
            PlaceEntity(
                name = "Casa de Don Miguel Hidalgo",
                description = "Museo histórico ubicado en la antigua casa de Miguel Hidalgo, el Padre de la Patria, con exposiciones sobre su vida.",
                latitude = 21.1565,
                longitude = -100.9320,
                category = "Museo",
                markerColor = "#4ECDC4" // Turquesa
            ),
            PlaceEntity(
                name = "Plaza Principal",
                description = "Corazón del municipio y punto de encuentro, rodeado de heladerías artesanales y arquitectura colonial.",
                latitude = 21.1560,
                longitude = -100.9318,
                category = "Plaza",
                markerColor = "#95E1D3" // Menta
            ),
            PlaceEntity(
                name = "Museo de la Independencia Nacional",
                description = "Edificio histórico que alberga exposiciones sobre el movimiento de 1810 y el proceso de emancipación.",
                latitude = 21.1562,
                longitude = -100.9325,
                category = "Museo",
                markerColor = "#4ECDC4" // Turquesa
            ),
            PlaceEntity(
                name = "Mercado de Artesanías",
                description = "Lugar ideal para encontrar la famosa Talavera y cerámica de Dolores Hidalgo.",
                latitude = 21.1570,
                longitude = -100.9300,
                category = "Compras",
                markerColor = "#FA4A4F" // Rojo/Fucsia
            )
        )
        // Insertar cada lugar en la base de datos
        defaultPlaces.forEach { place ->
            placeDao.insertPlace(place)
        }
    }
}

annotation class Inject
