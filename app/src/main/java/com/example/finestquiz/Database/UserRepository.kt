package com.example.finestquiz.Database

import android.content.ContentValues
import android.content.Context

// CREATE - Add new user
fun addUser(
    context: Context,
    userID: String,
    username: String,
    password: String,
    firstName: String,
    lastName: String,
): Long {
    val dbHelper = DatabaseHelper(context)
    val db = dbHelper.writableDatabase

    val values = ContentValues().apply {
        put(DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME, username)
        put(DatabaseSchema.UserAccount.COLUMN_NAME_USER_ID, userID)
        put(DatabaseSchema.UserAccount.COLUMN_NAME_FIRST_NAME, firstName)
        put(DatabaseSchema.UserAccount.COLUMN_NAME_LAST_NAME, lastName)
        put(DatabaseSchema.UserAccount.COLUMN_NAME_PASSWORD, password)
    }

    // Returns the new row ID or -1 if error
    return db.insert(DatabaseSchema.UserAccount.TABLE_NAME, null, values).also {
        db.close()
    }
}

// READ - Authenticate user
fun authenticateUser(context: Context, username: String, password: String): Boolean {
    val dbHelper = DatabaseHelper(context)
    val db = dbHelper.readableDatabase

    val cursor = db.query(
        DatabaseSchema.UserAccount.TABLE_NAME,
        arrayOf(DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME, DatabaseSchema.UserAccount.COLUMN_NAME_PASSWORD),
        "${DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME} = ? AND ${DatabaseSchema.UserAccount.COLUMN_NAME_PASSWORD} = ?",
        arrayOf(username, password),
        null, null, null
    )

    val isAuthenticated = cursor.count > 0
    cursor.close()
    db.close()

    return isAuthenticated
}

// READ - Get user by username
fun getUserByUsername(context: Context, username: String): User? {
    val dbHelper = DatabaseHelper(context)
    val db = dbHelper.readableDatabase

    val cursor = db.query(
        DatabaseSchema.UserAccount.TABLE_NAME,
        arrayOf(
            DatabaseSchema.UserAccount.COLUMN_NAME_USER_ID,
            DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME,
            DatabaseSchema.UserAccount.COLUMN_NAME_FIRST_NAME,
            DatabaseSchema.UserAccount.COLUMN_NAME_LAST_NAME,
            DatabaseSchema.UserAccount.COLUMN_NAME_PASSWORD
        ),
        "${DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME} = ?",
        arrayOf(username),
        null, null, null
    )

    var user: User? = null
    if (cursor.moveToFirst()) {
        user = User(
            userID = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSchema.UserAccount.COLUMN_NAME_USER_ID)),
            username = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME)),
            firstName = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSchema.UserAccount.COLUMN_NAME_FIRST_NAME)),
            lastName = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSchema.UserAccount.COLUMN_NAME_LAST_NAME)),
            password = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSchema.UserAccount.COLUMN_NAME_PASSWORD))
        )
    }

    cursor.close()
    db.close()

    return user
}

// READ - Get user by userID
fun getUserById(context: Context, userID: String): User? {
    val dbHelper = DatabaseHelper(context)
    val db = dbHelper.readableDatabase

    val cursor = db.query(
        DatabaseSchema.UserAccount.TABLE_NAME,
        arrayOf(
            DatabaseSchema.UserAccount.COLUMN_NAME_USER_ID,
            DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME,
            DatabaseSchema.UserAccount.COLUMN_NAME_FIRST_NAME,
            DatabaseSchema.UserAccount.COLUMN_NAME_LAST_NAME,
            DatabaseSchema.UserAccount.COLUMN_NAME_PASSWORD
        ),
        "${DatabaseSchema.UserAccount.COLUMN_NAME_USER_ID} = ?",
        arrayOf(userID),
        null, null, null
    )

    var user: User? = null
    if (cursor.moveToFirst()) {
        user = User(
            userID = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSchema.UserAccount.COLUMN_NAME_USER_ID)),
            username = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME)),
            firstName = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSchema.UserAccount.COLUMN_NAME_FIRST_NAME)),
            lastName = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSchema.UserAccount.COLUMN_NAME_LAST_NAME)),
            password = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSchema.UserAccount.COLUMN_NAME_PASSWORD))
        )
    }

    cursor.close()
    db.close()

    return user
}

// READ - Get all users
fun getAllUsers(context: Context): List<User> {
    val dbHelper = DatabaseHelper(context)
    val db = dbHelper.readableDatabase
    val users = mutableListOf<User>()

    val cursor = db.query(
        DatabaseSchema.UserAccount.TABLE_NAME,
        arrayOf(
            DatabaseSchema.UserAccount.COLUMN_NAME_USER_ID,
            DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME,
            DatabaseSchema.UserAccount.COLUMN_NAME_FIRST_NAME,
            DatabaseSchema.UserAccount.COLUMN_NAME_LAST_NAME,
            DatabaseSchema.UserAccount.COLUMN_NAME_PASSWORD
        ),
        null, null, null, null,
        DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME + " ASC"
    )

    if (cursor.moveToFirst()) {
        do {
            val user = User(
                userID = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSchema.UserAccount.COLUMN_NAME_USER_ID)),
                username = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME)),
                firstName = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSchema.UserAccount.COLUMN_NAME_FIRST_NAME)),
                lastName = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSchema.UserAccount.COLUMN_NAME_LAST_NAME)),
                password = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseSchema.UserAccount.COLUMN_NAME_PASSWORD))
            )
            users.add(user)
        } while (cursor.moveToNext())
    }

    cursor.close()
    db.close()

    return users
}

// UPDATE - Update user information
fun updateUser(
    context: Context,
    username: String,
    newFirstName: String? = null,
    newLastName: String? = null,
    newPassword: String? = null
): Int {
    val dbHelper = DatabaseHelper(context)
    val db = dbHelper.writableDatabase

    val values = ContentValues().apply {
        newFirstName?.let { put(DatabaseSchema.UserAccount.COLUMN_NAME_FIRST_NAME, it) }
        newLastName?.let { put(DatabaseSchema.UserAccount.COLUMN_NAME_LAST_NAME, it) }
        newPassword?.let { put(DatabaseSchema.UserAccount.COLUMN_NAME_PASSWORD, it) }
    }

    // Returns the number of rows affected
    return db.update(
        DatabaseSchema.UserAccount.TABLE_NAME,
        values,
        "${DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME} = ?",
        arrayOf(username)
    ).also {
        db.close()
    }
}

// UPDATE - Update user by ID
fun updateUserById(
    context: Context,
    userID: String,
    newUsername: String? = null,
    newFirstName: String? = null,
    newLastName: String? = null,
    newPassword: String? = null
): Int {
    val dbHelper = DatabaseHelper(context)
    val db = dbHelper.writableDatabase

    val values = ContentValues().apply {
        newUsername?.let { put(DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME, it) }
        newFirstName?.let { put(DatabaseSchema.UserAccount.COLUMN_NAME_FIRST_NAME, it) }
        newLastName?.let { put(DatabaseSchema.UserAccount.COLUMN_NAME_LAST_NAME, it) }
        newPassword?.let { put(DatabaseSchema.UserAccount.COLUMN_NAME_PASSWORD, it) }
    }

    // Returns the number of rows affected
    return db.update(
        DatabaseSchema.UserAccount.TABLE_NAME,
        values,
        "${DatabaseSchema.UserAccount.COLUMN_NAME_USER_ID} = ?",
        arrayOf(userID)
    ).also {
        db.close()
    }
}

// DELETE - Delete user by username
fun deleteUser(context: Context, username: String): Int {
    val dbHelper = DatabaseHelper(context)
    val db = dbHelper.writableDatabase

    // Returns the number of rows deleted
    return db.delete(
        DatabaseSchema.UserAccount.TABLE_NAME,
        "${DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME} = ?",
        arrayOf(username)
    ).also {
        db.close()
    }
}

// DELETE - Delete user by ID
fun deleteUserById(context: Context, userID: String): Int {
    val dbHelper = DatabaseHelper(context)
    val db = dbHelper.writableDatabase

    // Returns the number of rows deleted
    return db.delete(
        DatabaseSchema.UserAccount.TABLE_NAME,
        "${DatabaseSchema.UserAccount.COLUMN_NAME_USER_ID} = ?",
        arrayOf(userID)
    ).also {
        db.close()
    }
}

// DELETE - Delete all users (use with caution!)
fun deleteAllUsers(context: Context): Int {
    val dbHelper = DatabaseHelper(context)
    val db = dbHelper.writableDatabase

    // Returns the number of rows deleted
    return db.delete(
        DatabaseSchema.UserAccount.TABLE_NAME,
        null,
        null
    ).also {
        db.close()
    }
}

// UTILITY - Check if username exists
fun usernameExists(context: Context, username: String): Boolean {
    val dbHelper = DatabaseHelper(context)
    val db = dbHelper.readableDatabase

    val cursor = db.query(
        DatabaseSchema.UserAccount.TABLE_NAME,
        arrayOf(DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME),
        "${DatabaseSchema.UserAccount.COLUMN_NAME_USERNAME} = ?",
        arrayOf(username),
        null, null, null
    )

    val exists = cursor.count > 0
    cursor.close()
    db.close()

    return exists
}

// Data class for User
data class User(
    val userID: String,
    val username: String,
    val firstName: String,
    val lastName: String,
    val password: String
)

/*
STEPS to find the database:
In Android Studio, go to: View → Tool Windows → Device File Explorer
Navigate to: /data/data/com.example.finestquiz/databases/
*/
