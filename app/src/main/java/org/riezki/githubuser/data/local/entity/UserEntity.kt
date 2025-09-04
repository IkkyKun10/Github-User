package org.riezki.githubuser.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * @author riezky maisyar
 */

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: Int,
    val username: String,
    val avatarUrl: String,
    val htmlUrl: String,
    val type: String
)