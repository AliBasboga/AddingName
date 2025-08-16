package com.example.mycompase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mycompase.ui.theme.MyCompaseTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.compose.runtime.*
import com.example.mycompase.components.HeaderForm
import com.example.mycompase.components.ListNames
import com.example.mycompase.data.User
import com.example.mycompase.viewmodel.MyViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCompaseTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {
                        App()
                    }
                }
            }
        }
    }
}

@Composable
fun App(vm: MyViewModel = viewModel()) {
    val users by vm.users.collectAsState()
    HeaderForm(
        usersSize = users.size,
        removeAllAction = { vm.removeAllUser() },
        addNameAction = { txtName ->
            vm.addUser(txtName)
        })
    ListNames(users = users, deletNameAction = {item->
        vm.deleteUser(item)
    })
}



