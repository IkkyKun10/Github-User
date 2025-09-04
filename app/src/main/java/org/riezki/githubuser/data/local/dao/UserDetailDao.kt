package org.riezki.githubuser.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import org.riezki.githubuser.data.local.entity.UserDetailEntity

/**
 * @author riezky maisyar
 */

@Dao
interface UserDetailDao {
    @Upsert
    suspend fun insert(detail: UserDetailEntity)

    @Query("SELECT * FROM user_details WHERE username = :username LIMIT 1")
    suspend fun getDetailByUsername(username: String): UserDetailEntity?

    @Query("DELETE FROM user_details WHERE username = :username")
    suspend fun deleteDetailWithUsername(username: String)
}