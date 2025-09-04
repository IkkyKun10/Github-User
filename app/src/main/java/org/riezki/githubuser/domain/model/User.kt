package org.riezki.githubuser.domain.model

/**
 * @author riezky maisyar
 */

data class User(
    val id: Int,
    val username: String,
    val avatarUrl: String,
    val htmlUrl: String,
    val type: String
)
