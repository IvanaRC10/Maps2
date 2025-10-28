package mx.edu.utng.irc.googlemaps.ui.theme

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import androidx.core.content.ContextCompat
import com.google.android.gms.maps.model.BitmapDescriptor
import com.google.android.gms.maps.model.BitmapDescriptorFactory

/**
 * Caché para iconos de marcadores
 * Evita recrear bitmaps innecesariamente, mejorando el rendimiento.
 */
object MarkerIconCache {
    // La clave del caché es el código de color hexadecimal (ej: "#FF0000")
    private val cache = mutableMapOf<String, BitmapDescriptor>()

    /**
     * Obtener o crear un icono de marcador con color personalizado.
     * @param context Contexto necesario para acceder a recursos de Drawable si se usan.
     * @param colorHex El código de color hexadecimal del marcador (ej: "#AABBCC").
     */
    fun getColoredMarker(context: Context, colorHex: String): BitmapDescriptor {
        return cache.getOrPut(colorHex.uppercase()) {
            createColoredMarkerBitmap(context, colorHex)
        }
    }

    /**
     * Crear un bitmap de marcador con color personalizado.
     *
     * NOTA: Aquí hemos optado por usar la lógica de dibujo de círculo simple
     * para mantener la compatibilidad con tu código original, pero lo ideal
     * sería usar un recurso Drawable con ContextCompat.
     */
    private fun createColoredMarkerBitmap(context: Context, colorHex: String): BitmapDescriptor {
        // Asegura que el color sea parseable
        val color = try {
            android.graphics.Color.parseColor(colorHex)
        } catch (e: IllegalArgumentException) {
            android.graphics.Color.RED // Color por defecto en caso de error
        }

        // Definición del tamaño del bitmap
        val size = 100
        val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        // 1. Dibujar círculo coloreado (Fondo del marcador)
        val fillPaint = Paint().apply {
            this.color = color
            isAntiAlias = true
            style = Paint.Style.FILL
        }
        val circleRadius = size / 2.5f
        val center = size / 2f
        canvas.drawCircle(center, center, circleRadius, fillPaint)

        // 2. Dibujar borde blanco
        val strokePaint = Paint().apply {
            this.color = android.graphics.Color.WHITE
            style = Paint.Style.STROKE
            strokeWidth = 8f
            isAntiAlias = true
        }
        canvas.drawCircle(center, center, circleRadius, strokePaint)

        // Devuelve el Bitmap como BitmapDescriptor
        return BitmapDescriptorFactory.fromBitmap(bitmap)
    }

    /**
     * Limpiar el caché (útil si la aplicación maneja muchos colores dinámicos o para liberar memoria)
     */
    fun clearCache() {
        cache.clear()
    }
}