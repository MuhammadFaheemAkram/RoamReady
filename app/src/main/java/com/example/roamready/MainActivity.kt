package com.example.roamready

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.roamready.core.designsystem.theme.RoamReadyTheme
import com.example.roamready.core.navigation.RoamReadyAppShell
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RoamReadyTheme {
                RoamReadyAppShell()
            }
        }
    }
}
