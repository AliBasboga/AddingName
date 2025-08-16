package com.example.mycompase.components

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun HeaderForm(usersSize: Int, removeAllAction: () -> Unit, addNameAction: (name: String) -> Unit) {

    var txtName by rememberSaveable { mutableStateOf("") }
    val context = LocalContext.current

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(text = "Add Name App", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            if (usersSize > 0) {
                var isClickedRemoveAllButton by remember { mutableStateOf(false) }
                FilledIconButton(onClick = {
                    isClickedRemoveAllButton = true

                }, modifier = Modifier.size(30.dp)) {
                    Icon(
                        imageVector = Icons.Filled.Delete,
                        contentDescription = "All Delete"
                    )
                }
                if (isClickedRemoveAllButton) {
                    MyDia(
                        onDismissRequest = { isClickedRemoveAllButton = false },
                        confirmButton = {
                            removeAllAction()
                            isClickedRemoveAllButton = false
                        },
                        dismissButton = { isClickedRemoveAllButton = false },
                        massage = "Tümünü silmek istediğinize emin misiniz?"
                    )
                }
            }
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            OutlinedTextField(
                value = txtName,
                label = {
                    Text(text = "İsim Ekle")
                },
                onValueChange = {
                    txtName = it
                },
            )
            Button(onClick = {
                if (txtName.length >= 3) {
                    addNameAction(txtName)
                    txtName = ""
                } else {
                    Toast.makeText(context, "İsim 3 karakterden kısa olamaz", Toast.LENGTH_SHORT)
                        .show()
                }
            }) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Add"
                )
                Text(text = "Ekle")
            }
        }
        Spacer(modifier = Modifier.padding(7.dp))
        HorizontalDivider()
    }
}
