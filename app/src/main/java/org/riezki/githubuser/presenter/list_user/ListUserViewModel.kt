package org.riezki.githubuser.presenter.list_user

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.riezki.githubuser.domain.GithubRepository
import org.riezki.githubuser.presenter.event.MainEvent
import org.riezki.githubuser.presenter.list_user.state.ListUserState
import javax.inject.Inject

/**
 * @author riezky maisyar
 */

@HiltViewModel
class ListUserViewModel @Inject constructor(
    private val repository: GithubRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ListUserState())
    val state = _state
        .onStart {
            loadAllUsers()
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = _state.value
        )

    fun onEvent(event: MainEvent) {
        when (event) {
            is MainEvent.OnSearchQueryChange -> {
                _state.update {
                    it.copy(query = event.query)
                }
            }

            is MainEvent.OnSearchClicked -> {
                searchUsers()
            }

            MainEvent.OnSearchCleared -> {
                _state.update {
                    it.copy(query = "")
                }

                viewModelScope.launch {
                    loadAllUsers()
                }
            }
        }
    }

    private fun searchUsers() = viewModelScope.launch {
        _state.update {
            it.copy(
                isLoading = true
            )
        }
        repository
            .searchUsers(state.value.query)
            .onSuccess { result ->
                _state.update {
                    it.copy(
                        users = result?.items ?: emptyList(),
                        isLoading = false
                    )
                }
            }
            .onFailure { errorType, message, data ->
                _state.update {
                    it.copy(
                        error = message ?: "Unknown Error",
                        isLoading = false
                    )
                }
            }
    }

    private suspend fun loadAllUsers() {
        _state.update {
            it.copy(
                isLoading = true
            )
        }
        repository
            .getAllUsers()
            .onSuccess { response ->
                _state.update {
                    it.copy(
                        users = response ?: emptyList(),
                        isLoading = false
                    )
                }
            }
            .onFailure { errorType, message, data ->
                _state.update {
                    it.copy(
                        error = message ?: "Unknown Error",
                        isLoading = false,
                        users = data ?: emptyList()
                    )
                }
            }
    }
}