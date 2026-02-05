package com.onepercentbetter.goals.di

import com.onepercentbetter.goals.data.repository.GoalRepository
import com.onepercentbetter.goals.data.repository.GoalRepositoryImpl
import com.onepercentbetter.goals.domain.usecase.AddGoalUseCase
import com.onepercentbetter.goals.domain.usecase.AddGoalUseCaseImpl
import com.onepercentbetter.goals.domain.usecase.GetGoalsUseCase
import com.onepercentbetter.goals.domain.usecase.GetGoalsUseCaseImpl
import com.onepercentbetter.goals.presentation.screens.GoalViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module
import org.koin.dsl.module

@Module
@ComponentScan("com.onepercentbetter.goals")
object GoalsModule {
    val goalsModule = module {
        single<GoalRepository> { GoalRepositoryImpl(get()) }
        factory<GetGoalsUseCase> { GetGoalsUseCaseImpl(get()) }
        factory<AddGoalUseCase> { AddGoalUseCaseImpl(get()) }
        viewModel { GoalViewModel(get(), get()) }
    }
}
