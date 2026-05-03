package deghat.farhad.cinepulse.feature.moviedetail.data.di

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import deghat.farhad.cinepulse.feature.moviedetail.data.remote.TmdbMovieDetailApi
import deghat.farhad.cinepulse.feature.moviedetail.data.repository.MovieDetailRepositoryImpl
import deghat.farhad.cinepulse.feature.moviedetail.domain.repository.MovieDetailRepository
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
abstract class MovieDetailDataBindingsModule {
    @Binds
    abstract fun bindMovieDetailRepository(
        repository: MovieDetailRepositoryImpl
    ): MovieDetailRepository
}

@Module
@InstallIn(SingletonComponent::class)
object MovieDetailDataModule {
    @Provides
    fun provideTmdbMovieDetailApi(
        retrofit: Retrofit
    ): TmdbMovieDetailApi = retrofit.create(TmdbMovieDetailApi::class.java)
}
