package mx.edu.utng.irc.googlemaps.ui.theme.utils

import android.util.Log

/**
 * Utilidad para logging consistente en toda la aplicación.
 * Centraliza las llamadas a Logcat usando una etiqueta (TAG) común.
 */
object Logger {
    private const val TAG = "DoloreshidalgoTurismo" // Etiqueta constante para filtrar fácilmente en Logcat

    /**
     * Registra un mensaje de debug (nivel D).
     * @param message El mensaje a registrar.
     */
    fun d(message: String) {
        Log.d(TAG, message)
    }

    /**
     * Registra un mensaje de error (nivel E).
     * @param message El mensaje a registrar.
     * @param throwable La excepción o error asociado (opcional).
     */
    fun e(message: String, throwable: Throwable? = null) {
        Log.e(TAG, message, throwable)
    }

    /**
     * Registra un mensaje de información (nivel I).
     * @param message El mensaje a registrar.
     */
    fun i(message: String) {
        Log.i(TAG, message)
    }

    /**
     * Registra un mensaje de advertencia (nivel W).
     * @param message El mensaje a registrar.
     */
    fun w(message: String) {
        Log.w(TAG, message)
    }
}