package org.riezki.githubuser.data.repository

import androidx.room.withTransaction
import org.riezki.githubuser.data.local.GithubUserDatabase
import org.riezki.githubuser.data.mapper.toDomain
import org.riezki.githubuser.data.mapper.toEntity
import org.riezki.githubuser.data.remote.ApiService
import org.riezki.githubuser.data.utils.ErrorType
import org.riezki.githubuser.data.utils.Resource
import org.riezki.githubuser.domain.GithubRepository
import org.riezki.githubuser.domain.model.SearchResult
import org.riezki.githubuser.domain.model.User
import org.riezki.githubuser.domain.model.UserDetail
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import javax.inject.Inject


/**
 * @author riezky maisyar
 */

class GithubRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val db: GithubUserDatabase,
) : GithubRepository {

    override suspend fun searchUsers(query: String): Resource<SearchResult> {
        return try {
            val resp = apiService.searchQuery(query)
            if (resp.isSuccessful) {
                Resource.Success(
                    resp.body()?.toDomain() ?: SearchResult(
                        0,
                        false,
                        emptyList()
                    )
                )
            } else {
                Resource.Error(
                    statusCode = mapHttpToErrorType(resp.code()),
                    message = "searchUsers failed: ${'$'}{resp.code()} ${'$'}{resp.message()}",
                    data = null
                )
            }
        } catch (e: Exception) {
            Resource.Error(mapException(e), e.message ?: "Unknown error")
        }
    }

    override suspend fun getAllUsers(): Resource<List<User>> {
        return try {
            val resp = apiService.getAllUsers()
            if (resp.isSuccessful) {
                val dataResponse = resp.body()?.map { it.toDomain() } ?: emptyList()

                db.withTransaction {
                    deleteAllUsers()
                    insertUsers(dataResponse)
                }

                val localData = getAllUsersLocal()
                localData
            } else {
                val localData = db.userDao().getAllUsers()?.map { it.toDomain() }
                Resource.Error(
                    statusCode = mapHttpToErrorType(resp.code()),
                    message = "getAllUsers failed: ${'$'}{resp.code()} ${'$'}{resp.message()}",
                    data = localData ?: emptyList()
                )
            }
        } catch (e: Exception) {
            val localData = db.userDao().getAllUsers()?.map { it.toDomain() }
            Resource.Error(
                mapException(e),
                e.message ?: "Unknown error",
                data = localData ?: emptyList()
            )
        }
    }

    override suspend fun getUserDetail(username: String): Resource<UserDetail> {
        return try {
            val resp = apiService.getDetailUser(username)
            if (resp.isSuccessful) {
                val dataResponse = resp.body()?.toDomain()

                db.withTransaction {
                    deleteDetailUserWithUsername(username)
                    insertUserDetail(dataResponse!!)
                }

                val localData = getDetailUserLocal(username)
                localData
            } else {
                val localData = db.userDetailDao().getDetailByUsername(username)?.toDomain()

                Resource.Error(
                    statusCode = mapHttpToErrorType(resp.code()),
                    message = "getUserDetail failed: ${'$'}{resp.code()} ${'$'}{resp.message()}",
                    data = localData
                )
            }
        } catch (e: Exception) {
            val localData = db.userDetailDao().getDetailByUsername(username)?.toDomain()

            Resource.Error(
                mapException(e),
                e.message ?: "Unknown error",
                data = localData
            )
        }
    }

    private suspend fun insertUsers(users: List<User>) {
        db.userDao().insertAll(users.map { it.toEntity() })
    }

    private suspend fun insertUserDetail(detail: UserDetail) {
        db.userDetailDao().insert(detail.toEntity())
    }

    private suspend fun getAllUsersLocal(): Resource<List<User>> {
        return try {
            val list = db.userDao().getAllUsers()?.map { it.toDomain() } ?: emptyList()
            Resource.Success(list)
        } catch (e: Exception) {
            Resource.Error(mapException(e), e.message ?: "Unknown error", emptyList())
        }
    }

    private suspend fun getDetailUserLocal(username: String): Resource<UserDetail> {
        return try {
            val detail = db.userDetailDao().getDetailByUsername(username)?.toDomain()
            if (detail != null) Resource.Success(detail)
            else Resource.Error(ErrorType.UNKNOWN_EXCEPTION, "Detail not found", null)
        } catch (e: Exception) {
            Resource.Error(mapException(e), e.message ?: "Unknown error", null)
        }
    }

    private suspend fun deleteAllUsers() {
        db.userDao().deleteAllUsers()
    }

    private suspend fun deleteDetailUserWithUsername(username: String) {
        db.userDetailDao().deleteDetailWithUsername(username)
    }

    private fun mapHttpToErrorType(code: Int): ErrorType = when (code) {
        in 400..499 -> ErrorType.CLIENT_EXCEPTION
        in 500..599 -> ErrorType.SERVER_EXCEPTION
        else -> ErrorType.HTTP_EXCEPTION
    }

    private fun mapException(e: Exception): ErrorType = when (e) {
        is SocketTimeoutException -> ErrorType.TIMEOUT_EXCEPTION
        is IOException -> ErrorType.IO_EXCEPTION
        is HttpException -> ErrorType.HTTP_EXCEPTION
        else -> ErrorType.UNKNOWN_EXCEPTION
    }
}