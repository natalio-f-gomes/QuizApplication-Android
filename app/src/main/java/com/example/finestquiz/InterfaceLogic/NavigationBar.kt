package com.example.finestquiz.interfaceLogic

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.CreditScore
import androidx.compose.material.icons.filled.Feedback
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector


data class Item(
    val title: String,
    val route: String,
    val icon: ImageVector,
    val color: Color
)

val bottomItem = listOf(
    Item("DashBoard", "home", Icons.Filled.Home, Color.Cyan),
    Item("Quizzes", "quizzes", Icons.Filled.Quiz, Color.Red),
    Item("Terms&Privacy", "termsAndPrivacy", Icons.Filled.PrivacyTip, Color.DarkGray),
    Item("Account", "account", Icons.Filled.AccountBox, Color.Magenta)
)



