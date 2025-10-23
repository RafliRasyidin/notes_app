package com.rasyidin.notes_app

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.rasyidin.notes_app.di.appModule
import com.rasyidin.notes_app.di.localDataModule
import com.rasyidin.notes_app.di.repositoryModule
import com.rasyidin.notes_app.di.viewModelModule
import com.rasyidin.notes_app.presentations.components.ToastHost
import com.rasyidin.notes_app.presentations.navigations.NyatetNavGraph
import com.rasyidin.notes_app.presentations.themes.NyatetTheme
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinApplication
import org.koin.dsl.KoinAppDeclaration

@Composable
@Preview
fun App(
    koinAppDeclaration: KoinAppDeclaration? = null
) {
    KoinApplication(
        application = {
            koinAppDeclaration?.invoke(this)
            modules(
                localDataModule,
                getDatabaseModule(),
                appModule,
                repositoryModule,
                viewModelModule
            )
        }
    ) {
        NyatetTheme {
            val navController = rememberNavController()
            Box(modifier = Modifier.fillMaxSize()) {
                NyatetNavGraph(navController)
                ToastHost()
            }
        }
    }
}