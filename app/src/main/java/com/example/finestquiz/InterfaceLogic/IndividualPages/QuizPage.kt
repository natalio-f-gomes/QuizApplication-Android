package com.example.finestquiz.interfaceLogic.individualPages

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.finestquiz.Objects.Quiz
import com.example.finestquiz.Objects.QuizData
import com.example.finestquiz.Objects.QuizResultsHolder
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID
import kotlin.collections.firstOrNull

@Composable
fun QuizCard(
    category: String,
    onQuizClick: (String) -> Unit
) {
    val quizzesDetail = QuizData.getQuizzesByCategory(category)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = category,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = { onQuizClick(category) }
            ) {
                Text("${quizzesDetail.size} Questions")
            }
        }
    }
}





@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizPage(
    username: String?,
    quizDetail: List<Quiz>,
    navController: NavHostController = rememberNavController()
) {
    val context = LocalContext.current

    var currentQuizIndex by remember { mutableStateOf(0) }
    var selectedAnswers by remember { mutableStateOf(mapOf<Int, Set<String>>()) }

    val category = if (quizDetail.isNotEmpty()) quizDetail[0].category else ""

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Quiz ${currentQuizIndex + 1}/${quizDetail.size}") },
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
                .padding(16.dp)
        ) {
            if (quizDetail.isNotEmpty() && currentQuizIndex < quizDetail.size) {
                val currentQuiz = quizDetail[currentQuizIndex]

                // Question
                Text(
                    text = currentQuiz.question,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                // Options with Checkboxes
                currentQuiz.options.forEach { option ->
                    val isSelected = selectedAnswers[currentQuizIndex]?.contains(option) ?: false

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .clickable {
                                val currentSelections = selectedAnswers[currentQuizIndex] ?: setOf()
                                selectedAnswers = selectedAnswers + (currentQuizIndex to
                                        if (isSelected) currentSelections - option
                                        else currentSelections + option
                                        )
                            },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = isSelected,
                            onCheckedChange = {
                                val currentSelections = selectedAnswers[currentQuizIndex] ?: setOf()
                                selectedAnswers = selectedAnswers + (currentQuizIndex to
                                        if (it) currentSelections + option
                                        else currentSelections - option
                                        )
                            }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = option)
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                // Navigation Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        onClick = { if (currentQuizIndex > 0) currentQuizIndex-- },
                        enabled = currentQuizIndex > 0
                    ) {
                        Text("Previous")
                    }

                    Button(
                        onClick = {
                            if (currentQuizIndex < quizDetail.size - 1) {
                                currentQuizIndex++
                            } else {
                                // Store results for the score page
                                QuizResultsHolder.quizCategory = category
                                QuizResultsHolder.selectedAnswers = selectedAnswers

                                navController.navigate("quizScorePage/$username/$category")
                            }
                        }
                    ) {
                        Text(if (currentQuizIndex < quizDetail.size - 1) "Next" else "Submit")
                    }
                }
            }
        }
    }
}