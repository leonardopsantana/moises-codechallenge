package com.onepercentbetter.routine.list.presentation.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.onepercentbetter.routine.list.domain.GetGenresUseCase
import com.onepercentbetter.routine.list.domain.GetTopRatedStream
import com.onepercentbetter.routine.list.domain.ListStreamUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class RoutineViewModel(
    private val listStreams: ListStreamUseCase,
    private val listGenres: GetGenresUseCase,
    private val latestStream: GetTopRatedStream
) : ViewModel() {

    private val _uiState = MutableStateFlow<RoutineUIState>(RoutineUIState.Loading)
    val uiState = _uiState.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        initialValue = _uiState.value
    )

    init {
//        viewModelScope.launch {
//            latestStream()
//                .combine(
//                    listGenres()
//                ) { latest, genres ->
//                    Pair(latest, genres)
//                }
//                .onStart {
//                    onLoading()
//                }
//                .onCompletion { loaded() }
//                .catchFailure {
//                    println(">>>> ${it.errorMessage}")
//                }
//                .collect { pair ->
//                    val (latest, genres) = pair
//
//                    _uiState.update {
//                        it.copy(
//                            streamsCarouselContent = genres.map { genreTarget ->
//                                getStreamsByGenre(genreTarget)
//                            },
//                            highlightBanner = getHighlightBanner(latest)
//                        )
//                    }
//                }
//        }
    }

//    private fun loaded() {
//        this._uiState.update {
//            it.copy(isLoading = false)
//        }
//    }
//
//    private fun onLoading() {
//        this._uiState.update {
//            it.copy(isLoading = true)
//        }
//    }
}