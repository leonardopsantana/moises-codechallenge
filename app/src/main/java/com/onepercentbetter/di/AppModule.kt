package com.onepercentbetter.di

import android.content.res.Resources
import com.onepercentbetter.common.qualifier.QualifierDispatcherIO
import com.onepercentbetter.database.di.DatabaseModule
import com.onepercentbetter.di.AppModule.module
import com.onepercentbetter.networking.di.NetworkModule
import kotlinx.coroutines.Dispatchers
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import kotlin.collections.plus

object AppModule {
    private val module = module {
        single<Resources> { androidContext().resources }
        single(QualifierDispatcherIO) { Dispatchers.IO }
    }
    val list  = module + NetworkModule.module + DatabaseModule.module
}