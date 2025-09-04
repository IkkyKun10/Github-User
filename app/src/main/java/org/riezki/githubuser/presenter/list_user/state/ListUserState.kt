package org.riezki.githubuser.presenter.list_user.state

import org.riezki.githubuser.domain.model.User

/**
 * @author riezky maisyar
 */

data class ListUserState(
    val isLoading: Boolean = true,
    val users: List<User> = emptyList(),
    val error: String = "",
    val query: String = ""
)