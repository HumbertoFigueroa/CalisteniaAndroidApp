package com.example.calistenia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import com.example.calistenia.ui.theme.CalisteniaTheme
import com.example.calistenia.PantallaOnBoarding


class MainActivity : ComponentActivity() {
    private val rutinaViewModel: RutinaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalisteniaTheme {
                val onboardingCompletado by rutinaViewModel.onboardingCompletado
                if (onboardingCompletado) {
                    AppNavegacion(rutinaViewModel)
                } else {
                    PantallaOnBoarding(
                        onCompletado = { perfil ->
                            rutinaViewModel.completarOnboarding(perfil)
                        }
                    )
                }
            }
        }
    }
}