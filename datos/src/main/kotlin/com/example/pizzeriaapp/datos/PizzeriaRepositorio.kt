package com.example.pizzeriaapp.datos

import com.example.pizzeriaapp.modelo.Cliente
import com.example.pizzeriaapp.modelo.Pedido
import com.example.pizzeriaapp.modelo.Producto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/** Datos de la pizzería mantenidos en memoria para esta actividad formativa. */
data class ResumenPizzeria(
    val totalClientes: Int,
    val totalPedidos: Int,
    val ultimoCliente: String,
    val pedidosRecientes: List<Pedido>
)

class PizzeriaRepositorio : RepositorioPizzeria {
    private val clientes = mutableListOf<Cliente>()
    private val pedidos = mutableListOf<Pedido>()
    private val catalogo = listOf(
        Producto("Pepperoni", 12000.0, mapOf("Masa" to 1, "Queso" to 2, "Pepperoni" to 3))
    )

    private val _productos = MutableStateFlow(catalogo)
    override val productos: StateFlow<List<Producto>> = _productos

    private val _resumen = MutableStateFlow(crearResumen())
    override val resumen: StateFlow<ResumenPizzeria> = _resumen

    init {
        registrarCliente("María González", "999999999")
        registrarPedido(4)
    }

    override fun registrarCliente(nombre: String, telefono: String) {
        val cliente = Cliente(nombre.trim(), telefono.trim())
        clientes.add(cliente)
        _resumen.value = crearResumen()
    }

    override fun registrarPedido(cantidad: Int) {
        require(clientes.isNotEmpty()) { "Primero debes registrar un cliente." }
        val pedido = Pedido(id = pedidos.size + 1, producto = catalogo.first(), cantidad = cantidad)
        pedidos.add(pedido)
        _resumen.value = crearResumen()
    }

    private fun crearResumen() = ResumenPizzeria(
        totalClientes = clientes.size,
        totalPedidos = pedidos.size,
        ultimoCliente = clientes.lastOrNull()?.nombre ?: "Sin clientes",
        pedidosRecientes = pedidos.takeLast(5).reversed()
    )
}
