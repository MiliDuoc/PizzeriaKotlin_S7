package com.example.pizzeriaapp.datos

import com.example.pizzeriaapp.modelo.Producto
import kotlinx.coroutines.flow.StateFlow

/** Contrato del repositorio. Las vistas nunca acceden directamente al almacenamiento. */
interface RepositorioPizzeria {
    val resumen: StateFlow<ResumenPizzeria>
    val productos: StateFlow<List<Producto>>
    fun registrarCliente(nombre: String, telefono: String)
    fun registrarPedido(cantidad: Int)
}
