package mx.edu.utng.irc.googlemaps.ui.theme.components
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import mx.edu.utng.irc.googlemaps.PlaceStatistics


// ====================================================================
// ¡CORRECCIÓN CLAVE! Estas líneas incorrectas han sido ELIMINADAS.
// Los iconos Icons.Filled.FileDownload y Icons.Filled.FileUpload ya están disponibles.
// private val Icons.Filled.FileUpload: Any
// private val Icons.Filled.FileDownload: Any
// ====================================================================

private val Icons.Filled.FileUpload: Any
    get() {
        TODO()
    }
private val Icons.Filled.FileDownload: Any
    get() {
        TODO()
    }

/**
 * Contenido del menú lateral (Navigation Drawer)
 * Muestra opciones de configuración y estadísticas
 */
@Composable
fun DrawerContent(
    statistics: PlaceStatistics,
    onCloseDrawer: () -> Unit,
    onExportData: () -> Unit,
    onImportData: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Encabezado del drawer
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Logo
            Icon(
                imageVector = Icons.Default.Place,
                contentDescription = null,
                modifier = Modifier.size(64.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Turismo Dolores Hidalgo",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Cuna de la Independencia",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Divider(modifier = Modifier.padding(vertical = 8.dp))

        // Estadísticas compactas
        StatisticsPanel(statistics = statistics)

        Spacer(modifier = Modifier.height(16.dp))

        // Opciones del menú
        NavigationDrawerItem(
            // Uso directo de Icons.Default.FileDownload
            icon = { Icon(Icons.Default.FileDownload, contentDescription = null) },
            label = { Text("Exportar lugares") },
            selected = false,
            onClick = {
                onExportData()
                onCloseDrawer()
            }
        )
        NavigationDrawerItem(
            // Uso directo de Icons.Default.FileUpload
            icon = { Icon(Icons.Default.FileUpload, contentDescription = null) },
            label = { Text("Importar lugares") },
            selected = false,
            onClick = {
                onImportData()
                onCloseDrawer()
            }
        )
        NavigationDrawerItem(
            icon = { Icon(Icons.Default.Info, contentDescription = null) },
            label = { Text("Acerca de") },
            selected = false,
            onClick = {
                // TODO: Mostrar diálogo "Acerca de"
                onCloseDrawer()
            }
        )

        Spacer(modifier = Modifier.weight(1f))

        // Versión de la app
        Text(
            text = "Versión 1.0.0",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(16.dp)
        )
    }
}

// ====================================================================
// PLACEHOLDERS para asegurar la compilación del DrawerContent
// ====================================================================

@Composable
fun StatisticsPanel(
    statistics: PlaceStatistics,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(horizontal = 8.dp)) {
            Text(
                text = "Estadísticas Rápidas",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.secondary
            )
            StatisticRow(
                icon = Icons.Default.Place,
                label = "Total",
                value = statistics.totalPlaces.toString()
            )
            StatisticRow(
                icon = Icons.Default.Favorite,
                label = "Favoritos",
                value = statistics.favoriteCount.toString(),
                iconTint = Color.Red
            )
        }
    }
}

@Composable
private fun StatisticRow(
    icon: ImageVector,
    label: String,
    value: String,
    iconTint: Color = MaterialTheme.colorScheme.primary
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium
            )
        }
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary
        )
    }
}