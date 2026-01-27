package com.onepercentbetter.database.di

import androidx.room.Room
import com.onepercentbetter.database.data.database.OPBDatabase
import com.onepercentbetter.database.data.database.OPBDatabase.Companion.DATABASE_NAME
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import kotlin.jvm.java

object DatabaseModule {
    val module = module {
        single { Room.databaseBuilder(androidContext(), OPBDatabase::class.java, DATABASE_NAME).build() }
        single { OPBDatabase.getInstance(get()) }
        single { get<OPBDatabase>().favoriteDao() }
    }
}