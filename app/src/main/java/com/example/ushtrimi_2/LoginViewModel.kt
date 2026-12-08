package com.example.ushtrimi_2

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class LoginViewModel: ViewModel() {
    private var password   =  mutableStateOf("")
    private var email =  mutableStateOf("")

    fun getEmail() : String {
        return email.value
    }

    fun getPassword(): String{
        return password.value
    }

    fun updateEmail(newEmail: String){
        this.email.value = newEmail
    }

    fun updatePassword(newPassword: String){
        this.password.value = newPassword
    }
}