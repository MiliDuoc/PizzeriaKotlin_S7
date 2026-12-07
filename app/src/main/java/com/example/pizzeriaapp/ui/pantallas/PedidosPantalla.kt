package com.example.pizzeriaapp.ui.pantallas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.datos.ResumenPizzeria
import com.example.pizzeriaapp.ui.componentes.ContenedorSeccion
import com.example.pizzeriaapp.utilidades.formatoCLP

@Composable
fun PedidosPantalla(resumen: ResumenPizzeria, cargando: Boolean, mensaje: String, onRegistrar: (String) -> Unit) {
    var cantidad by rememberSaveable { mutableStateOf("1") }
    ContenedorSeccion {
        Text("Gestión de pedidos", style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(value = cantidad, onValueChange = { cantidad = it },
            label = { Text("Cantidad de pizzas (1 a 100)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(), singleLine = true)
        Button(onClick = { onRegistrar(cantidad) }, enabled = !cargando) { Text("Registrar pedido") }
        if (mensaje.isNotBlank()) Text(mensaje, color = MaterialTheme.colorScheme.primary)
        HorizontalDivider()
        Text("Últimos pedidos", style = MaterialTheme.typography.titleMedium)
        resumen.pedidosRecientes.forEach { pedido ->
            OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                Text("Pedido #${pedido.id} · ${pedido.cantidad} pizza(s) · ${formatoCLP(pedido.calcularTotal())}",
                    modifier = Modifier.padding(14.dp))
            }
        }
    }
}
