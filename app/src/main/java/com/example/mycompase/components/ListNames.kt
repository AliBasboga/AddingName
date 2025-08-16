package com.example.mycompase.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.mycompase.data.User

@Composable
fun ListNames(users : List<User>, deletNameAction: (item: User) -> Unit) {
    LazyColumn {
        if (users.isEmpty()) {
            item {
                Text(
                    text = "Henüz Kullanıcı Yok",
                    Modifier
                        .fillMaxWidth()
                        .padding(25.dp),
                    textAlign = TextAlign.Center
                )
            }
        }
        items(users) { item ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 5.dp, horizontal = 10.dp)
            ) {
                Text(text = "#${item.id} ${item.name}")
                var isClickedDeleteButton by remember { mutableStateOf(false) }
                Button(onClick = {
                    isClickedDeleteButton = true
                }) {
                    Text(text = "Sil")
                }
                if (isClickedDeleteButton) {
                    MyDia(
                        onDismissRequest = { isClickedDeleteButton = false },
                        confirmButton = {
                            deletNameAction(item)
                            isClickedDeleteButton = false
                        },
                        dismissButton = { isClickedDeleteButton = false },
                        massage = "${item.name} Bu kullanıcıyı silmek istediğinize emin misiniz?"
                    )
                }
            }
            HorizontalDivider()
        }
    }
}