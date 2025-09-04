package org.riezki.githubuser.presenter.list_user.screen

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import org.riezki.githubuser.domain.model.User
import org.riezki.githubuser.presenter.event.MainEvent
import org.riezki.githubuser.presenter.list_user.component.FieldSearchComponent
import org.riezki.githubuser.presenter.list_user.component.ItemListUser
import org.riezki.githubuser.presenter.list_user.state.ListUserState

@Composable
fun ListUserScreen(
    state: ListUserState,
    onUserClick: (User) -> Unit,
    onEvent: (MainEvent) -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val keyboardController = LocalSoftwareKeyboardController.current

    LaunchedEffect(state.error) {
        if (state.error.isNotEmpty()) {
            Toast.makeText(context, state.error, Toast.LENGTH_SHORT).show()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
    ) {
        FieldSearchComponent(
            query = state.query,
            onQueryChange = {
                onEvent(MainEvent.OnSearchQueryChange(it))
            },
            onClear = {
                onEvent(MainEvent.OnSearchCleared)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(contentPadding),
            onSearch = {
                keyboardController?.hide()
                onEvent(MainEvent.OnSearchClicked)
            }
        )

        Spacer(modifier = Modifier.height(4.dp))

        LazyColumn(
            contentPadding = PaddingValues(vertical = 4.dp),
        ) {
            when {
                state.isLoading -> {
                    item {
                        CircularProgressIndicator(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp)
                                .wrapContentSize(Alignment.Center)
                        )
                    }
                }

                else -> {
                    items(
                        items = state.users,
                        key = { it.id }
                    ) { user ->
                        ItemListUser(
                            user = user,
                            modifier = Modifier.padding(vertical = 6.dp)
                        ) {
                            onUserClick(it)
                        }
                    }
                }
            }
        }
    }
}