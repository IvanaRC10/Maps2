package mx.edu.utng.irc.googlemaps.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey



/**
 * Representa un lugar turístico en la base de datos de Room.
 * Es como una ficha de registro con toda la información importante.
 * * @property id Clave primaria autogenerada para el registro.
 * @property name Nombre del lugar turístico (ej: "Parroquia de Nuestra Señora").
 * @property description Descripción detallada del lugar.
 * @property latitude Coordenada de latitud.
 * @property longitude Coordenada de longitud.
 * @property category Categoría del lugar (ej: "Iglesia", "Museo").
 * @property markerColor Color del marcador en el mapa (ej: "#FF0000").
 * @property isFavorite Indica si el lugar ha sido marcado como favorito.
 * @property createdAt Marca de tiempo de cuándo fue creado el registro.
 */
@Entity(tableName = "places")
data class PlaceEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String, // Ejemplo: "Parroquia de Nuestra Señora"
    val description: String, // Descripción del lugar
    val latitude: Double, // Coordenada latitud (21.1558° para Dolores)
    val longitude: Double, // Coordenada longitud (-100.9314° para Dolores)
    val category: String, // Ejemplo: "Iglesia", "Museo", "Restaurante"
    val markerColor: String, // Color del marcador en formato HEX (#FF0000)
    val isFavorite: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)