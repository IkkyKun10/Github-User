package org.riezki.githubuser.presenter.detail_user.state

import org.riezki.githubuser.domain.model.UserDetail

/**
 * @author riezky maisyar
 */

data class DetailUserState(
    val isLoading: Boolean = true,
    val userDetail: UserDetail? = null,
    val error: String = ""
)