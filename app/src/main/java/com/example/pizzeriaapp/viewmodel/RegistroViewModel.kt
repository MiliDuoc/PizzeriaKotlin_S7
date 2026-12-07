package com.example.pizzeriaapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.di.Dependencias
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/** Controla la validación de entradas y los registros, no dibuja formularios. */
class RegistroViewModel : ViewModel() {
    private val repositorio = Dependencias.repositorio
    val resumen = repositorio.resumen
    private val _mensaje = MutableStateFlow("")
    val mensaje: StateFlow<String> = _mensaje
    private val _cargando = MutableStateFlow(false)
    val cargando: StateFlow<Boolean> = _cargando
    private val _operacion = MutableStateFlow("")
    val operacion: StateFlow<String> = _operacion

    fun registrarCliente(nombre: String, telefono: String) = ejecutar("Registrando cliente...") {
        repositorio.registrarCliente(nombre, telefono)
        "Cliente registrado correctamente."
    }

    fun registrarPedido(cantidadTexto: String) = ejecutar("Procesando pedido...") {
        val cantidad = cantidadTexto.toIntOrNull()
            ?: throw IllegalArgumentException("Ingresa una cantidad válida.")
        repositorio.registrarPedido(cantidad)
        "Pedido registrado correctamente."
    }

    private fun ejecutar(operacion: String, accion: () -> String) {
        if (_cargando.value) return
        viewModelScope.launch {
            _cargando.value = true
            _operacion.value = operacion
            try {
                delay(400)
                _mensaje.value = accion()
            } catch (e: CancellationException) { throw e }
            catch (e: Exception) { _mensaje.value = e.message ?: "Ocurrió un error." }
            finally { _cargando.value = false; _operacion.value = "" }
        }
    }
}
