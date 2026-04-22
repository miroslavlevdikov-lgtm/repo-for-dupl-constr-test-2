package harmanmartin.consult.logic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.toArgb
import harmanmartin.consult.logic.ui.composable.approot.AppRoot
import harmanmartin.consult.logic.ui.theme.HRMMLPrimary
import harmanmartin.consult.logic.ui.theme.ServiceSkeletonTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(HRMMLPrimary.toArgb()))
        setContent {
            ServiceSkeletonTheme {
                AppRoot()
            }
        }
    }
}