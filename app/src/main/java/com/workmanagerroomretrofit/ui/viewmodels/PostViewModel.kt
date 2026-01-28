package com.workmanagerroomretrofit.ui.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.application
import androidx.lifecycle.viewModelScope
import androidx.work.Constraints
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequest
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.workmanagerroomretrofit.data.local.AppDatabase
import com.workmanagerroomretrofit.data.local.entities.PostEntity
import com.workmanagerroomretrofit.data.remote.RetrofitClient
import com.workmanagerroomretrofit.data.repository.PostRepository
import com.workmanagerroomretrofit.data.worker.PostWorker
import com.workmanagerroomretrofit.utils.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostViewModel @Inject constructor(application: Application) : AndroidViewModel(application) {
    val repo= PostRepository(RetrofitClient.retrofitApi, AppDatabase.getDatabase(application))
    var _insertPostState = MutableStateFlow<Result<PostEntity>>(Result.LOADING)
    val insertPostState = _insertPostState
    var _getAllPostaState = MutableStateFlow<Result<List<PostEntity>>>(Result.LOADING)
    val getAllPostsState = _getAllPostaState

    init {
        getAllPosts()
        syncAllPosts()
    }

    fun getAllPosts()
    {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                getAllPostsState.value  = Result.SUCCESS(repo.getAllPosts())
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun insertPost(post: PostEntity)
    {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                repo.addPost(post)
                _insertPostState.value = Result.SUCCESS(post)
            }
            catch (e: Exception)
            {
                e.printStackTrace()
            }
        }
    }

    fun syncAllPosts()
    {
        val constraints = Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
        val request = OneTimeWorkRequestBuilder<PostWorker>().setConstraints(constraints).build()
        WorkManager.getInstance(application).enqueue(request)
    }
}