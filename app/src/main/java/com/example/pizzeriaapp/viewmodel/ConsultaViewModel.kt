package com.example.pizzeriaapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.di.Dependencias
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/** Catálogo dinámico expuesto por el repositorio. */
class ConsultaViewModel : ViewModel() {
    private val repositorio = Dependencias.repositorio
    val productos = repositorio.productos
    private val _cargando = MutableStateFlow(false)
    val cargando: StateFlow<Boolean> = _cargando
    private val _mensaje = MutableStateFlow("")
    val mensaje: StateFlow<String> = _mensaje

    fun cargarProductos() {
        if (_cargando.value) return
        viewModelScope.launch {
            _cargando.value = true
            try { delay(450); _mensaje.value = "Catálogo actualizado." }
            catch (e: CancellationException) { throw e }
            catch (e: Exception) { _mensaje.value = e.message ?: "Error al cargar productos." }
            finally { _cargando.value = false }
        }
    }
}
