package com.onepercentbetter.navigation.bottomnavigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.onepercentbetter.core.navigation.R
import com.onepercentbetter.navigation.routes.BottomNavRoutes

sealed class BottomNavItem(
    @StringRes var title: Int,
    @DrawableRes var iconUnselected: Int,
    @DrawableRes var iconSelected: Int,
    var screenRoute: String
) {
    object Home :
        BottomNavItem(
            R.string.bottom_nav_home,
            R.drawable.ic_home_unselected,
            R.drawable.ic_home_selected,
            BottomNavRoutes.HOME
        )

    object Categories :
        BottomNavItem(
            R.string.bottom_nav_categories,
            R.drawable.ic_games_unselected,
            R.drawable.ic_games_selected,
            BottomNavRoutes.CATEGORIES
        )
}