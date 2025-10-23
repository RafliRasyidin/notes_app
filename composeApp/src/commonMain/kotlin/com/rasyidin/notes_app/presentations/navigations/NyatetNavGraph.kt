package com.rasyidin.notes_app.presentations.navigations

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.toRoute
import com.rasyidin.notes_app.domain.model.ToastAction
import com.rasyidin.notes_app.domain.model.ToastType
import com.rasyidin.notes_app.presentations.screens.detail_note.DetailNoteScreen
import com.rasyidin.notes_app.presentations.screens.home.HomeScreen
import com.rasyidin.notes_app.presentations.screens.splash.SplashScreen

@Composable
fun NyatetNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Navigations.Splash
    ) {
        splashGraph(navController)
        homeGraph(navController)
        noteGraph(navController)
    }
}

fun NavGraphBuilder.splashGraph(navController: NavController) {
    composable<Navigations.Splash> { navBackStack ->
        SplashScreen(
            onSplashEnd = {
                navController.navigate(Navigations.Home) {
                    popUpTo(Navigations.Splash) {
                        inclusive = true
                    }
                }
            }
        )
    }
}

fun NavGraphBuilder.homeGraph(navController: NavController) {
    navigation(
        startDestination = Navigations.Home.Notes,
        route = Navigations.Home::class
    ) {
        composable<Navigations.Home.Notes> {
            HomeScreen(
                onNoteClick = { id ->
                    navController.navigate(Navigations.NoteDetail(id.toInt()))
                },
                onAddMenuClick = {
                    navController.navigate(Navigations.NoteDetail())
                },
                onMenuNotesClick = {

                }
            )
        }
    }
}

fun NavGraphBuilder.noteGraph(navController: NavController) {
    composable<Navigations.NoteDetail> { navBackStack ->
        val noteDetail = navBackStack.toRoute<Navigations.NoteDetail>()
        DetailNoteScreen(
            onNavigateBack = {
                navController.navigateUp()
            },
            id = noteDetail.id
        )
    }
}