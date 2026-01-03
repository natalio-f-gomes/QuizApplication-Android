package com.example.finestquiz.interfaceLogic.individualPages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.finestquiz.Database.addQuizHistory
import com.example.finestquiz.Objects.QuizData
import com.example.finestquiz.Objects.QuizResultsHolder
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScorePage(
    username: String?,
    category: String,
    navController: NavHostController = rememberNavController()
) {
    val context = LocalContext.current

    val quizzes = QuizData.getQuizzesByCategory(category)
    val answers = QuizResultsHolder.selectedAnswers

    // Calculate score
    var correctCount = 0
    quizzes.forEachIndexed { index, quiz ->
        val userAnswer = answers[index]?.firstOrNull() ?: ""
        if (userAnswer == quiz.answer) {
            correctCount++
        }
    }

    val percentage = if (quizzes.isNotEmpty()) (correctCount * 100 / quizzes.size) else 0

    //save when launchd
    LaunchedEffect(Unit) {
        username?.let {
            val dateFormat = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
            val currentDate = dateFormat.format(Date())
            val quizID = UUID.randomUUID().toString()

            val result = addQuizHistory(
                context = context,
                username = it,
                quizID = quizID,
                category = category,
                score = correctCount,
                totalQuestions = quizzes.size,
                date = currentDate,
                percentage = percentage
            )

            println("Quiz saved with result: $result (username: $it, score: $correctCount)")
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Quiz Results") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Quiz Complete!",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            Text(
                text = "Your Score",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "$correctCount / ${quizzes.size}",
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(vertical = 16.dp)
            )

            Text(
                text = "$percentage%",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Show answers
            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                itemsIndexed(quizzes) { index, quiz ->
                    val userAnswer = answers[index]?.firstOrNull() ?: "Not answered"
                    val isCorrect = userAnswer == quiz.answer

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = "Question ${index + 1}",
                                style = MaterialTheme.typography.labelMedium
                            )
                            Text(
                                text = quiz.question,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.padding(vertical = 8.dp)
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Your Answer:",
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                    Text(
                                        text = userAnswer,
                                        color = if (isCorrect)
                                            MaterialTheme.colorScheme.primary
                                        else
                                            MaterialTheme.colorScheme.error
                                    )
                                }

                                if (!isCorrect) {
                                    Column {
                                        Text(
                                            text = "Correct Answer:",
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                        Text(
                                            text = quiz.answer,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Button(
                onClick = {
                    navController.popBackStack("quizzes", inclusive = false)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            ) {
                Text("Save Quiz History")
            }
        }
    }
}