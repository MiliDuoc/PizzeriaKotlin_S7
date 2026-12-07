package com.example.pizzeriaapp.ui.pantallas

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.datos.ResumenPizzeria
import com.example.pizzeriaapp.ui.componentes.ContenedorSeccion

/** View: solo recibe estado y emite eventos. */
@Composable
fun InicioPantalla(resumen: ResumenPizzeria, mensaje: String, cargando: Boolean, onActualizar: () -> Unit) {
    ContenedorSeccion {
        Text("Bienvenidos a la mejor pizzería de la ciudad", style = MaterialTheme.typography.headlineSmall)
        Text("Panel de control", style = MaterialTheme.typography.titleLarge)
        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Resumen actualizado", style = MaterialTheme.typography.titleLarge)
                Text("Total de clientes: ${resumen.totalClientes}")
                Text("Total de pedidos: ${resumen.totalPedidos}")
                Text("Último cliente: ${resumen.ultimoCliente}")
            }
        }
        Button(onClick = onActualizar, enabled = !cargando) { Text("Generar resumen") }
        if (mensaje.isNotBlank()) Text(mensaje, color = MaterialTheme.colorScheme.primary)
        Text("Usa el menú para acceder a Clientes, Productos y Pedidos.")
    }
}
