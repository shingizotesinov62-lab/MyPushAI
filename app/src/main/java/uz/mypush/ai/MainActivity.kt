package uz.mypush.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import uz.mypush.ai.navigation.AppNavigation
import uz.mypush.ai.ui.theme.MyPushTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyPushTheme {
                AppNavigation()
            }
        }
    }
}
