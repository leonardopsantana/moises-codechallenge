package com.onepercentbetter.routine.di

import com.onepercentbetter.routine.data.RoutineService
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Factory
import org.koin.core.annotation.Module
import org.koin.core.context.GlobalContext
import retrofit2.Retrofit

@Module
@ComponentScan("com.onepercentbetter.routine")
class ServiceModule {

    @Factory
    fun service(): RoutineService {
        val koin = GlobalContext.get()
        val retrofit = koin.get<Retrofit>()
        return retrofit.create(RoutineService::class.java)
    }
}