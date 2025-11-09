package com.example.prestaciones_zuluagatapascoleonel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.prestaciones_zuluagatapascoleonel.ui.theme.Prestaciones_ZuluagaTapascoLeonelTheme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.prestaciones_zuluagatapascoleonel.PrestacionesScreen
import com.example.prestaciones_zuluagatapascoleonel.PrestacionesViewModel

class MainActivity : ComponentActivity() {
    private val vm: PrestacionesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PrestacionesTheme {
                PrestacionesScreen(viewModel = vm)
            }
        }
    }
}