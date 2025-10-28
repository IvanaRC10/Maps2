package mx.edu.utng.irc.googlemaps.ui.theme.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.EaseOutCubic
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

// ====================================================================
// PLACEHOLDERS para asegurar la compilación
// Reemplaza con tus clases de datos reales
/**
 * Clase de datos para representar un lugar.
 */
data class PlaceEntity(
    val id: Int,
    val name: String,
    val isFavorite: Boolean = false
)
// ====================================================================

/**
 * Diálogo de confirmación reutilizable
 * Útil para acciones destructivas como eliminar.
 */
@Composable
fun ConfirmationDialog(
    title: String,
    message: String,
    icon: ImageVector = Icons.Default.Warning,
    confirmButtonText: String = "Confirmar",
    dismissButtonText: String = "Cancelar",
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.error
            )
        },
        title = {
            Text(text = title)
        },
        text = {
            Text(text = message)
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text(confirmButtonText)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(dismissButtonText)
            }
        }
    )
}

// --------------------------------------------------------------------

/**
 * Tarjeta Composable para mostrar la información de un lugar y sus acciones.
 */
@Composable
fun PlaceCard(
    place: PlaceEntity,
    onClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Estado para controlar la animación de entrada de la tarjeta
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        visible = true
    }

    // Estado para controlar la visibilidad del diálogo de confirmación de eliminación
    var showDeleteConfirmation by remember { mutableStateOf(false) }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(animationSpec = tween(500)) +
                slideInHorizontally(
                    // Animación para deslizarse desde la derecha
                    initialOffsetX = { it },
                    animationSpec = tween(500, easing = EaseOutCubic)
                ),
        modifier = modifier
    ) {
        Card(
            modifier = Modifier
                .width(280.dp)
                .clickable { onClick() },
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Contenido principal (Nombre y detalles)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = place.name,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "Detalles del lugar...",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Botones de acción
                Row {
                    // Botón de Favorito
                    IconButton(onClick = onFavoriteClick) {
                        Icon(
                            imageVector = if (place.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favorito",
                            tint = if (place.isFavorite) Color.Red else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    // Botón de Editar
                    IconButton(onClick = onEditClick) {
                        Icon(
                            Icons.Default.Edit,
                            contentDescription = "Editar",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    // Botón de eliminar, muestra el diálogo de confirmación
                    IconButton(
                        onClick = { showDeleteConfirmation = true }
                    ) {
                        Icon(
                            Icons.Default.Delete,
                            contentDescription = "Eliminar",
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }
    }

    // Diálogo de confirmación (aparece cuando showDeleteConfirmation es true)
    if (showDeleteConfirmation) {
        ConfirmationDialog(
            title = "Eliminar lugar",
            message = "¿Estás seguro de que deseas eliminar '${place.name}'? Esta acción no se puede deshacer.",
            confirmButtonText = "Eliminar",
            dismissButtonText = "Cancelar",
            onConfirm = {
                onDeleteClick() // Ejecuta la acción de eliminación
                showDeleteConfirmation = false // Cierra el diálogo
            },
            onDismiss = {
                showDeleteConfirmation = false // Cierra el diálogo sin eliminar
            }
        )
    }
}