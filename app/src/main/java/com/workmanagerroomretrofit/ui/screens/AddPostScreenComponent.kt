package com.workmanagerroomretrofit.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.workmanagerroomretrofit.data.local.entities.PostEntity
import com.workmanagerroomretrofit.ui.viewmodels.PostViewModel

@Composable
fun AddPostScreenComponent(){
    val titleValue  = remember { mutableStateOf("") }
    val bodyValue  = remember { mutableStateOf("") }
    val viewModel : PostViewModel = hiltViewModel()
    Column(modifier = Modifier.fillMaxWidth().padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally)
    {
        TextField(modifier = Modifier.fillMaxWidth(), value = titleValue.value,
            onValueChange = { value->
                titleValue.value = value
            }, label = { Text(text = "Enter title") })

        TextField(value = bodyValue.value,
            onValueChange = { value->
                bodyValue.value = value
            }, label = { Text(text = "Enter Body") }, modifier = Modifier.fillMaxWidth().padding(top = 15.dp))

        Button(content = {Text(text = "Submit")}, shape = RoundedCornerShape(10.dp), colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray
            , contentColor = Color.White)
            , onClick = {
                viewModel.insertPost(PostEntity(title = titleValue.value , body = bodyValue.value, userId = 1))

        }, modifier = Modifier.padding(horizontal = 30.dp, vertical = 13.dp))

    }
}