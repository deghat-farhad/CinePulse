package deghat.farhad.cinepulse.feature.moviedetail.presentation

import androidx.lifecycle.viewModelScope
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import deghat.farhad.cinepulse.feature.moviedetail.domain.usecase.GetMovieDetailUseCase
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    private val getMovieDetailUseCase: GetMovieDetailUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val movieId: Long = savedStateHandle.get<Long>(movieIdArgument) ?: 0L

    private val _uiState = MutableStateFlow(MovieDetailUiState())
    val uiState: StateFlow<MovieDetailUiState> = _uiState.asStateFlow()

    init {
        loadMovieDetail()
    }

    fun retry() {
        loadMovieDetail()
    }

    private fun loadMovieDetail() {
        if (movieId <= 0L) {
            _uiState.update { state ->
                state.copy(
                    isLoading = false,
                    movieDetail = null,
                    errorMessage = ""
                )
            }
            return
        }

        _uiState.update { state ->
            state.copy(isLoading = true, errorMessage = null)
        }

        viewModelScope.launch {
            runCatching {
                getMovieDetailUseCase(movieId)
            }.onSuccess { movieDetail ->
                _uiState.update { state ->
                    state.copy(
                        isLoading = false,
                        movieDetail = movieDetail,
                        errorMessage = null
                    )
                }
            }.onFailure { error ->
                _uiState.update { state ->
                    state.copy(
                        isLoading = false,
                        movieDetail = null,
                        errorMessage = error.message.orEmpty()
                    )
                }
            }
        }
    }
}
