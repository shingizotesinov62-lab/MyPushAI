package uz.mypush.ai.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Black = Color(0xFF000000)
val SurfaceDark = Color(0xFF111713)
val CardDark = Color(0xFF1A221D)
val Green = Color(0xFF00E676)
val GreenDark = Color(0xFF00A152)
val TextWhite = Color(0xFFF2F7F4)
val TextGray = Color(0xFF8FA096)

private val MyPushColors = darkColorScheme(
    primary = Green,
    onPrimary = Black,
    secondary = GreenDark,
    background = Black,
    onBackground = TextWhite,
    surface = SurfaceDark,
    onSurface = TextWhite,
    surfaceVariant = CardDark,
    onSurfaceVariant = TextGray
)

@Composable
fun MyPushTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MyPushColors,
        content = content
    )
}
