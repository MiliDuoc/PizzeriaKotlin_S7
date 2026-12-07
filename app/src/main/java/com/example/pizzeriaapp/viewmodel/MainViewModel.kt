package com.example.pizzeriaapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.di.Dependencias
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/** Estado y eventos de la pantalla Inicio; sin referencias a Compose. */
class MainViewModel : ViewModel() {
    private val repositorio = Dependencias.repositorio
    val resumen = repositorio.resumen
    private val _cargando = MutableStateFlow(false)
    val cargando: StateFlow<Boolean> = _cargando
    private val _mensaje = MutableStateFlow("")
    val mensaje: StateFlow<String> = _mensaje
    private val _operacion = MutableStateFlow("")
    val operacion: StateFlow<String> = _operacion

    fun cargarResumen() {
        if (_cargando.value) return
        viewModelScope.launch {
            _cargando.value = true
            _operacion.value = "Generando resumen..."
            try {
                delay(850)
                // StateFlow del repositorio ya emite cambios automáticamente.
                _mensaje.value = "Resumen actualizado correctamente."
            } catch (e: CancellationException) { throw e }
            catch (e: Exception) { _mensaje.value = e.message ?: "No se pudo cargar el resumen." }
            finally { _cargando.value = false; _operacion.value = "" }
        }
    }
}
