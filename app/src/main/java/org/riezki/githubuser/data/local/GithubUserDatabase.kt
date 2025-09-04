package org.riezki.githubuser.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import org.riezki.githubuser.data.local.dao.UserDao
import org.riezki.githubuser.data.local.dao.UserDetailDao
import org.riezki.githubuser.data.local.entity.UserDetailEntity
import org.riezki.githubuser.data.local.entity.UserEntity

/**
 * @author riezky maisyar
 */

@Database(
    entities = [UserEntity::class, UserDetailEntity::class],
    version = 1,
    exportSchema = false
)
abstract class GithubUserDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun userDetailDao(): UserDetailDao
}