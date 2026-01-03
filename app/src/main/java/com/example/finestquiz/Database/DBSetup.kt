package com.example.finestquiz.Database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.provider.BaseColumns

//db location: /data/data/com.example.finestquiz/databases/FinestQuiz.db
object DatabaseSchema{

    object UserAccount: BaseColumns{
        const val TABLE_NAME = "users"
        const val COLUMN_NAME_USER_ID = "userID"
        const val COLUMN_NAME_USERNAME = "username"
        const val COLUMN_NAME_PASSWORD= "password"
        const val COLUMN_NAME_FIRST_NAME = "firstName"
        const val COLUMN_NAME_LAST_NAME = "lastName"
    }

    object QuizHistory: BaseColumns{
        const val TABLE_NAME = "quizHistory"
        const val COLUMN_NAME_USERNAME = "username"
        const val COLUMN_NAME_QUIZ_ID = "quizID"
        const val COLUMN_NAME_CATEGORY = "category"
        const val COLUMN_NAME_SCORE = "score"
        const val COLUMN_NAME_TOTAL_QUESTIONS = "totalQuestions"
        const val COLUMN_NAME_DATE = "date"
        const val COLUMN_NAME_PERCENTAGE= "percentage"
    }
}


class DatabaseHelper(context: Context) : SQLiteOpenHelper(
    context, DATABASE_NAME, null, DATABASE_VERSION
) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(SQL_CREATE_USER_TABLE)
        db.execSQL(SQL_CREATE_QUIZ_HISTORY_TABLE)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Simple strategy: delete old data and start over
        db.execSQL(SQL_DELETE_USER_TABLE)
        db.execSQL(SQL_DELETE_QUIZ_HISTORY_TABLE)
        onCreate(db)
    }

    companion object {
        const val DATABASE_VERSION = 3
        const val DATABASE_NAME = "FinestQuiz.db"

        private val SQL_CREATE_USER_TABLE =
            "CREATE TABLE ${DatabaseSchema.UserAccount.TABLE_NAME} (" +
                    "${BaseColumns._ID} INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "${DatabaseSchema.UserAccount.COLUMN_NAME_USER_ID} TEXT UNIQUE NOT NULL," +
                    "${DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME} TEXT UNIQUE NOT NULL," +
                    "${DatabaseSchema.UserAccount.COLUMN_NAME_FIRST_NAME} TEXT," +
                    "${DatabaseSchema.UserAccount.COLUMN_NAME_LAST_NAME} TEXT," +
                    "${DatabaseSchema.UserAccount.COLUMN_NAME_PASSWORD} TEXT NOT NULL)"

        private val SQL_CREATE_QUIZ_HISTORY_TABLE =
            "CREATE TABLE ${DatabaseSchema.QuizHistory.TABLE_NAME} (" +
                    "${BaseColumns._ID} INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "${DatabaseSchema.QuizHistory.COLUMN_NAME_USERNAME} TEXT NOT NULL," +
                    "${DatabaseSchema.QuizHistory.COLUMN_NAME_QUIZ_ID} TEXT," +
                    "${DatabaseSchema.QuizHistory.COLUMN_NAME_CATEGORY} TEXT," +
                    "${DatabaseSchema.QuizHistory.COLUMN_NAME_DATE} TEXT," +  // Better as TEXT (ISO8601)
                    "${DatabaseSchema.QuizHistory.COLUMN_NAME_SCORE} INTEGER," +
                    "${DatabaseSchema.QuizHistory.COLUMN_NAME_TOTAL_QUESTIONS} INTEGER," +
                    "${DatabaseSchema.QuizHistory.COLUMN_NAME_PERCENTAGE} INTEGER)"



        private const val SQL_DELETE_USER_TABLE =
            "DROP TABLE IF EXISTS ${DatabaseSchema.UserAccount.TABLE_NAME}"

        private const val SQL_DELETE_QUIZ_HISTORY_TABLE =
            "DROP TABLE IF EXISTS ${DatabaseSchema.QuizHistory.TABLE_NAME}"
    }
}

