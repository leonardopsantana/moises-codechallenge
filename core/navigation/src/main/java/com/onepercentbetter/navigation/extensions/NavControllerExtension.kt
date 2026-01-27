package com.onepercentbetter.navigation.extensions

import androidx.navigation.NavController

fun NavController.goBack() = this.navigateUp()
