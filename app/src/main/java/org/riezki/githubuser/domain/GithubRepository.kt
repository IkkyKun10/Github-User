package org.riezki.githubuser.domain

import org.riezki.githubuser.data.utils.Resource
import org.riezki.githubuser.domain.model.SearchResult
import org.riezki.githubuser.domain.model.User
import org.riezki.githubuser.domain.model.UserDetail


/**
 * @author riezky maisyar
 */

interface GithubRepository {
    suspend fun searchUsers(query: String): Resource<SearchResult>
    suspend fun getAllUsers(): Resource<List<User>>
    suspend fun getUserDetail(username: String): Resource<UserDetail>
}