package mx.edu.utng.irc.googlemaps.ui.theme.components

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// -----------------------------------------------------------------------------
// 1. Definición de Colores (Basados en tonos de tierra y coloniales)
// -----------------------------------------------------------------------------

// Colores principales (Light)
val PrimaryLight = Color(0xFF6B4226) // Marrón tierra
val OnPrimaryLight = Color(0xFFFFFFFF)
val PrimaryContainerLight = Color(0xFFFFDCC2)
val OnPrimaryContainerLight = Color(0xFF251000)
val SecondaryLight = Color(0xFF745B2F) // Dorado colonial
val OnSecondaryLight = Color(0xFFFFFFFF)
val SecondaryContainerLight = Color(0xFFFFDEA8)
val OnSecondaryContainerLight = Color(0xFF2A1800)
val TertiaryLight = Color(0xFF596339) // Verde colonial
val OnTertiaryLight = Color(0xFFFFFFFF)
val TertiaryContainerLight = Color(0xFFDDE9B3)
val OnTertiaryContainerLight = Color(0xFF161E00)

// Colores principales (Dark)
val PrimaryDark = Color(0xFFFFB68D)
val OnPrimaryDark = Color(0xFF3E2200)
val PrimaryContainerDark = Color(0xFF583411)
val OnPrimaryContainerDark = Color(0xFFFFDCC2)

val SecondaryDark = Color(0xFFE6C18D)
val OnSecondaryDark = Color(0xFF422C05)
val SecondaryContainerDark = Color(0xFF5B4419)
val OnSecondaryContainerDark = Color(0xFFFFDEA8)
val TertiaryDark = Color(0xFFC1CC98)
val OnTertiaryDark = Color(0xFF2C3310)
val TertiaryContainerDark = Color(0xFF424A24)
val OnTertiaryContainerDark = Color(0xFFDDE9B3)


// -----------------------------------------------------------------------------
// 2. Definición de Esquemas de Color (Light and Dark)
// -----------------------------------------------------------------------------

private val LightColorScheme = lightColorScheme(
    primary = PrimaryLight,
    onPrimary = OnPrimaryLight,
    primaryContainer = PrimaryContainerLight,
    onPrimaryContainer = OnPrimaryContainerLight,
    secondary = SecondaryLight,
    onSecondary = OnSecondaryLight,
    secondaryContainer = SecondaryContainerLight,
    onSecondaryContainer = OnSecondaryContainerLight,
    tertiary = TertiaryLight,
    onTertiary = OnTertiaryLight,
    tertiaryContainer = TertiaryContainerLight,
    onTertiaryContainer = OnTertiaryContainerLight,

    // Colores de sistema adicionales (por defecto)
    background = Color(0xFFFFFFFF),
    surface = Color(0xFFFFFFFF),
    error = Color(0xFFBA1A1A),
    onBackground = Color(0xFF1C1B1F)
)

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryDark,
    onPrimary = OnPrimaryDark,
    primaryContainer = PrimaryContainerDark,
    onPrimaryContainer = OnPrimaryContainerDark,
    secondary = SecondaryDark,
    onSecondary = OnSecondaryDark,
    secondaryContainer = SecondaryContainerDark,
    onSecondaryContainer = OnSecondaryContainerDark,
    tertiary = TertiaryDark,
    onTertiary = OnTertiaryDark,
    tertiaryContainer = TertiaryContainerDark,
    onTertiaryContainer = OnTertiaryContainerDark,

    // Colores de sistema adicionales (por defecto)
    background = Color(0xFF1C1B1F),
    surface = Color(0xFF1C1B1F),
    error = Color(0xFFFFB4AB),
    onBackground = Color(0xFFE6E1E5)
)

// -----------------------------------------------------------------------------
// 3. Composable del Tema Principal
// -----------------------------------------------------------------------------

@Composable
fun DoloreshidalgoTurismoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Se asume que no necesitas dynamicColor para este caso
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Establece el color de la barra de estado
            window.statusBarColor = colorScheme.primary.toArgb()

            // Controla si los iconos de la barra de estado deben ser claros u oscuros
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        // NOTA: Se asume que el objeto 'Typography' está definido en este mismo paquete o importado.
        typography = Typography,
        content = content
    )
}

// -----------------------------------------------------------------------------
// 4. (Placeholder) Definición de Tipografía - NECESARIO PARA COMPILAR
// -----------------------------------------------------------------------------

val Typography = Typography()
