package com.onepercentbetter.navigation.routes

import com.onepercentbetter.navigation.routes.Routes.PARAM.ID

object Routes {
    const val DETAIL = "DetailList/"
    const val DETAIL_COMPLETE = "${DETAIL}{${ID}}"
    const val SPLASH = "splash"
    const val SEARCH = "Search"
    const val PROFILE_PICKER = "profilePicker"

    object PARAM {
        const val ID = "id"
    }
}
