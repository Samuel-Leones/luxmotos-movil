package co.edu.iub.luxmotosmovil.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import co.edu.iub.luxmotosmovil.ui.autenticacion.login.LoginRoute
import co.edu.iub.luxmotosmovil.ui.autenticacion.perfil.PerfilRoute
import co.edu.iub.luxmotosmovil.ui.autenticacion.registro.RegistroRoute
import co.edu.iub.luxmotosmovil.ui.categorias.formulario.CategoriaFormRoute
import co.edu.iub.luxmotosmovil.ui.categorias.lista.CategoriasRoute
import co.edu.iub.luxmotosmovil.ui.clientes.formulario.ClienteFormRoute
import co.edu.iub.luxmotosmovil.ui.clientes.historial.ClienteHistorialRoute
import co.edu.iub.luxmotosmovil.ui.clientes.lista.ClientesRoute
import co.edu.iub.luxmotosmovil.ui.inicio.InicioRoute
import co.edu.iub.luxmotosmovil.ui.inventario.existencias.ExistenciasRoute
import co.edu.iub.luxmotosmovil.ui.inventario.historial.HistorialRoute
import co.edu.iub.luxmotosmovil.ui.inventario.movimiento.MovimientoRoute
import co.edu.iub.luxmotosmovil.ui.panel.PanelRoute
import co.edu.iub.luxmotosmovil.ui.productos.detalle.ProductoDetalleRoute
import co.edu.iub.luxmotosmovil.ui.productos.formulario.ProductoFormRoute
import co.edu.iub.luxmotosmovil.ui.productos.lista.ProductosRoute
import co.edu.iub.luxmotosmovil.ui.proveedores.formulario.ProveedorFormRoute
import co.edu.iub.luxmotosmovil.ui.proveedores.lista.ProveedoresRoute

object Rutas {
    const val LOGIN = "login?expirada={expirada}"
    const val REGISTRO = "registro"
    const val INICIO = "inicio"
    const val PERFIL = "perfil"
    const val PANEL = "panel"

    const val PRODUCTOS = "productos"
    const val PRODUCTO_DETALLE = "producto/{id}"
    const val PRODUCTO_FORM = "producto_form/{id}"

    const val CATEGORIAS = "categorias"
    const val CATEGORIA_FORM = "categoria_form/{id}"

    const val PROVEEDORES = "proveedores"
    const val PROVEEDOR_FORM = "proveedor_form/{id}"

    const val CLIENTES = "clientes"
    const val CLIENTE_FORM = "cliente_form/{id}"
    const val CLIENTE_HISTORIAL = "cliente_historial/{id}"

    const val INVENTARIO = "inventario"
    const val HISTORIAL = "historial/{id}"
    const val MOVIMIENTO = "movimiento/{id}"

    fun login(vencida: Boolean = false) = "login?expirada=$vencida"
    fun productoDetalle(id: Int) = "producto/$id"
    fun productoForm(id: Int) = "producto_form/$id"
    fun categoriaForm(id: Int) = "categoria_form/$id"
    fun proveedorForm(id: Int) = "proveedor_form/$id"
    fun clienteForm(id: Int) = "cliente_form/$id"
    fun clienteHistorial(id: Int) = "cliente_historial/$id"
    fun historial(id: Int) = "historial/$id"
    fun movimiento(id: Int) = "movimiento/$id"
}

private val argId = listOf(navArgument("id") { type = NavType.IntType })

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController(),
    sesionViewModel: SesionViewModel = hiltViewModel()
) {
    LaunchedEffect(Unit) {
        sesionViewModel.expirada.collect { navController.irAlLogin(vencida = true) }
    }

    NavHost(navController = navController, startDestination = Rutas.LOGIN) {

        // ---------- Autenticación ----------
        composable(
            route = Rutas.LOGIN,
            arguments = listOf(navArgument("expirada") {
                type = NavType.BoolType
                defaultValue = false
            })
        ) {
            LoginRoute(
                onRegistro = { navController.navigate(Rutas.REGISTRO) },
                onAutenticado = {
                    navController.navigate(Rutas.INICIO) {
                        popUpTo(navController.graph.id) { inclusive = true }
                    }
                }
            )
        }
        composable(Rutas.REGISTRO) {
            RegistroRoute(
                onAtras = { navController.popBackStack() },
                onRegistrado = { navController.popBackStack() }
            )
        }
        composable(Rutas.PERFIL) {
            PerfilRoute(
                onAtras = { navController.popBackStack() },
                onSesionCerrada = { navController.irAlLogin() }
            )
        }

        // ---------- Inicio ----------
        composable(Rutas.INICIO) {
            InicioRoute(
                onPanel = { navController.navigate(Rutas.PANEL) },
                onProductos = { navController.navigate(Rutas.PRODUCTOS) },
                onCategorias = { navController.navigate(Rutas.CATEGORIAS) },
                onProveedores = { navController.navigate(Rutas.PROVEEDORES) },
                onClientes = { navController.navigate(Rutas.CLIENTES) },
                onInventario = { navController.navigate(Rutas.INVENTARIO) },
                onPerfil = { navController.navigate(Rutas.PERFIL) },
                onSesionCerrada = { navController.irAlLogin() }
            )
        }

        // ---------- Panel ----------
        composable(Rutas.PANEL) {
            PanelRoute(
                onAtras = { navController.popBackStack() },
                onInventario = { navController.navigate(Rutas.INVENTARIO) }
            )
        }

        // ---------- Productos ----------
        composable(Rutas.PRODUCTOS) {
            ProductosRoute(
                onAtras = { navController.popBackStack() },
                onNuevo = { navController.navigate(Rutas.productoForm(-1)) },
                onDetalle = { navController.navigate(Rutas.productoDetalle(it)) }
            )
        }
        composable(Rutas.PRODUCTO_DETALLE, arguments = argId) {
            ProductoDetalleRoute(
                onAtras = { navController.popBackStack() },
                onEditar = { navController.navigate(Rutas.productoForm(it)) },
                onHistorial = { navController.navigate(Rutas.historial(it)) },
                onMovimiento = { navController.navigate(Rutas.movimiento(it)) }
            )
        }
        composable(Rutas.PRODUCTO_FORM, arguments = argId) {
            ProductoFormRoute(
                onAtras = { navController.popBackStack() },
                onGuardado = { navController.popBackStack() }
            )
        }

        // ---------- Categorías ----------
        composable(Rutas.CATEGORIAS) {
            CategoriasRoute(
                onAtras = { navController.popBackStack() },
                onNueva = { navController.navigate(Rutas.categoriaForm(-1)) },
                onEditar = { navController.navigate(Rutas.categoriaForm(it)) }
            )
        }
        composable(Rutas.CATEGORIA_FORM, arguments = argId) {
            CategoriaFormRoute(
                onAtras = { navController.popBackStack() },
                onGuardado = { navController.popBackStack() }
            )
        }

        // ---------- Proveedores ----------
        composable(Rutas.PROVEEDORES) {
            ProveedoresRoute(
                onAtras = { navController.popBackStack() },
                onNuevo = { navController.navigate(Rutas.proveedorForm(-1)) },
                onEditar = { navController.navigate(Rutas.proveedorForm(it)) }
            )
        }
        composable(Rutas.PROVEEDOR_FORM, arguments = argId) {
            ProveedorFormRoute(
                onAtras = { navController.popBackStack() },
                onGuardado = { navController.popBackStack() }
            )
        }

        // ---------- Clientes ----------
        composable(Rutas.CLIENTES) {
            ClientesRoute(
                onAtras = { navController.popBackStack() },
                onNuevo = { navController.navigate(Rutas.clienteForm(-1)) },
                onEditar = { navController.navigate(Rutas.clienteForm(it)) },
                onHistorial = { navController.navigate(Rutas.clienteHistorial(it)) }
            )
        }
        composable(Rutas.CLIENTE_FORM, arguments = argId) {
            ClienteFormRoute(
                onAtras = { navController.popBackStack() },
                onGuardado = { navController.popBackStack() }
            )
        }
        composable(Rutas.CLIENTE_HISTORIAL, arguments = argId) {
            ClienteHistorialRoute(onAtras = { navController.popBackStack() })
        }

        // ---------- Inventario ----------
        composable(Rutas.INVENTARIO) {
            ExistenciasRoute(
                onAtras = { navController.popBackStack() },
                onHistorial = { navController.navigate(Rutas.historial(it)) }
            )
        }
        composable(Rutas.HISTORIAL, arguments = argId) {
            HistorialRoute(
                onAtras = { navController.popBackStack() },
                onMovimiento = { navController.navigate(Rutas.movimiento(it)) }
            )
        }
        composable(Rutas.MOVIMIENTO, arguments = argId) {
            MovimientoRoute(
                onAtras = { navController.popBackStack() },
                onRegistrado = { navController.popBackStack() }
            )
        }
    }
}

private fun NavHostController.irAlLogin(vencida: Boolean = false) {
    navigate(Rutas.login(vencida)) {
        popUpTo(graph.id) { inclusive = true }
    }
}
