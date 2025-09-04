package org.riezki.githubuser.presenter.detail_user

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.riezki.githubuser.app.route.Route.DetailUserRoute
import org.riezki.githubuser.domain.GithubRepository
import org.riezki.githubuser.presenter.detail_user.state.DetailUserState
import javax.inject.Inject

/**
 * @author riezky maisyar
 */

@HiltViewModel
class DetailUserViewModel @Inject constructor(
    private val repository: GithubRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(DetailUserState())
    val state = _state.asStateFlow()

    suspend fun getUserDetail(username: String) {
        _state.update {
            it.copy(
                isLoading = true
            )
        }
        repository
            .getUserDetail(username)
            .onSuccess { result ->
                _state.update {
                    it.copy(
                        userDetail = result,
                        isLoading = false
                    )
                }
            }
            .onFailure { errorType, message, data ->
                _state.update {
                    it.copy(
                        error = message ?: "Unknown Error",
                        isLoading = false,
                        userDetail = data
                    )
                }
            }
    }

    init {
        val username = savedStateHandle.toRoute<DetailUserRoute>().username

        viewModelScope.launch {
            getUserDetail(username)
        }
    }
}