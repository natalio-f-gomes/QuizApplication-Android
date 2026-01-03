package com.example.finestquiz.interfaceLogic

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.finestquiz.Database.getUserByUsername
import com.example.finestquiz.interfaceLogic.individualPages.AccountPage
import com.example.finestquiz.interfaceLogic.individualPages.DashBoard
import com.example.finestquiz.interfaceLogic.individualPages.QuizCard
import com.example.finestquiz.interfaceLogic.individualPages.QuizPage
import com.example.finestquiz.interfaceLogic.individualPages.QuizScorePage
import com.example.finestquiz.Objects.QuizData
import com.example.finestquiz.Objects.UserAccountManager
import com.example.finestquiz.interfaceLogic.individualPages.ProfileUpdatePage
import com.example.finestquiz.interfaceLogic.individualPages.TermsAndPrivacyPage
import com.example.finestquiz.ui.theme.FinestQuizTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WelcomePage(username: String?, navController: NavHostController = rememberNavController()){
    val innerNavController = rememberNavController()
    //Parent (outer) NavController → controls app-level navigation
    //Inner NavController → controls navigation inside a screen

    val currentScreen by innerNavController.currentBackStackEntryAsState()
    val currentTitle = currentScreen?.destination?.route ?: "home"
    val context = LocalContext.current
    val user = getUserByUsername(context, username as String)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = when(currentTitle) {
                            "home" -> "DashBoard"
                            "quizzes" -> "Quizzes"
                            "account" -> "Account"
                            "termsAndPrivacy" -> "Terms & Privacy"
                            else -> "Welcome ${(user?.firstName + " " +user?.lastName)}"
                        },
                        color = when(currentTitle) {
                            "home" -> bottomItem[0].color
                            "quizzes" -> bottomItem[1].color
                            "termsAndPrivacy" -> bottomItem[2].color
                            "account" -> bottomItem[3].color
                            else -> Color.Black
                        }
                    )
                }

            )
        },
        bottomBar = {
            NavigationBar {
                bottomItem.forEach { item ->
                    NavigationBarItem(
                        icon = {
                            Icon(item.icon, contentDescription = item.title, tint = item.color)
                        },
                        label = { Text(item.title, color = item.color) },
                        selected = currentScreen?.destination?.route == item.route,
                        onClick = {
                            when (item.route) {
                                "account" -> innerNavController.navigate("account/$username")
                                else -> innerNavController.navigate(item.route)
                            }
                        }
                    )
                }
            }
        }
    ) { padding ->

        NavHost(
            navController = innerNavController,
            startDestination = "home",
            modifier = androidx.compose.ui.Modifier.padding(padding)
        ) {
            composable("home") { DashBoard(username) }

            composable("quizzes") {
                QuizScreen(username, innerNavController)
            }

            composable("account/{username}") { backStackEntry ->
                val usernameParameter = backStackEntry.arguments?.getString("username")
                AccountScreen(usernameParameter, innerNavController, navController)
            }

            composable("termsAndPrivacy") { TermsAndPrivacyScreen()}

            composable("quizPage/{username}/{category}") { backStackEntry ->
                val category = backStackEntry.arguments?.getString("category") ?: ""
                val quizzesDetail = QuizData.getQuizzesByCategory(category)
                val usernameParameter = backStackEntry.arguments?.getString("username")
                QuizPage(usernameParameter, quizzesDetail, innerNavController)
            }

            composable("quizScorePage/{username}/{category}") { backStackEntry ->
                val category = backStackEntry.arguments?.getString("category") ?: ""
                val usernameParameter = backStackEntry.arguments?.getString("username")
                QuizScorePage(username = usernameParameter, category, innerNavController)
            }

            composable("profileUpdatePage/{username}"){ backStackEntry ->
                val usernameParameter = backStackEntry.arguments?.getString("username")
                ProfileUpdatePage(
                    usernameParameter.toString(),
                    navController = innerNavController
                )
            }
        }
    }
}

@Composable
fun QuizScreen(username: String?, navController: NavHostController = rememberNavController()) {
    val categories = QuizData.categories
    LazyColumn {
        items(categories) { category ->
            QuizCard(
                category = category,
                onQuizClick = { selectedCategory ->
                    // Navigate to quiz page with the category
                    navController.navigate("quizPage/$username/$selectedCategory")
                }
            )
        }
    }
}



@Composable
fun AccountScreen(
    username: String?,
    innerNavController: NavHostController = rememberNavController(),
    parentNavController: NavHostController = rememberNavController()
) {
    AccountPage(username, innerNavController, parentNavController)
}



@Composable
fun AchievementScreen() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Achievements",
            style = MaterialTheme.typography.headlineMedium,
            color = bottomItem[2].color
        )
    }
}

@Composable
fun TermsAndPrivacyScreen() {
    TermsAndPrivacyPage()
}


@Preview(showBackground = true)
@Composable
fun WelcomePagePreview() {
    FinestQuizTheme {
        QuizScreen(username = "Natalio")
    }
}
