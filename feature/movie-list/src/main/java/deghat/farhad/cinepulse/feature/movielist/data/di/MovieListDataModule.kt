package deghat.farhad.cinepulse.feature.movielist.data.di

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import deghat.farhad.cinepulse.feature.movielist.data.remote.TmdbMovieGenresApi
import deghat.farhad.cinepulse.feature.movielist.data.remote.TmdbMovieListApi
import deghat.farhad.cinepulse.feature.movielist.data.repository.MovieListRepositoryImpl
import deghat.farhad.cinepulse.feature.movielist.domain.repository.MovieListRepository
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
abstract class MovieListDataBindingsModule {
    @Binds
    abstract fun bindMovieListRepository(
        repository: MovieListRepositoryImpl
    ): MovieListRepository
}

@Module
@InstallIn(SingletonComponent::class)
object MovieListDataModule {
    @Provides
    fun provideTmdbMovieListApi(
        retrofit: Retrofit
    ): TmdbMovieListApi = retrofit.create(TmdbMovieListApi::class.java)

    @Provides
    fun provideTmdbMovieGenresApi(
        retrofit: Retrofit
    ): TmdbMovieGenresApi = retrofit.create(TmdbMovieGenresApi::class.java)
}
