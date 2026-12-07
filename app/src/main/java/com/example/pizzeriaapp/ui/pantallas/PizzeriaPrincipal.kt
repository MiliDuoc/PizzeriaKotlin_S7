package com.example.pizzeriaapp.ui.pantallas

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pizzeriaapp.ui.navegacion.Pantalla
import com.example.pizzeriaapp.viewmodel.ConsultaViewModel
import com.example.pizzeriaapp.viewmodel.MainViewModel
import com.example.pizzeriaapp.viewmodel.RegistroViewModel

/** UI: observa estados y delega acciones a ViewModels, sin lógica de negocio. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PizzeriaPrincipal(
    principal: MainViewModel = viewModel(),
    registro: RegistroViewModel = viewModel(),
    consulta: ConsultaViewModel = viewModel()
) {
    val resumen by principal.resumen.collectAsState()
    val resumenRegistro by registro.resumen.collectAsState()
    val mensajeInicio by principal.mensaje.collectAsState()
    val cargandoInicio by principal.cargando.collectAsState()
    val operacionInicio by principal.operacion.collectAsState()
    val mensajeRegistro by registro.mensaje.collectAsState()
    val cargandoRegistro by registro.cargando.collectAsState()
    val operacionRegistro by registro.operacion.collectAsState()
    val productos by consulta.productos.collectAsState()
    val cargandoProductos by consulta.cargando.collectAsState()
    val mensajeProductos by consulta.mensaje.collectAsState()

    var seccion by rememberSaveable { mutableStateOf(Pantalla.INICIO) }
    var menuAbierto by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        principal.cargarResumen()
        consulta.cargarProductos()
    }
    val cargando = cargandoInicio || cargandoRegistro || cargandoProductos
    val operacion = when {
        cargandoRegistro -> operacionRegistro
        cargandoInicio -> operacionInicio
        cargandoProductos -> "Cargando productos..."
        else -> ""
    }

    Scaffold(topBar = {
        TopAppBar(
            title = { Text("PizzeriaApp · Semana 7") },
            navigationIcon = {
                Box {
                    IconButton(onClick = { menuAbierto = true }) {
                        Icon(Icons.Filled.Menu, contentDescription = "Abrir menú")
                    }
                    DropdownMenu(expanded = menuAbierto, onDismissRequest = { menuAbierto = false }) {
                        OpcionMenu(Pantalla.INICIO, Icons.Filled.Home) { seccion = it; menuAbierto = false }
                        OpcionMenu(Pantalla.CLIENTES, Icons.Filled.Person) { seccion = it; menuAbierto = false }
                        OpcionMenu(Pantalla.PRODUCTOS, Icons.Filled.List) { seccion = it; menuAbierto = false; consulta.cargarProductos() }
                        OpcionMenu(Pantalla.PEDIDOS, Icons.Filled.ShoppingCart) { seccion = it; menuAbierto = false }
                    }
                }
            },
            actions = {
                IconButton(onClick = { principal.cargarResumen() }, enabled = !cargando) {
                    Icon(Icons.Filled.Refresh, contentDescription = "Actualizar resumen")
                }
            }
        )
    }) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            AnimatedVisibility(seccion == Pantalla.INICIO, enter = fadeIn(tween(500)), exit = fadeOut(tween(350))) {
                InicioPantalla(resumen, mensajeInicio, cargando, principal::cargarResumen)
            }
            AnimatedVisibility(seccion == Pantalla.CLIENTES, enter = fadeIn(tween(500)), exit = fadeOut(tween(350))) {
                ClientesPantalla(cargandoRegistro, mensajeRegistro, registro::registrarCliente)
            }
            AnimatedVisibility(seccion == Pantalla.PRODUCTOS, enter = fadeIn(tween(500)), exit = fadeOut(tween(350))) {
                ProductosPantalla(productos, cargandoProductos, mensajeProductos)
            }
            AnimatedVisibility(seccion == Pantalla.PEDIDOS, enter = fadeIn(tween(500)), exit = fadeOut(tween(350))) {
                PedidosPantalla(resumenRegistro, cargandoRegistro, mensajeRegistro, registro::registrarPedido)
            }
            if (cargando) {
                Surface(modifier = Modifier.fillMaxWidth(), tonalElevation = 6.dp,
                    color = MaterialTheme.colorScheme.surfaceContainerHigh) {
                    Row(modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp), strokeWidth = 3.dp)
                        Text(operacion.ifBlank { "Cargando datos..." })
                    }
                }
            }
        }
    }
}

@Composable
private fun OpcionMenu(pantalla: Pantalla, icono: ImageVector, onElegir: (Pantalla) -> Unit) {
    DropdownMenuItem(text = { Text(pantalla.titulo) },
        leadingIcon = { Icon(icono, contentDescription = null) },
        onClick = { onElegir(pantalla) })
}
