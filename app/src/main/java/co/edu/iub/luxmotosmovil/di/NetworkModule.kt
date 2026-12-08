package co.edu.iub.luxmotosmovil.di

import co.edu.iub.luxmotosmovil.data.remote.AuthInterceptor
import co.edu.iub.luxmotosmovil.data.remote.AuthApi
import co.edu.iub.luxmotosmovil.data.remote.CategoriasApi
import co.edu.iub.luxmotosmovil.data.remote.ClientesApi
import co.edu.iub.luxmotosmovil.data.remote.InventarioApi
import co.edu.iub.luxmotosmovil.data.remote.PanelApi
import co.edu.iub.luxmotosmovil.data.remote.ProductosApi
import co.edu.iub.luxmotosmovil.data.remote.ProveedoresApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import java.util.concurrent.TimeUnit
import javax.inject.Singleton
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    private const val URL_BASE = "http://10.0.2.2:8000/"

    @Provides
    @Singleton
    fun provideOkHttp(authInterceptor: AuthInterceptor): OkHttpClient {
        val log = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BASIC }
        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(log)
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(cliente: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl(URL_BASE)
            .client(cliente)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides @Singleton
    fun provideAuthApi(retrofit: Retrofit): AuthApi = retrofit.create(AuthApi::class.java)

    @Provides @Singleton
    fun providePanelApi(retrofit: Retrofit): PanelApi = retrofit.create(PanelApi::class.java)

    @Provides @Singleton
    fun provideProductosApi(retrofit: Retrofit): ProductosApi = retrofit.create(ProductosApi::class.java)

    @Provides @Singleton
    fun provideCategoriasApi(retrofit: Retrofit): CategoriasApi = retrofit.create(CategoriasApi::class.java)

    @Provides @Singleton
    fun provideProveedoresApi(retrofit: Retrofit): ProveedoresApi = retrofit.create(ProveedoresApi::class.java)

    @Provides @Singleton
    fun provideClientesApi(retrofit: Retrofit): ClientesApi = retrofit.create(ClientesApi::class.java)

    @Provides @Singleton
    fun provideInventarioApi(retrofit: Retrofit): InventarioApi = retrofit.create(InventarioApi::class.java)
}
