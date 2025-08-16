package com.example.mycompase.viewmodel

import androidx.lifecycle.ViewModel
import com.example.mycompase.data.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.collections.minus
import kotlin.collections.plus

class MyViewModel : ViewModel() {
    private val _users = MutableStateFlow<List<User>>(listOf())
    val users: StateFlow<List<User>> = _users.asStateFlow()

    fun addUser(name: String) {
        _users.value += User(id = System.currentTimeMillis().toString().takeLast(4), name = name)
    }

    fun deleteUser(user: User) {
        _users.value -= user
    }

    fun removeAllUser() {
        _users.value = listOf()
    }
}