package org.riezki.githubuser.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import org.riezki.githubuser.app.route.Route
import org.riezki.githubuser.presenter.detail_user.DetailUserViewModel
import org.riezki.githubuser.presenter.detail_user.screen.DetailScreen
import org.riezki.githubuser.presenter.list_user.ListUserViewModel
import org.riezki.githubuser.presenter.list_user.screen.ListUserScreen
import org.riezki.githubuser.presenter.ui.theme.GithubUserTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            GithubUserTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = Route.ListUserRoute,
                        modifier = Modifier
                            .fillMaxSize()
                    ) {
                        composable<Route.ListUserRoute> {
                            val viewModel = hiltViewModel<ListUserViewModel>()
                            val state = viewModel.state.collectAsStateWithLifecycle()

                            ListUserScreen(
                                state = state.value,
                                onUserClick = {
                                    navController.navigate(Route.DetailUserRoute(it.username))
                                },
                                onEvent = viewModel::onEvent,
                                modifier = Modifier,
                                contentPadding = innerPadding
                            )
                        }

                        composable<Route.DetailUserRoute> {
                            val scope = rememberCoroutineScope()
                            val viewModel = hiltViewModel<DetailUserViewModel>()
                            val state = viewModel.state.collectAsStateWithLifecycle()

                            DetailScreen(
                                state = state.value,
                                contentPadding = innerPadding,
                                onRetry = {
                                    scope.launch {
                                        viewModel.getUserDetail(
                                            state.value.userDetail?.username ?: "Unknown"
                                        )
                                    }
                                },
                                modifier = Modifier
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GithubUserTheme {

    }
}