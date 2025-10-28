package mx.edu.utng.irc.googlemaps.ui.theme.components.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import mx.edu.utng.irc.googlemaps.data.model.repository.PlaceRepository
import mx.edu.utng.irc.googlemaps.ui.theme.MapViewModel


/**
 * Factory para crear el ViewModel con dependencias.
 * Es necesario porque el [MapViewModel] requiere el repositorio [PlaceRepository]
 * como argumento en su constructor, y la arquitectura de Android requiere un Factory
 * para manejar dicha inyección de dependencias.
 *
 * @param repository La instancia del repositorio que se inyectará al ViewModel.
 */
class MapViewModelFactory(
    private val repository: PlaceRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        // Verifica que la clase solicitada sea MapViewModel
        if (modelClass.isAssignableFrom(MapViewModel::class.java)) {
            // Retorna una nueva instancia de MapViewModel, inyectando el repositorio
            return MapViewModel(repository) as T
        }
        // Lanza una excepción si se intenta crear una clase de ViewModel desconocida
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}