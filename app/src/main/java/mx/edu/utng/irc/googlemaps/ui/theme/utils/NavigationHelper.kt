package mx.edu.utng.irc.googlemaps.ui.theme.utils
import android.content.Context
import android.content.Intent
import android.net.Uri
import mx.edu.utng.irc.googlemaps.data.model.PlaceEntity


/**
 * Utilidad para abrir navegación y vistas de lugares en Google Maps.
 */
object NavigationHelper {

    private const val MAPS_PACKAGE = "com.google.android.apps.maps"

    /**
     * Abrir Google Maps para iniciar la navegación a un lugar.
     * @param context: Contexto de la aplicación.
     * @param place: Lugar de destino.
     */
    fun openGoogleMapsNavigation(context: Context, place: PlaceEntity) {
        // Crear URI para Google Maps: google.navigation:q=latitud,longitud&mode=d (coche)
        val uri = Uri.parse(
            "google.navigation:q=${place.latitude},${place.longitude}&mode=d"
        )
        val intent = Intent(Intent.ACTION_VIEW, uri).apply {
            setPackage(MAPS_PACKAGE)
        }

        if (intent.resolveActivity(context.packageManager) != null) {
            context.startActivity(intent)
        } else {
            // Si Google Maps no está instalado, abrir en el navegador web
            val browserUri = Uri.parse(
                "http://maps.google.com/maps?daddr=${place.latitude},${place.longitude}" // URL corregida
            )
            val browserIntent = Intent(Intent.ACTION_VIEW, browserUri)
            context.startActivity(browserIntent)
            Logger.w("Google Maps no está instalado. Abriendo en el navegador.")
        }
    }

    // ---

    /**
     * Abrir Google Maps solo para ver el lugar (marcador).
     * @param context: Contexto de la aplicación.
     * @param place: Lugar a visualizar.
     */
    fun openGoogleMapsView(context: Context, place: PlaceEntity) {
        // Formato URI geo:lat,lon?q=lat,lon(Nombre)
        val uri = Uri.parse(
            "geo:${place.latitude},${place.longitude}?q=${place.latitude},${place.longitude}(${place.name})"
        )
        val intent = Intent(Intent.ACTION_VIEW, uri).apply {
            setPackage(MAPS_PACKAGE)
        }

        if (intent.resolveActivity(context.packageManager) != null) {
            context.startActivity(intent)
        } else {
            // Abrir en el navegador (enlace a vista de mapa)
            val browserUri = Uri.parse(
                "https://www.google.com/maps/search/?api=1&query=${place.latitude},${place.longitude}" // URL corregida
            )
            val browserIntent = Intent(Intent.ACTION_VIEW, browserUri)
            context.startActivity(browserIntent)
            Logger.w("Google Maps no está instalado. Abriendo vista en el navegador.")
        }
    }

    // ---

    /**
     * Compartir la ubicación de un lugar usando un Intent.
     * @param context: Contexto de la aplicación.
     * @param place: Lugar a compartir.
     */
    fun sharePlaceLocation(context: Context, place: PlaceEntity) {
        val mapsLink =
            "https://www.google.com/maps/search/?api=1&query=${place.latitude},${place.longitude}"

        val shareText = """
            📍 ${place.name}
            ${place.description}
            
            🗺️ Ver en Google Maps:
            $mapsLink
            
            ✨ Compartido desde Turismo Dolores Hidalgo
        """.trimIndent()

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shareText)
            putExtra(Intent.EXTRA_SUBJECT, "Lugar turístico: ${place.name}")
        }
        context.startActivity(Intent.createChooser(intent, "Compartir lugar"))
    }
}