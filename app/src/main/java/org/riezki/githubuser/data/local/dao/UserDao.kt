package org.riezki.githubuser.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import org.riezki.githubuser.data.local.entity.UserEntity

/**
 * @author riezky maisyar
 */

@Dao
interface UserDao {
    @Upsert
    suspend fun insertAll(users: List<UserEntity>)

    @Query("SELECT * FROM users")
    suspend fun getAllUsers(): List<UserEntity>?

    @Query("DELETE FROM users")
    suspend fun deleteAllUsers()
}