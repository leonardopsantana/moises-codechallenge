package com.onepercentbetter.navigation.routes

import com.onepercentbetter.navigation.routes.BottomNavRoutes.PARAM.PROFILE_ID

object BottomNavRoutes {
    const val HOME = "bottomHome"
    const val HOME_COMPLETE = "$HOME?$PROFILE_ID={$PROFILE_ID}"
    const val CATEGORIES = "categories"
    const val GOALS = "goals"
    object PARAM {
        const val PROFILE_ID = "userId"
    }
}
