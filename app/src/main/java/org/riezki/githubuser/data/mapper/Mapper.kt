package org.riezki.githubuser.data.mapper

import org.riezki.githubuser.data.local.entity.UserDetailEntity
import org.riezki.githubuser.data.local.entity.UserEntity
import org.riezki.githubuser.data.remote.model.DetailUserDto
import org.riezki.githubuser.data.remote.model.ItemsItem
import org.riezki.githubuser.data.remote.model.UserListDtoItem
import org.riezki.githubuser.data.remote.model.UserSearchDto
import org.riezki.githubuser.domain.model.SearchResult
import org.riezki.githubuser.domain.model.User
import org.riezki.githubuser.domain.model.UserDetail

/**
 * @author riezky maisyar
 */

fun UserListDtoItem.toDomain(): User = User(
    id = id ?: 0,
    username = login.orEmpty(),
    avatarUrl = avatarUrl.orEmpty(),
    htmlUrl = htmlUrl.orEmpty(),
    type = type.orEmpty()
)

fun ItemsItem.toDomain(): User = User(
    id = id ?: 0,
    username = login.orEmpty(),
    avatarUrl = avatarUrl.orEmpty(),
    htmlUrl = htmlUrl.orEmpty(),
    type = type.orEmpty()
)

fun DetailUserDto.toDomain(): UserDetail = UserDetail(
    id = id ?: 0,
    username = login.orEmpty(),
    name = name.orEmpty(),
    avatarUrl = avatarUrl.orEmpty(),
    company = company.orEmpty(),
    blog = blog.orEmpty(),
    location = location.orEmpty(),
    email = email?.toString().orEmpty(),
    bio = bio?.toString().orEmpty(),
    twitterUsername = twitterUsername.orEmpty(),
    publicRepos = publicRepos ?: 0,
    publicGists = publicGists ?: 0,
    followers = followers ?: 0,
    following = following ?: 0,
    htmlUrl = htmlUrl.orEmpty()
)

fun UserSearchDto.toDomain(): SearchResult = SearchResult(
    totalCount = totalCount ?: 0,
    incompleteResults = incompleteResults ?: false,
    items = items.orEmpty().filterNotNull().map { it.toDomain() }
)

fun UserEntity.toDomain(): User = User(
    id,
    username,
    avatarUrl,
    htmlUrl,
    type
)

fun UserDetailEntity.toDomain(): UserDetail = UserDetail(
    id,
    username,
    name,
    avatarUrl,
    company,
    blog,
    location,
    email,
    bio,
    twitterUsername,
    publicRepos,
    publicGists,
    followers,
    following,
    htmlUrl
)

fun User.toEntity(): UserEntity = UserEntity(
    id,
    username,
    avatarUrl,
    htmlUrl,
    type
)

fun UserDetail.toEntity(): UserDetailEntity = UserDetailEntity(
    id,
    username,
    name,
    avatarUrl,
    company,
    blog,
    location,
    email,
    bio,
    twitterUsername,
    publicRepos,
    publicGists,
    followers,
    following,
    htmlUrl
)

