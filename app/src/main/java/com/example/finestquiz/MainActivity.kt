package com.example.finestquiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.finestquiz.interfaceLogic.HomePage
import com.example.finestquiz.interfaceLogic.LoginPage
import com.example.finestquiz.interfaceLogic.RegistrationPage
import com.example.finestquiz.interfaceLogic.WelcomePage


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PageNavigation()
        }
    }
}


@Composable
fun PageNavigation(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "homepage"){
        composable("homepage"){
            HomePage(navController = navController,)
        }
        composable("login_page"){
            LoginPage(navController = navController,)
        }
        composable("welcomePage/{username}"){
                backStackEntry ->
            val username = backStackEntry.arguments?.getString("username".orEmpty())
            WelcomePage(username = username, navController)
        }
        composable("registration_page"){
            RegistrationPage(navController)
        }
    }
}
