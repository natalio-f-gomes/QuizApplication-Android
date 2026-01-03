package com.example.finestquiz.interfaceLogic

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.finestquiz.Database.addUser
import com.example.finestquiz.ui.theme.FinestQuizTheme
import java.util.UUID

fun registerUser(
    context: Context,
    firstName: String,
    lastName: String,
    username: String,
    password: String,
    passwordConfirmation: String
): Int {
    if (firstName.isEmpty() || lastName.isEmpty() || username.isEmpty() ||
        password.isEmpty() || passwordConfirmation.isEmpty()) {
        return 1
    }

    if (password != passwordConfirmation) {
        return 2
    }

    val isCredentialsValid = validateCredentials(firstName, lastName, username, password)
    if (!isCredentialsValid) {
        return 3
    }

    val userID = UUID.randomUUID().toString()
    val result = addUser(context, userID, username, password, firstName, lastName)

    return when {
        result == -1L -> 4 // Username already exists
        result > 0 -> 0     // Success
        else -> 5           // Other database error
    }
}

fun validateCredentials(firstName: String, lastName: String, username: String, password: String): Boolean {
    val appropriateLength = 6
    val specialCharRegex = Regex("[!\"#$%&'()*+,-./:;<=>?@\\[\\]^_`{|}~]")
    val numbers = Regex("\\d")

    if (username.length < appropriateLength || password.length < appropriateLength) {
        return false
    }
    if (firstName.contains(specialCharRegex) || lastName.contains(specialCharRegex) ||
        username.contains(specialCharRegex)) {
        return false
    }
    if (!password.contains(specialCharRegex) || !password.contains(numbers)) {
        return false
    }
    return true
}

@Composable
fun RegistrationPage(navController: NavHostController = rememberNavController()) {
    val keyboard = LocalSoftwareKeyboardController.current

    val context = LocalContext.current

    var firstName by remember { mutableStateOf(TextFieldValue("")) }
    var lastName by remember { mutableStateOf(TextFieldValue("")) }
    var username by remember { mutableStateOf(TextFieldValue("")) }
    var password by remember { mutableStateOf(TextFieldValue("")) }
    var passwordConfirmation by remember { mutableStateOf(TextFieldValue("")) }
    var message by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var passwordConfirmationVisible by remember { mutableStateOf(false) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Registration")
        Spacer(Modifier.height(20.dp))

        Row(
            modifier = Modifier.padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            TextField(
                value = firstName,
                onValueChange = { firstName = it },
                label = { Text("First Name") },
                modifier = Modifier.weight(1f),
            )
            TextField(
                value = lastName,
                onValueChange = { lastName = it },
                label = { Text("Last Name") },
                modifier = Modifier.weight(1f),
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Username") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
            )
            TextField(
                value = password,
                onValueChange = {password = it},
                label = { Text("password")},
                visualTransformation = if (passwordVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                trailingIcon = {
                    val icon = if (passwordVisible) {
                        Icons.Default.Visibility
                    } else {
                        Icons.Default.VisibilityOff
                    }
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(imageVector = icon, contentDescription = null)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
            )
            TextField(
                value = passwordConfirmation,
                onValueChange = {passwordConfirmation = it},
                label = { Text("Password Confirmation")},
                visualTransformation = if (passwordConfirmationVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                trailingIcon = {
                    val icon = if (passwordConfirmationVisible) {
                        Icons.Default.Visibility
                    } else {
                        Icons.Default.VisibilityOff
                    }
                    IconButton(onClick = { passwordConfirmationVisible = !passwordConfirmationVisible }) {
                        Icon(imageVector = icon, contentDescription = null)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
            )

            Button(
                onClick = {
                    keyboard?.hide()
                    val status = registerUser(
                        context,
                        firstName.text,
                        lastName.text,
                        username.text,
                        password.text,
                        passwordConfirmation.text
                    )

                    message = when (status) {
                        0 -> {
                            navController.navigate("login_page")
                            "Registration Successfully Done!"
                        }
                        1 -> "All fields are required"
                        2 -> "Passwords do not match"
                        3 -> "Password must be at least 6 characters long with special character and number"
                        4 -> "Username already exists. Please choose another username"
                        5 -> "Registration failed. Please try again"
                        else -> "Unknown error"
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Cyan,
                    contentColor = Color.Black,
                )
            ) {
                Text("Register")
            }

            Button(
                onClick = { navController.navigate("login_page") },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black,
                )
            ) {
                Text("Login")
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text(message, color = Color.Red)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegistrationPagePreview() {
    FinestQuizTheme {
        RegistrationPage()
    }
}

