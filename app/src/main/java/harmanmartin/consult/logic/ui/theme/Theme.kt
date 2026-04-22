package harmanmartin.consult.logic.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = HRMMLPrimary,
    onPrimary = HRMMLOnPrimary,
    secondary = HRMMLGold,
    onSecondary = HRMMLOnPrimary,
    tertiary = HRMMLAccent,
    background = HRMMLBackground,
    onBackground = HRMMLOnSurface,
    surface = HRMMLSurface,
    onSurface = HRMMLOnSurface,
    onSurfaceVariant = HRMMLMuted,
    outline = HRMMLBorder,
    surfaceVariant = HRMMLBackground,
)

private val DarkColorScheme = darkColorScheme(
    primary = HRMMLGold,
    onPrimary = HRMMLPrimaryDark,
    secondary = HRMMLGold,
    onSecondary = HRMMLPrimaryDark,
    tertiary = HRMMLAccent,
    background = HRMMLBackgroundDark,
    onBackground = HRMMLOnSurfaceDark,
    surface = HRMMLSurfaceDark,
    onSurface = HRMMLOnSurfaceDark,
    onSurfaceVariant = HRMMLMutedDark,
    outline = HRMMLBorderDark,
    surfaceVariant = HRMMLPrimaryDark,
)

@Composable
fun ServiceSkeletonTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
