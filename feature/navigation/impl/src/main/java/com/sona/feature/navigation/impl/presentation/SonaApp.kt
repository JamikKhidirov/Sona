package com.sona.feature.navigation.impl.presentation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.sona.core.ui.component.MiniPlayer
import com.sona.core.ui.component.SonaBackground
import com.sona.core.ui.theme.SonaTheme
import com.sona.feature.comments.api.CommentsDestination
import com.sona.feature.comments.impl.presentation.CommentsRoute
import com.sona.feature.detailmusic.api.DetailMusicDestination
import com.sona.feature.detailmusic.impl.presentation.DetailMusicRoute
import com.sona.feature.favorites.api.FavoritesDestination
import com.sona.feature.favorites.impl.presentation.FavoritesRoute
import com.sona.feature.home.api.HomeDestination
import com.sona.feature.home.impl.presentation.HomeRoute
import com.sona.feature.musiclist.api.MusicListDestination
import com.sona.feature.musiclist.impl.presentation.MusicListRoute
import com.sona.feature.navigation.api.SonaDestination
import com.sona.feature.navigation.api.TopLevelDestination
import com.sona.feature.navigation.impl.presentation.components.SonaBottomBar
import com.sona.feature.player.api.PlayerDestination
import com.sona.feature.player.impl.presentation.PlayerIntent
import com.sona.feature.player.impl.presentation.PlayerScreen
import com.sona.feature.player.impl.presentation.PlayerViewModel
import com.sona.feature.profile.api.ProfileDestination
import com.sona.feature.profile.impl.presentation.ProfileRoute
import com.sona.feature.searchmusic.api.SearchDestination
import com.sona.feature.searchmusic.impl.presentation.SearchRoute
import com.sona.feature.settings.api.SettingsDestination
import com.sona.feature.settings.impl.presentation.SettingsRoute
import com.sona.feature.splashscreen.api.SplashDestination
import com.sona.feature.splashscreen.impl.presentation.SplashScreen
import kotlin.reflect.KClass

private val topLevelDestinations: Set<KClass<out SonaDestination>> = setOf(
    HomeDestination::class,
    SearchDestination::class,
    FavoritesDestination::class,
    ProfileDestination::class,
)

@Composable
fun SonaApp(
    viewModelFactory: ViewModelProvider.Factory,
    modifier: Modifier = Modifier,
) {
    val appViewModel: AppViewModel = viewModel(factory = viewModelFactory)
    val appState by appViewModel.state.collectAsStateWithLifecycle()

    SonaTheme(themeMode = appState.themeMode) {
        val navController = rememberNavController()
        val playerViewModel: PlayerViewModel = viewModel(factory = viewModelFactory)
        val playerState by playerViewModel.state.collectAsStateWithLifecycle()

        val currentEntry by navController.currentBackStackEntryAsState()
        val currentDestination: NavDestination? = currentEntry?.destination

        val showBottomBar = currentDestination?.let { destination ->
            topLevelDestinations.any { destination.hasRoute(it) }
        } == true
        val showMiniPlayer = playerState.track != null &&
                currentDestination?.hasRoute(PlayerDestination::class) != true &&
                currentDestination?.hasRoute(SplashDestination::class) != true

        fun navigateTopLevel(destination: TopLevelDestination) {
            navController.navigate(destination) {
                popUpTo<HomeDestination> { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }

        fun openTrack(trackId: String) {
            navController.navigate(DetailMusicDestination(trackId = trackId))
        }

        fun openCollection(source: String, id: String, title: String) {
            navController.navigate(
                MusicListDestination(source = source, id = id, title = title),
            )
        }

        SonaBackground(modifier = modifier.fillMaxSize()) {
            Box(modifier = Modifier.fillMaxSize()) {
                NavHost(
                    navController = navController,
                    startDestination = SplashDestination,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            bottom = (if (showMiniPlayer) 72.dp else 0.dp) +
                                    (if (showBottomBar) 80.dp else 0.dp),
                        ),
                    enterTransition = {
                        fadeIn(animationSpec = tween(260)) +
                                slideInHorizontally(animationSpec = tween(260)) { it / 14 }
                    },
                    exitTransition = { fadeOut(animationSpec = tween(180)) },
                    popEnterTransition = {
                        fadeIn(animationSpec = tween(220)) +
                                slideInHorizontally(animationSpec = tween(220)) { -it / 14 }
                    },
                    popExitTransition = {
                        fadeOut(animationSpec = tween(180)) +
                                slideOutHorizontally(animationSpec = tween(220)) { it / 14 }
                    },
                ) {
                    composable<SplashDestination> {
                        SplashScreen(
                            onFinished = {
                                navController.navigate(HomeDestination) {
                                    popUpTo<SplashDestination> { inclusive = true }
                                    launchSingleTop = true
                                }
                            },
                        )
                    }

                    composable<HomeDestination> {
                        HomeRoute(
                            viewModelFactory = viewModelFactory,
                            onOpenTrack = ::openTrack,
                            onOpenList = ::openCollection,
                            onOpenSearch = { navigateTopLevel(SearchDestination) },
                            onOpenSettings = { navController.navigate(SettingsDestination) },
                        )
                    }

                    composable<SearchDestination> {
                        SearchRoute(
                            viewModelFactory = viewModelFactory,
                            onOpenTrack = ::openTrack,
                            onOpenArtist = { id, name ->
                                openCollection("artist", id, name)
                            },
                            onOpenPlaylist = { id, name ->
                                openCollection("playlist", id, name)
                            },
                        )
                    }

                    composable<FavoritesDestination> {
                        FavoritesRoute(
                            viewModelFactory = viewModelFactory,
                            onOpenTrack = ::openTrack,
                        )
                    }

                    composable<ProfileDestination> {
                        ProfileRoute(
                            viewModelFactory = viewModelFactory,
                            onOpenTrack = ::openTrack,
                            onOpenSettings = { navController.navigate(SettingsDestination) },
                            onOpenFavorites = { navigateTopLevel(FavoritesDestination) },
                        )
                    }

                    composable<SettingsDestination> {
                        SettingsRoute(
                            viewModelFactory = viewModelFactory,
                            onBack = { navController.popBackStack() },
                        )
                    }

                    composable<DetailMusicDestination> { entry ->
                        val destination = entry.toRoute<DetailMusicDestination>()
                        DetailMusicRoute(
                            viewModelFactory = viewModelFactory,
                            trackId = destination.trackId,
                            onBack = { navController.popBackStack() },
                            onOpenTrack = ::openTrack,
                            onOpenArtist = { id, name ->
                                openCollection("artist", id, name)
                            },
                            onOpenComments = { commentsTrackId, title ->
                                navController.navigate(
                                    CommentsDestination(trackId = commentsTrackId, trackTitle = title),
                                )
                            },
                        )
                    }

                    composable<MusicListDestination> { entry ->
                        val destination = entry.toRoute<MusicListDestination>()
                        MusicListRoute(
                            viewModelFactory = viewModelFactory,
                            source = destination.source,
                            id = destination.id,
                            title = destination.title,
                            onBack = { navController.popBackStack() },
                            onOpenTrack = ::openTrack,
                        )
                    }

                    composable<CommentsDestination> { entry ->
                        val destination = entry.toRoute<CommentsDestination>()
                        CommentsRoute(
                            viewModelFactory = viewModelFactory,
                            trackId = destination.trackId,
                            trackTitle = destination.trackTitle,
                            onBack = { navController.popBackStack() },
                        )
                    }

                    composable<PlayerDestination> {
                        PlayerScreen(
                            viewModel = playerViewModel,
                            onBack = { navController.popBackStack() },
                        )
                    }
                }

                Column(modifier = Modifier.align(Alignment.BottomCenter)) {
                    if (showMiniPlayer) {
                        MiniPlayer(
                            track = playerState.track,
                            isPlaying = playerState.player.isPlaying,
                            progress = playerState.player.progress,
                            onTogglePlayPause = {
                                playerViewModel.onIntent(PlayerIntent.TogglePlayPause)
                            },
                            onNext = { playerViewModel.onIntent(PlayerIntent.Next) },
                            onOpen = {
                                navController.navigate(PlayerDestination) {
                                    launchSingleTop = true
                                }
                            },
                        )
                    }

                    if (showBottomBar) {
                        SonaBottomBar(
                            currentDestination = currentDestination,
                            onNavigate = ::navigateTopLevel,
                        )
                    }
                }
            }
        }
    }
}
