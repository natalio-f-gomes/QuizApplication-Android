package com.example.finestquiz.Objects

import java.util.UUID

data class UserAccount(
    val userId: String = UUID.randomUUID().toString(),
    var username: String,
    var password: String,
    var firstName: String,
    var lastName: String,
    var loggedIN: Boolean = false
)
object UserAccountManager {
    val userList = mutableListOf<UserAccount>()

    fun addUser(newUser: UserAccount?): Boolean {
        var containsUser  = false
        userList.forEach { user ->
            if (user.username == newUser?.username){
                containsUser = true
            }
        }
        if (!containsUser && newUser!= null){
            userList.add(newUser)
            return true
        }
        return false

    }

    fun deleteUser(username: String?):String{
       try {
           val userToBeDeleted = UserAccountManager.getUserByUsername(username)
           userList.remove(userToBeDeleted)
           return "User deleted successfully!"
       }
       catch (e: Exception){
           return e.toString()
       }
    }

    fun updateUser(updatedUser: UserAccount?){
        var user: UserAccount? = null
        for (account in userList) {
            if (account == updatedUser){
                user = account
            }
        }
        if(user != null){
            user.username = updatedUser?.username.toString()
            user.password = updatedUser?.password.toString()
            user.firstName = updatedUser?.firstName.toString()
            user.lastName = updatedUser?.lastName.toString()
        }
    }

    fun getUserByUsername(username: String?): UserAccount?{
        userList.forEach { user ->
            if(user.username == username){
                return user
            }
        }
        return null
        }
}

