package com.example.finestquiz.interfaceLogic.individualPages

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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.finestquiz.Database.getUserByUsername
import com.example.finestquiz.Database.updateUser

fun validateUpdates(username: String, firstName:String, lastName: String, password:  String, passwordConfirmation:String): String{
    if(username == "" || username.length < 6){ return "Username cannot be less than 6 characters long" }
    if(firstName.length < 1 || lastName.length < 1){return "First and Lastname cannot be empty"}
    if(password != passwordConfirmation){return "Passwords DO NOT MATCH"}
    return "success"

}
@Composable
fun ProfileUpdatePage(username: String, navController: NavHostController = rememberNavController()) {
    val keyboard = LocalSoftwareKeyboardController.current

    val context = LocalContext.current
    val user = getUserByUsername(context, username)

    // Initialize with current values
    var newFirstName by remember { mutableStateOf(TextFieldValue(user?.firstName ?: "")) }
    var newLastName by remember { mutableStateOf(TextFieldValue(user?.lastName ?: "")) }
    var newUsername by remember { mutableStateOf(TextFieldValue(user?.username ?: "")) }
    var newPassword by remember { mutableStateOf(TextFieldValue(user?.password ?: "")) }
    var newPasswordConfirmation by remember { mutableStateOf(TextFieldValue(user?.password ?: "")) }
    var message by remember { mutableStateOf("") }
    var newPasswordVisible by remember { mutableStateOf(false) }
    var newPasswordConfirmationVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Edit Profile")

        Spacer(Modifier.height(20.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            // Show current username (read-only)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Current Username:")
                Text(user?.username ?: "Unknown")
            }

            Spacer(Modifier.height(8.dp))

            TextField(
                value = newFirstName,
                onValueChange = { newFirstName = it },
                label = { Text("New First Name") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
            )
            TextField(
                value = newLastName,
                onValueChange = { newLastName = it },
                label = { Text("New Last Name") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
            )

            TextField(
                value = newPassword,
                onValueChange = { newPassword = it },
                label = { Text("New Password") },
                visualTransformation = if (newPasswordVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                trailingIcon = {
                    val icon = if (newPasswordVisible) {
                        Icons.Default.Visibility
                    } else {
                        Icons.Default.VisibilityOff
                    }
                    IconButton(onClick = { newPasswordVisible = !newPasswordVisible }) {
                        Icon(imageVector = icon, contentDescription = null)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
            )

            TextField(
                value = newPasswordConfirmation,
                onValueChange = { newPasswordConfirmation = it },
                label = { Text("Confirm New Password") },
                visualTransformation = if (newPasswordConfirmationVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                trailingIcon = {
                    val icon = if (newPasswordConfirmationVisible) {
                        Icons.Default.Visibility
                    } else {
                        Icons.Default.VisibilityOff
                    }
                    IconButton(onClick = { newPasswordConfirmationVisible = !newPasswordConfirmationVisible }) {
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

                    val isUserValid = validateUpdates(
                        newUsername.text,
                        newFirstName.text,
                        newLastName.text,
                        newPassword.text,
                        newPasswordConfirmation.text
                    )

                    if (isUserValid == "success") {

                        updateUser(
                            context,

                            newUsername.text, // New username
                            newFirstName.text,
                            newLastName.text,
                            newPassword.text
                        )
                        message = "Profile updated successfully!"

                        // Navigate to home and clear the back stack
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = false }
                        }
                    } else {
                        message = isUserValid
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Cyan,
                    contentColor = Color.Black
                )
            ) {
                Text("Save Changes")
            }

            Button(
                onClick = { navController.popBackStack() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black
                )
            ) {
                Text("Back")
            }

            Spacer(modifier = Modifier.height(20.dp))

            if (message.isNotEmpty()) {
                Text(
                    message,
                    color = if (message == "Profile updated successfully!") Color.Green else Color.Red
                )
            }
        }
    }
}