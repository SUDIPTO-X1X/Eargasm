/*
 * ArchiveTune (2026)
 * © Rukamori — github.com/rukamori
 * GPL-3.0 License | Contributors: see git history
 * Do not remove or alter this notice. - Per GPL-3.0 Section 4 & Section 5
 */

package com.eargasm.music.ads.presentation

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import com.eargasm.music.ads.domain.OpenSupportPageUseCase
import com.eargasm.music.ads.domain.SupportPageOpenResult
import javax.inject.Inject

internal sealed interface SupportEargasmScreenState {
    @Immutable
    data object Loading : SupportEargasmScreenState

    @Immutable
    data object Success : SupportEargasmScreenState

    @Immutable
    data object Empty : SupportEargasmScreenState

    @Immutable
    data class Error(
        val reason: SupportEargasmError,
    ) : SupportEargasmScreenState
}

internal enum class SupportEargasmError {
    PageUnavailable,
}

internal enum class SupportEargasmUiEvent {
    OpenFailed,
}

@HiltViewModel
internal class SupportEargasmViewModel
    @Inject
    constructor(
        private val openSupportPage: OpenSupportPageUseCase,
    ) : ViewModel() {
        private val _screenState =
            MutableStateFlow<SupportEargasmScreenState>(SupportEargasmScreenState.Success)
        val screenState: StateFlow<SupportEargasmScreenState> = _screenState.asStateFlow()

        private val eventChannel = Channel<SupportEargasmUiEvent>(Channel.BUFFERED)
        val events = eventChannel.receiveAsFlow()

        fun onSupportEargasmClick() {
            if (_screenState.value is SupportEargasmScreenState.Loading) return
            _screenState.value = SupportEargasmScreenState.Loading
            when (openSupportPage()) {
                SupportPageOpenResult.Opened -> {
                    _screenState.value = SupportEargasmScreenState.Success
                }

                SupportPageOpenResult.Unavailable -> {
                    _screenState.value =
                        SupportEargasmScreenState.Error(SupportEargasmError.PageUnavailable)
                    eventChannel.trySend(SupportEargasmUiEvent.OpenFailed)
                }
            }
        }
    }
