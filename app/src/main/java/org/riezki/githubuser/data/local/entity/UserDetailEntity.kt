package org.riezki.githubuser.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * @author riezky maisyar
 */

@Entity(tableName = "user_details")
data class UserDetailEntity(
    @PrimaryKey val id: Int,
    val username: String,
    val name: String,
    val avatarUrl: String,
    val company: String,
    val blog: String,
    val location: String,
    val email: String,
    val bio: String,
    val twitterUsername: String,
    val publicRepos: Int,
    val publicGists: Int,
    val followers: Int,
    val following: Int,
    val htmlUrl: String
)