package org.riezki.githubuser.app.route

import kotlinx.serialization.Serializable

/**
 * @author riezky maisyar
 */


@Serializable
sealed interface Route {

    @Serializable
    data class DetailUserRoute(val username: String) : Route

    @Serializable
    data object ListUserRoute : Route

}