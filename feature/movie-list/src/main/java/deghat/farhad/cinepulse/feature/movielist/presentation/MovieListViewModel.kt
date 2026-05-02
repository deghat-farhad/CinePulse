package deghat.farhad.cinepulse.feature.movielist.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieListQuery
import deghat.farhad.cinepulse.feature.movielist.domain.model.MovieListSortField
import deghat.farhad.cinepulse.feature.movielist.domain.model.SortDirection
import deghat.farhad.cinepulse.feature.movielist.domain.usecase.GetMovieGenresUseCase
import deghat.farhad.cinepulse.feature.movielist.domain.usecase.GetMovieListUseCase
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class MovieListViewModel @Inject constructor(
    private val getMovieGenresUseCase: GetMovieGenresUseCase,
    private val getMovieListUseCase: GetMovieListUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(MovieListUiState())
    val uiState: StateFlow<MovieListUiState> = _uiState.asStateFlow()

    init {
        loadMovies()
    }

    fun onSortFieldSelected(sortField: MovieListSortField) {
        updateQuery(_uiState.value.query.copy(sortField = sortField))
    }

    fun onGenreSelected(genreId: Int?) {
        updateQuery(_uiState.value.query.copy(genreId = genreId))
    }

    fun onSortDirectionSelected(sortDirection: SortDirection) {
        updateQuery(_uiState.value.query.copy(sortDirection = sortDirection))
    }

    fun retry() {
        loadMovies()
    }

    private fun updateQuery(query: MovieListQuery) {
        _uiState.update { state ->
            state.copy(query = query)
        }
        loadMovies()
    }

    private fun loadMovies() {
        val query = _uiState.value.query
        _uiState.update { state ->
            state.copy(isLoading = true, errorMessage = null)
        }

        viewModelScope.launch {
            runCatching {
                val genres = getMovieGenresUseCase()
                val movies = getMovieListUseCase(query)
                genres to movies
            }.onSuccess { (genres, movies) ->
                _uiState.update { state ->
                    state.copy(
                        isLoading = false,
                        availableGenres = genres,
                        movies = movies,
                        errorMessage = null
                    )
                }
            }.onFailure { error ->
                _uiState.update { state ->
                    state.copy(
                        isLoading = false,
                        errorMessage = error.message.orEmpty()
                    )
                }
            }
        }
    }
}
