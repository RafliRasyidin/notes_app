package com.rasyidin.notes_app.di

import com.rasyidin.notes_app.data.repository.NoteRepositoryImpl
import com.rasyidin.notes_app.domain.repository.NoteRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val repositoryModule = module {
    singleOf(::NoteRepositoryImpl).bind(NoteRepository::class)
}