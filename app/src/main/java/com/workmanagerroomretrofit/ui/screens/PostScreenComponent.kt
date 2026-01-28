package com.workmanagerroomretrofit.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.workmanagerroomretrofit.data.local.entities.PostEntity
import com.workmanagerroomretrofit.ui.viewmodels.PostViewModel
import com.workmanagerroomretrofit.utils.Result


@Composable
fun PostsScreenComponent() {

    val viewModel: PostViewModel = hiltViewModel()
    val postsList = viewModel.getAllPostsState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.getAllPosts()
    }
    when(postsList.value)
    {
        is Result.LOADING ->
        {

        }

        is Result.ERROR ->
        {

        }
        is Result.SUCCESS ->
        {
            LazyColumn(modifier = Modifier.fillMaxSize())
            {
                items((postsList.value as Result.SUCCESS<List<PostEntity>>).data)
                {
                    PostItem(it)
                }
            }
        }
    }
}

@Composable
fun PostItem(item: PostEntity)
{
    Card(shape = RoundedCornerShape(10.dp)
        , elevation  = CardDefaults.cardElevation(defaultElevation = 20.dp)
        , modifier = Modifier.fillMaxWidth().wrapContentHeight().padding(10.dp))
    {
        Column(modifier = Modifier.padding(10.dp))
        {
            Text(modifier = Modifier.wrapContentSize().padding(horizontal = 10.dp) , text = item.title, fontWeight = FontWeight.Bold , fontSize = 20.sp)
            Text(modifier = Modifier.wrapContentSize().padding(top = 15.dp).padding(horizontal = 10.dp) , text = item.body, fontSize = 20.sp)
        }

    }
}
