package com.rasyidin.notes_app.di

import com.rasyidin.notes_app.presentations.screens.detail_note.DetailNoteViewModel
import com.rasyidin.notes_app.presentations.screens.explore.ExploreViewModel
import com.rasyidin.notes_app.presentations.screens.favorite.FavoriteViewModel
import com.rasyidin.notes_app.presentations.screens.home.HomeViewModel
import com.rasyidin.notes_app.presentations.screens.notes.NotesViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::NotesViewModel)
    viewModelOf(::HomeViewModel)
    viewModelOf(::DetailNoteViewModel)
    viewModelOf(::FavoriteViewModel)
    viewModelOf(::ExploreViewModel)
}