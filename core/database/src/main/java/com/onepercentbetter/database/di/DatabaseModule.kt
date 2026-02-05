package com.onepercentbetter.database.di

import androidx.room.Room
import com.onepercentbetter.database.data.database.OPBDatabase
import com.onepercentbetter.database.data.database.OPBDatabase.Companion.DATABASE_NAME
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

object DatabaseModule {
    val module = module {
        single {
            Room.databaseBuilder(androidContext(), OPBDatabase::class.java, DATABASE_NAME)
                .fallbackToDestructiveMigration()
                .build()
        }
        single { OPBDatabase.getInstance(get()) }
        single { get<OPBDatabase>().favoriteDao() }
        single { get<OPBDatabase>().categoryDao() }
        single { get<OPBDatabase>().goalDao() }
    }
}
