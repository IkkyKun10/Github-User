package org.riezki.githubuser.domain.model

/**
 * @author riezky maisyar
 */

data class SearchResult(
    val totalCount: Int,
    val incompleteResults: Boolean,
    val items: List<User>
)
