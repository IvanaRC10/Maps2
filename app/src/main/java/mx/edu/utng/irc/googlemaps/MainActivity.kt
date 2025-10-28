package mx.edu.utng.irc.googlemaps

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow // Se añade para el ejemplo

// ====================================================================
// TODO: Define tu PlaceEntity real. Este es un placeholder.
data class PlaceEntity(
    val id: Int,
    val name: String,
    val isFavorite: Boolean = false,
    val category: String = "Otro",
    val createdAt: Long = System.currentTimeMillis()
)
// ====================================================================

// Asegúrate de que este sea un ViewModel
class YourViewModel(
    // TODO: Puedes inyectar un repositorio que proporcione 'places'
) : ViewModel() {

    // Simulación del Flow de lugares que alimentarías con tu Repositorio/DAO
    private val places: Flow<List<PlaceEntity>> = MutableStateFlow(
        listOf(
            PlaceEntity(1, "Cafetería", true, "Comida"),
            PlaceEntity(2, "Playa Sol", false, "Naturaleza"),
            PlaceEntity(3, "Museo", true, "Cultura"),
            PlaceEntity(4, "Parque Central", false, "Naturaleza"),
        )
    )

    /**
     * Estadísticas sobre los lugares guardados
     */
    val placeStatistics: StateFlow<PlaceStatistics> = places
        .map { placesList ->
            PlaceStatistics(
                totalPlaces = placesList.size,
                favoriteCount = placesList.count { it.isFavorite },
                categoryCounts = placesList.groupingBy { it.category }.eachCount(),
                // Nota: maxByOrNull requiere que createdAt sea comparable (e.g., Long)
                mostRecentPlace = placesList.maxByOrNull { it.createdAt }
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = PlaceStatistics()
        )

    // Puedes añadir aquí otras funciones de ViewModel
}

// --------------------------------------------------------------------

/**
 * Clase de datos para estadísticas
 */
data class PlaceStatistics(
    val totalPlaces: Int = 0,
    val favoriteCount: Int = 0,
    val categoryCounts: Map<String, Int> = emptyMap(),
    val mostRecentPlace: PlaceEntity? = null
)