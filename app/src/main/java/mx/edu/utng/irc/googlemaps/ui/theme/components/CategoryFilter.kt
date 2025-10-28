package mx.edu.utng.irc.googlemaps.ui.theme.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Barra de filtros por categoría.
 * Permite mostrar solo iglesias, museos, etc.
 *
 * @param categories Lista de nombres de categorías disponibles.
 * @param selectedCategory La categoría actualmente seleccionada (o null para 'Todos').
 * @param onCategorySelected Callback que se llama cuando se selecciona una nueva categoría.
 * @param modifier Modificador para personalizar el layout.
 */
@Composable
fun CategoryFilter(
    categories: List<String>,
    selectedCategory: String?,
    onCategorySelected: (String?) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Opción "Todos"
        item {
            FilterChip(
                selected = selectedCategory == null,
                onClick = { onCategorySelected(null) },
                label = { Text("Todos") }
            )
        }

        // Categorías individuales
        items(categories) { category ->
            FilterChip(
                selected = selectedCategory == category,
                onClick = {
                    // Si la categoría ya está seleccionada, deseleccionarla (null)
                    // De lo contrario, seleccionar la nueva categoría
                    onCategorySelected(if (selectedCategory == category) null else category)
                },
                label = { Text(category) }
            )
        }
    }
}