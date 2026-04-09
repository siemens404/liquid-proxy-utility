package com.liquid.proxyutility.feature.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.liquid.proxyutility.domain.usecase.ObserveProfilesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class HomeViewModel @Inject constructor(
    observeProfilesUseCase: ObserveProfilesUseCase
) : ViewModel() {

    val uiState = observeProfilesUseCase()
        .map { profiles ->
            HomeUiState(
                isLoading = false,
                profiles = profiles
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(stopTimeoutMillis = 5_000),
            initialValue = HomeUiState(isLoading = true)
        )
}
