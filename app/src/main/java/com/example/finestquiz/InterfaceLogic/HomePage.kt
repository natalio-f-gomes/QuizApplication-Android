package com.example.finestquiz.interfaceLogic

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.finestquiz.ui.theme.FinestQuizTheme

@Composable
fun HomePage(navController: NavHostController = rememberNavController()){
    Column(
        modifier = Modifier
        .fillMaxSize()
        .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        )
        {
        Text( text = "Finest Quiz", fontWeight = FontWeight.Bold) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Spacer(modifier = Modifier.padding(12.dp))

        Spacer(modifier = Modifier.height(12.dp))


        Button(onClick = { navController.navigate("login_page")})
        {
            Text(
                text = "Login"
            )
        }

        Button(onClick = { navController.navigate("registration_page")  })
        {
            Text(
                text = "Register"
            )
        }


    }
}

@Preview(showBackground = true)
@Composable
fun HomePagePreview() {
    FinestQuizTheme {
        HomePage()
    }
}