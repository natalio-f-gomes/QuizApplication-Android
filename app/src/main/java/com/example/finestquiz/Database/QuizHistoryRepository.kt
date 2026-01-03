package com.example.finestquiz.Database

import android.content.ContentValues
import android.content.Context
import android.provider.BaseColumns
import com.example.finestquiz.Objects.QuizRecord


fun addQuizHistory(
    context: Context,
    username: String,
    quizID: String,
    category: String,
    score: Int,
    totalQuestions: Int,
    date: String,
    percentage: Int
): Long {
    val dbHelper = DatabaseHelper(context)
    val db = dbHelper.writableDatabase

    val values = ContentValues().apply {
        put(DatabaseSchema.QuizHistory.COLUMN_NAME_USERNAME, username)
        put(DatabaseSchema.QuizHistory.COLUMN_NAME_QUIZ_ID, quizID)
        put(DatabaseSchema.QuizHistory.COLUMN_NAME_CATEGORY, category)
        put(DatabaseSchema.QuizHistory.COLUMN_NAME_SCORE, score)
        put(DatabaseSchema.QuizHistory.COLUMN_NAME_TOTAL_QUESTIONS, totalQuestions)
        put(DatabaseSchema.QuizHistory.COLUMN_NAME_DATE, date)
        put(DatabaseSchema.QuizHistory.COLUMN_NAME_PERCENTAGE, percentage)
    }

    val result = db.insert(DatabaseSchema.QuizHistory.TABLE_NAME, null, values)
    db.close()
    return result
}


fun getAllQuizHistory(context: Context): List<QuizRecord> {
    val dbHelper = DatabaseHelper(context)
    val db = dbHelper.readableDatabase

    val projection = arrayOf(
        BaseColumns._ID,
        DatabaseSchema.QuizHistory.COLUMN_NAME_QUIZ_ID,
        DatabaseSchema.QuizHistory.COLUMN_NAME_USERNAME,
        DatabaseSchema.QuizHistory.COLUMN_NAME_CATEGORY,
        DatabaseSchema.QuizHistory.COLUMN_NAME_PERCENTAGE,
        DatabaseSchema.QuizHistory.COLUMN_NAME_TOTAL_QUESTIONS,
        DatabaseSchema.QuizHistory.COLUMN_NAME_DATE,
        DatabaseSchema.QuizHistory.COLUMN_NAME_SCORE

    )

    val cursor = db.query(
        DatabaseSchema.QuizHistory.TABLE_NAME,
        projection,
        null, null, null, null,
        "${DatabaseSchema.QuizHistory.COLUMN_NAME_DATE} ASC"
    )

    val quizzes = mutableListOf<QuizRecord>()
    with(cursor) {
        while (moveToNext()) {
            val quiz = QuizRecord(
                username = getString(getColumnIndexOrThrow(DatabaseSchema.QuizHistory.COLUMN_NAME_USERNAME)),
                category = getString(getColumnIndexOrThrow(DatabaseSchema.QuizHistory.COLUMN_NAME_CATEGORY)), // ← Was quizID!
                score = getInt(getColumnIndexOrThrow(DatabaseSchema.QuizHistory.COLUMN_NAME_SCORE)),
                totalQuestions = getInt(getColumnIndexOrThrow(DatabaseSchema.QuizHistory.COLUMN_NAME_TOTAL_QUESTIONS)),
                date = getString(getColumnIndexOrThrow(DatabaseSchema.QuizHistory.COLUMN_NAME_DATE)),
                percentage = getInt(getColumnIndexOrThrow(DatabaseSchema.QuizHistory.COLUMN_NAME_PERCENTAGE))
            )
            quizzes.add(quiz)
        }
    }
    cursor.close()
    db.close()
    return quizzes
}



fun getQuizHistoryByUsername(context: Context, username: String): List<QuizRecord> {
    val dbHelper = DatabaseHelper(context)
    val db = dbHelper.readableDatabase

    val projection = arrayOf(
        BaseColumns._ID,
        DatabaseSchema.QuizHistory.COLUMN_NAME_QUIZ_ID,
        DatabaseSchema.QuizHistory.COLUMN_NAME_USERNAME,
        DatabaseSchema.QuizHistory.COLUMN_NAME_CATEGORY,
        DatabaseSchema.QuizHistory.COLUMN_NAME_PERCENTAGE,
        DatabaseSchema.QuizHistory.COLUMN_NAME_TOTAL_QUESTIONS,
        DatabaseSchema.QuizHistory.COLUMN_NAME_DATE,
        DatabaseSchema.QuizHistory.COLUMN_NAME_SCORE
    )

    val cursor = db.query(
        DatabaseSchema.QuizHistory.TABLE_NAME,
        projection,
        "${DatabaseSchema.QuizHistory.COLUMN_NAME_USERNAME} = ?",
        arrayOf(username),
        null, null,
        "${DatabaseSchema.QuizHistory.COLUMN_NAME_DATE} DESC" // Most recent first
    )

    val quizzes = mutableListOf<QuizRecord>()
    with(cursor) {
        while (moveToNext()) {
            val quiz = QuizRecord(
                username = getString(getColumnIndexOrThrow(DatabaseSchema.QuizHistory.COLUMN_NAME_USERNAME)),
                category = getString(getColumnIndexOrThrow(DatabaseSchema.QuizHistory.COLUMN_NAME_CATEGORY)),
                score = getInt(getColumnIndexOrThrow(DatabaseSchema.QuizHistory.COLUMN_NAME_SCORE)),
                totalQuestions = getInt(getColumnIndexOrThrow(DatabaseSchema.QuizHistory.COLUMN_NAME_TOTAL_QUESTIONS)),
                date = getString(getColumnIndexOrThrow(DatabaseSchema.QuizHistory.COLUMN_NAME_DATE)),
                percentage = getInt(getColumnIndexOrThrow(DatabaseSchema.QuizHistory.COLUMN_NAME_PERCENTAGE))
            )
            quizzes.add(quiz)
        }
    }
    cursor.close()
    db.close()
    return quizzes
}