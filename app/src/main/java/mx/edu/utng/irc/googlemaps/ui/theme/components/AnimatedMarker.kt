package mx.edu.utng.irc.googlemaps.ui.theme.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.EaseOutCubic
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
// Debes reemplazar 'PlaceEntity' con tu clase de modelo real
data class PlaceEntity(val id: Int, val name: String)

@Composable
fun PlaceCard(
    place: PlaceEntity,
    onClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Estado para controlar la animación de entrada
    var visible by remember { mutableStateOf(false) }

    // Activa la visibilidad cuando el Composable entra por primera vez en composición
    LaunchedEffect(Unit) {
        visible = true
    }

    // Animación de entrada: aparece gradualmente (fadeIn) y desliza desde la derecha
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(animationSpec = tween(500)) +
                slideInHorizontally(
                    // 'it' es el ancho en píxeles, lo que hace que deslice desde fuera de la pantalla a la derecha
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
            // TODO: Coloca aquí el contenido real de tu PlaceCard,
            // por ejemplo, Image, Text, Row con botones de acción, etc.
            // Para que este ejemplo compile, se incluye un Box simple.
            Box(
                modifier = Modifier
                    .width(280.dp)
                    .height(100.dp) // Altura de ejemplo
                    .background(Color.LightGray)
            ) {
                // Contenido de la tarjeta, por ejemplo:
                // Text(text = place.name, modifier = Modifier.padding(16.dp))
                // Row con IconButtons para editar, eliminar y favoritos
            }
        }
    }
}