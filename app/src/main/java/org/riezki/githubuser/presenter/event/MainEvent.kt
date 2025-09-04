package org.riezki.githubuser.presenter.event

/**
 * @author riezky maisyar
 */

sealed interface MainEvent {
    data class OnSearchQueryChange(val query: String) : MainEvent
    data object OnSearchClicked : MainEvent
    data object OnSearchCleared : MainEvent
}