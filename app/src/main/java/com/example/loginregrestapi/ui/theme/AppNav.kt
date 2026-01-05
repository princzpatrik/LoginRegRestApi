package com.example.loginregrestapi.ui.theme

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.loginregrestapi.vm.UsersViewModel

object Routes {
    const val LOGIN = "Login"
    const val REGISTER = "Register"
    const val USERS = "Users"
    const val EDIT = "Edit"

}

@Composable
fun AppNav (
    usersVm: UsersViewModel
) {
    val nav = rememberNavController()

    NavHost(
        navController = nav,
        startDestination = Routes.USERS
    ) {
        composable(Routes.USERS) {

        }
    }

}