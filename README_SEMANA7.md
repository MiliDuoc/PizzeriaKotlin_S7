# PizzeriaApp — Semana 7, MVVM + SOLID + KISS

## Estructura

- `datos`: modelos (`Cliente`, `Producto`, `Pedido`), `RepositorioPizzeria` (contrato) y `PizzeriaRepositorio` (implementación en memoria).
- `utilidades`: validaciones y formato monetario.
- `app/viewmodel`: `MainViewModel`, `RegistroViewModel` y `ConsultaViewModel`.
- `app/di`: `Dependencias`, proveedor compartido del repositorio (inyección sencilla de dependencias).
- `app/ui/pantallas`: pantallas separadas y sin lógica de negocio.
- `app/ui/componentes`: componente reutilizable `ContenedorSeccion`.
- `app/ui/navegacion`: `Pantalla` (`enum class` para navegación segura).
- `MainActivity`: punto de entrada sin lógica de negocio.

## Principios aplicados

- **MVVM**: las vistas observan `StateFlow` de sus respectivos ViewModels y envían eventos, sin acceder directamente al repositorio.
- **SRP**: cada pantalla, ViewModel y repositorio tiene una responsabilidad explícita.
- **DIP**: los ViewModels dependen de la interfaz `RepositorioPizzeria` mediante el objeto proveedor `Dependencias`.
- **KISS**: no se agregó base de datos, servidor ni framework de inyección innecesario; los datos siguen siendo locales/en memoria.

## Pruebas a realizar en el AVD

1. Ejecutar: `./gradlew.bat assembleDebug` y `./gradlew.bat installDebug`.
2. Inicio: observar resumen con 1 cliente y 1 pedido; regenerar resumen y verificar progreso.
3. Clientes: registrar `Pedro Soto`, teléfono `987654321`; volver a Inicio y observar 2 clientes y el último nombre nuevo.
4. Pedidos: registrar 2 pizzas; comprobar 2 pedidos y el total del pedido reciente.
5. Validaciones: teléfono incorrecto, nombre vacío y cantidad 0 o 101; se deben mostrar mensajes y no incrementar contadores.
6. Productos: verificar que la pantalla usa la lista que proporciona `ConsultaViewModel` desde `RepositorioPizzeria`.
7. Navegación: abrir cada opción y comprobar que las transiciones Fade In/Out funcionan.

## Evidencias solicitadas

- Captura de la estructura `datos`, `utilidades`, `viewmodel`, `ui/pantallas`, `ui/componentes` y `ui/navegacion`.
- Captura del resumen inicial y otra después de registrar cliente/pedido.
- Opcional: captura del código `RepositorioPizzeria` y sus ViewModels para facilitar revisión arquitectónica.

**Nota**: la base de datos es una lista en memoria; al cerrar el proceso Android, el estado vuelve a datos de demostración. No es persistencia permanente.
