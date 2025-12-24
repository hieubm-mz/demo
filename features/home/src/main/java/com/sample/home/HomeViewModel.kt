package com.sample.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sample.domain.repo.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val movieRepo: MovieRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(value = HomeUiState())
    val uiState = _uiState.asStateFlow()

    private val _event = Channel<HomeEvent>(capacity = Channel.CONFLATED)
    val event = _event.receiveAsFlow()

    init {
        getNowPlayingMovies()
    }

    private fun getNowPlayingMovies() {
        _uiState.value = _uiState.value.copy(isLoading = true)
        viewModelScope.launch {
            try {
                val movies = movieRepo.getNowPlayingMovies()

                _uiState.update { state -> state.copy(movies = movies) }
            } catch (error: Exception) {
                _event.send(HomeEvent.ShowToast(error.message))
            } finally {
                _uiState.update { state -> state.copy(isLoading = false) }
            }
        }
    }
}
