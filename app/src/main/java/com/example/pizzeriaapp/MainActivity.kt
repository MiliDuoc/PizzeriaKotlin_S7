package com.example.pizzeriaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.pizzeriaapp.ui.pantallas.PizzeriaPrincipal
import com.example.pizzeriaapp.ui.theme.PizzeriaAppTheme

/** Entrada de Android: configura exclusivamente el tema y la vista raíz. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PizzeriaAppTheme { PizzeriaPrincipal() } }
    }
}
