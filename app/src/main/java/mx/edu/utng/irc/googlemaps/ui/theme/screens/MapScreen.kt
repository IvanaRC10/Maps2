package mx.edu.utng.irc.googlemaps.ui.theme.screens
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import kotlinx.coroutines.launch
import mx.edu.utng.irc.googlemaps.PlaceStatistics

import mx.edu.utng.irc.googlemaps.data.model.PlaceEntity
import mx.edu.utng.irc.googlemaps.ui.theme.MapViewModel


// ====================================================================
// TODO: CLASES PLACEHOLDER PARA QUE EL CÓDIGO COMPILE
// Debes definir estas clases en sus respectivos paquetes (o definirlas aquí si lo prefieres)

data class PlaceEntity(
    val id: Int,
    val name: String,
    val description: String = "",
    val latitude: Double,
    val longitude: Double,
    val isFavorite: Boolean = false,
    val category: String = "General",
    val createdAt: Long = System.currentTimeMillis(),
    val markerColor: Color = Color.Red // Color del marcador
)

// Funciones Composable Placeholder
@Composable fun DrawerContent(statistics: PlaceStatistics, onCloseDrawer: () -> Unit, onExportData: () -> Unit, onImportData: () -> Unit) { /* ... */ }
@Composable fun PlaceDialog(place: PlaceEntity?, onDismiss: () -> Unit, onSave: (String, String, LatLng, String, Color) -> Unit) { /* ... */ }
@Composable fun PlacesList(places: List<PlaceEntity>, onPlaceClick: (PlaceEntity) -> Unit, onEditClick: (PlaceEntity) -> Unit, onDeleteClick: (PlaceEntity) -> Unit, onFavoriteClick: (PlaceEntity) -> Unit) { /* ... */ }
@Composable fun PulsingMarkerIndicator(color: Color, modifier: Modifier = Modifier) { /* ... */ }
// ====================================================================

/**
 * Pantalla principal que muestra el mapa con los marcadores
 * Integra la navegación lateral y la funcionalidad de búsqueda
 * @param viewModel: ViewModel que maneja la lógica
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(
    viewModel: MapViewModel
) {
    // 1. Estados de la pantalla
    val allPlaces by viewModel.places.collectAsState()
    val showDialog by viewModel.showDialog.collectAsState()
    val selectedPlace by viewModel.selectedPlace.collectAsState()


    // 2. Estados para la navegación lateral (Drawer)
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    // 3. Estados para la funcionalidad de búsqueda
    var searchQuery by remember { mutableStateOf("") }
    var showSearchBar by remember { mutableStateOf(false) }

    // 4. Lógica de filtrado de lugares
    val filteredPlaces = remember(allPlaces, searchQuery) {
        if (searchQuery.isBlank()) {
            allPlaces
        } else {
            allPlaces.filter { place ->
                place.name.contains(searchQuery, ignoreCase = true) ||
                        place.description.contains(searchQuery, ignoreCase = true) ||
                        place.category.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    // Coordenadas del centro del mapa (Dolores Hidalgo por defecto)
    val doloreshidalgoCenter = LatLng(21.1560, -100.9318)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(doloreshidalgoCenter, 14f)
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                val statistics = null
                DrawerContent(
                    statistics = statistics,
                    onCloseDrawer = { scope.launch { drawerState.close() } },
                    onExportData = { /* TODO: Implementar exportación */ },
                    onImportData = { /* TODO: Implementar importación */ }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                Column { // Usamos Column para apilar el TopAppBar y el SearchBar
                    TopAppBar(
                        title = { Text("Turismo Dolores Hidalgo") },
                        navigationIcon = {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(Icons.Default.Menu, contentDescription = "Menú")
                            }
                        },
                        actions = {
                            IconButton(onClick = { showSearchBar = !showSearchBar }) {
                                Icon(Icons.Default.Search, contentDescription = "Buscar")
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    )

                    // SearchBar condicional (se desliza hacia abajo)
                    AnimatedVisibility(
                        visible = showSearchBar,
                        enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
                        exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut()
                    ) {
                        SearchBar(
                            query = searchQuery,
                            onQueryChange = { searchQuery = it },
                            onSearch = { /* Cierra el teclado */ },
                            active = false,
                            onActiveChange = { },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            placeholder = { Text("Buscar por nombre, descripción o categoría...") },
                            trailingIcon = {
                                if (searchQuery.isNotEmpty()) {
                                    IconButton(onClick = { searchQuery = "" }) {
                                        Icon(Icons.Default.Clear, contentDescription = "Limpiar búsqueda")
                                    }
                                }
                            }
                        ) {
                            // Contenido de sugerencias (si active fuera true)
                        }
                    }
                }
            },
            floatingActionButton = {
                // Botón para agregar nuevo lugar en el centro del mapa
                FloatingActionButton(
                    onClick = {
                        viewModel.showAddDialog(cameraPositionState.position.target)
                    }
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Agregar lugar")
                }
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                // Mapa de Google
                GoogleMap(
                    modifier = Modifier.fillMaxSize(),
                    cameraPositionState = cameraPositionState,
                    properties = MapProperties(isMyLocationEnabled = false),
                    uiSettings = MapUiSettings(zoomControlsEnabled = true, myLocationButtonEnabled = false),
                    onMapLongClick = { latLng ->
                        // Agregar marcador con pulsación larga
                        viewModel.showAddDialog(latLng)
                    }
                ) {
                    // Dibujar marcadores para cada lugar
                    filteredPlaces.forEach { place ->
                        val position = LatLng(place.latitude, place.longitude)
                        Marker(
                            state = MarkerState(position = position),
                            title = place.name,
                            snippet = place.description,
                            // Personalizar el ícono si es necesario
                            icon = BitmapDescriptorFactory.defaultMarker(
                                place.markerColor.toHsv()[0] // Convierte el Color a Tono HSV
                            ),
                            onClick = {
                                viewModel.showEditDialog(place)
                                true // Indica que el evento fue manejado
                            }
                        )
                    }
                }

                // Lista de lugares en la parte inferior
                PlacesList(
                    places = filteredPlaces,
                    onPlaceClick = { place ->
                        // Mover cámara al lugar seleccionado
                        scope.launch {
                            cameraPositionState.animate(
                                update = CameraUpdateFactory.newLatLngZoom(
                                    LatLng(place.latitude, place.longitude), 16f
                                ),
                                durationMs = 800
                            )
                        }
                    },
                    onEditClick = { place -> viewModel.showEditDialog(place) },
                    onDeleteClick = { place -> viewModel.deletePlace(place) },
                    onFavoriteClick = { place -> viewModel.toggleFavorite(place) }
                )
            }

            // Diálogo para agregar/editar lugar
            if (showDialog) {
                PlaceDialog(
                    place = selectedPlace,
                    onDismiss = { viewModel.dismissDialog() },
                    onSave = { name, description, latLng, category, color ->
                        if (selectedPlace != null) {
                            // Editar lugar existente
                            viewModel.updatePlace(
                                selectedPlace!!.copy(
                                    name = name,
                                    description = description,
                                    latitude = latLng.latitude,
                                    longitude = latLng.longitude,
                                    category = category,
                                    markerColor = color
                                )
                            )
                        } else {
                            // Agregar nuevo lugar
                            viewModel.addPlace(name, description, latLng, category, color)
                        }
                    }
                )
            }
        }
    }
}