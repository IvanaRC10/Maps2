package mx.edu.utng.irc.googlemaps.ui.theme.utils

import android.content.Context
import mx.edu.utng.irc.googlemaps.data.model.PlaceEntity
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/**
 * Utilidad para exportar e importar lugares en formato JSON.
 * Permite guardar y cargar la lista de lugares a/desde un archivo en el almacenamiento del dispositivo.
 */
object DataExportImport {
    /**
     * Exporta una lista de [PlaceEntity] a un archivo JSON en el almacenamiento externo.
     *
     * @param places La lista de lugares a exportar.
     * @param context El contexto de la aplicación para acceder a los directorios de archivos.
     * @return El [File] creado con el contenido JSON.
     */
    fun exportPlacesToJson(places: List<PlaceEntity>, context: Context): File {
        val jsonArray = JSONArray()

        places.forEach { place ->
            val jsonObject = JSONObject().apply {
                put("name", place.name)
                put("description", place.description)
                put("latitude", place.latitude)
                put("longitude", place.longitude)
                put("category", place.category)
                put("markerColor", place.markerColor)
                put("isFavorite", place.isFavorite)
            }
            jsonArray.put(jsonObject)
        }

        // Guardar en el almacenamiento externo (storage/Android/data/tu.paquete.app/files/)
        val file = File(
            context.getExternalFilesDir(null),
            "lugares_turisticos_${System.currentTimeMillis()}.json"
        )
        // Escribe el JSON con una indentación de 2 espacios para que sea legible
        file.writeText(jsonArray.toString(2))

        return file
    }

    // ---

    /**
     * Importa una lista de [PlaceEntity] desde una cadena de texto JSON.
     *
     * @param jsonString La cadena de texto que contiene el arreglo JSON de lugares.
     * @return Una lista mutable de [PlaceEntity] creadas a partir del JSON.
     */
    fun importPlacesFromJson(jsonString: String): List<PlaceEntity> {
        val places = mutableListOf<PlaceEntity>()
        val jsonArray = JSONArray(jsonString)

        for (i in 0 until jsonArray.length()) {
            val jsonObject = jsonArray.getJSONObject(i)

            // Usamos optString/optDouble/optBoolean para proporcionar valores por defecto
            // en caso de que alguna propiedad no exista en el JSON, evitando fallos.
            val place = PlaceEntity(
                name = jsonObject.getString("name"),
                description = jsonObject.optString("description", ""),
                latitude = jsonObject.getDouble("latitude"),
                longitude = jsonObject.getDouble("longitude"),
                category = jsonObject.optString("category", "General"), // 'Plaza' a 'General'
                markerColor = jsonObject.optString("markerColor", "#FF6B35"),
                isFavorite = jsonObject.optBoolean("isFavorite", false)
            )
            places.add(place)
        }
        return places
    }
}