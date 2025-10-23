package com.rasyidin.notes_app.di

import com.rasyidin.notes_app.data.local.db.NyatetDatabase
import com.rasyidin.notes_app.data.repository.NoteRepositoryImpl
import com.rasyidin.notes_app.domain.repository.NoteRepository
import com.rasyidin.notes_app.getRoomDatabase
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val localDataModule = module {
    single { getRoomDatabase(get()) }
    single { get<NyatetDatabase>().getNotesDao() }
    singleOf(::NoteRepositoryImpl).bind(NoteRepository::class)
}