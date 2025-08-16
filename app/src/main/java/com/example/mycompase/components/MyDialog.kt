package com.example.mycompase.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun MyDia(
    onDismissRequest: () -> Unit,
    confirmButton: () -> Unit,
    dismissButton: () -> Unit,
    title: String = "Sil",
    icon: ImageVector = Icons.Filled.Delete,
    massage: String
) {
    AlertDialog(
        onDismissRequest = { onDismissRequest() },
        confirmButton = {
            TextButton(onClick = {
                confirmButton()
            }) {
                Text(text = "Sil")
            }
        },
        dismissButton = {
            TextButton(onClick = { dismissButton() }) {
                Text(text = "Vazgeç")
            }
        },
        title = { Text(text = title) },
        text = { Text(text = massage) },
        icon = {
            Icon(imageVector = icon, contentDescription = "Sil")
        }
    )
}
