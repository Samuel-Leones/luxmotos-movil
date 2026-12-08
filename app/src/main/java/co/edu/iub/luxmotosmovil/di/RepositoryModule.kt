package co.edu.iub.luxmotosmovil.di

import co.edu.iub.luxmotosmovil.data.repository.AuthRepositoryImpl
import co.edu.iub.luxmotosmovil.data.repository.CategoriaRepositoryImpl
import co.edu.iub.luxmotosmovil.data.repository.ClienteRepositoryImpl
import co.edu.iub.luxmotosmovil.data.repository.InventarioRepositoryImpl
import co.edu.iub.luxmotosmovil.data.repository.PanelRepositoryImpl
import co.edu.iub.luxmotosmovil.data.repository.ProductoRepositoryImpl
import co.edu.iub.luxmotosmovil.data.repository.ProveedorRepositoryImpl
import co.edu.iub.luxmotosmovil.domain.repository.AuthRepository
import co.edu.iub.luxmotosmovil.domain.repository.CategoriaRepository
import co.edu.iub.luxmotosmovil.domain.repository.ClienteRepository
import co.edu.iub.luxmotosmovil.domain.repository.InventarioRepository
import co.edu.iub.luxmotosmovil.domain.repository.PanelRepository
import co.edu.iub.luxmotosmovil.domain.repository.ProductoRepository
import co.edu.iub.luxmotosmovil.domain.repository.ProveedorRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds @Singleton
    abstract fun bindAuth(impl: AuthRepositoryImpl): AuthRepository

    @Binds @Singleton
    abstract fun bindPanel(impl: PanelRepositoryImpl): PanelRepository

    @Binds @Singleton
    abstract fun bindProducto(impl: ProductoRepositoryImpl): ProductoRepository

    @Binds @Singleton
    abstract fun bindCategoria(impl: CategoriaRepositoryImpl): CategoriaRepository

    @Binds @Singleton
    abstract fun bindProveedor(impl: ProveedorRepositoryImpl): ProveedorRepository

    @Binds @Singleton
    abstract fun bindCliente(impl: ClienteRepositoryImpl): ClienteRepository

    @Binds @Singleton
    abstract fun bindInventario(impl: InventarioRepositoryImpl): InventarioRepository
}
