package org.riezki.githubuser.presenter.detail_user.screen

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.skydoves.landscapist.glide.GlideImage
import org.riezki.githubuser.R
import org.riezki.githubuser.domain.model.UserDetail
import org.riezki.githubuser.presenter.detail_user.component.InfoRow
import org.riezki.githubuser.presenter.detail_user.component.RowChips
import org.riezki.githubuser.presenter.detail_user.state.DetailUserState

@Composable
fun DetailScreen(
    modifier: Modifier = Modifier,
    state: DetailUserState,
    contentPadding: PaddingValues,
    onRetry: () -> Unit = {}
) {
    val context = LocalContext.current

    LaunchedEffect(state.error) {
        if (state.error.isNotEmpty()) {
            Toast.makeText(context, state.error, Toast.LENGTH_SHORT).show()
        }
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        when {
            state.isLoading -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(contentPadding),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                    Spacer(Modifier.height(12.dp))
                    Text(text = stringResource(R.string.loading_user_detail))
                }
            }

            state.error.isNotBlank() && state.userDetail == null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(contentPadding)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = state.error,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(Modifier.height(8.dp))
                    TextButton(
                        onClick = onRetry
                    ) {
                        Text(stringResource(R.string.retry))
                    }
                }
            }

            else -> {
                state.userDetail?.let { user ->
                    DetailContent(user, contentPadding)
                }
            }
        }
    }
}

@Composable
private fun DetailContent(
    user: UserDetail,
    contentPadding: PaddingValues
) {
    val scroll = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scroll)
            .padding(contentPadding)
            .padding(16.dp)
    ) {

        GlideImage(
            imageModel = {
                user.avatarUrl
            },
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .height(180.dp)
                .clip(RoundedCornerShape(12.dp)),
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = user.name.ifBlank { user.username },
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        if (user.name.isNotBlank()) {
            Text(
                text = "@${user.username}",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }

        Spacer(Modifier.height(16.dp))

        RowChips(
            followers = user.followers,
            following = user.following,
            repos = user.publicRepos,
            gists = user.publicGists
        )

        Spacer(Modifier.height(16.dp))

        OutlinedCard(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.CenterHorizontally),
        ) {
            Column(
                Modifier.padding(16.dp)
            ) {
                InfoRow(
                    icon = Icons.Default.Person,
                    label = user.company
                )
                InfoRow(
                    icon = Icons.Default.LocationOn,
                    label = user.location
                )
                InfoRow(
                    icon = Icons.Default.Email,
                    label = user.email
                )
                InfoRow(
                    icon = Icons.Default.Person,
                    label = user.htmlUrl
                )
                InfoRow(
                    icon = Icons.Default.Person,
                    label = user.blog
                )
                if (user.bio.isNotBlank()) {
                    HorizontalDivider(Modifier.padding(vertical = 12.dp))
                    Text(
                        text = user.bio,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}
