package org.riezki.githubuser.data.remote

import org.riezki.githubuser.data.remote.model.DetailUserDto
import org.riezki.githubuser.data.remote.model.UserListDtoItem
import org.riezki.githubuser.data.remote.model.UserSearchDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * @author riezky maisyar
 */

interface ApiService {

    @GET("/search/users")
    suspend fun searchQuery(
        @Query("q") query: String
    ) : Response<UserSearchDto>

    @GET("/users")
    suspend fun getAllUsers() : Response<List<UserListDtoItem>>

    @GET("/users/{username}")
    suspend fun getDetailUser(
        @Path("username") username: String
    ) : Response<DetailUserDto>

    companion object {
        const val BASE_URL = "https://api.github.com"
    }
}