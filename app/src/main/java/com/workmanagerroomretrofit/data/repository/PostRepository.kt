package com.workmanagerroomretrofit.data.repository

import com.workmanagerroomretrofit.data.local.AppDatabase
import com.workmanagerroomretrofit.data.local.entities.PostEntity
import com.workmanagerroomretrofit.data.models.PostX
import com.workmanagerroomretrofit.data.remote.ApiInterface
import com.workmanagerroomretrofit.data.remote.RetrofitClient
import retrofit2.Response


class PostRepository(val api: ApiInterface, val database: AppDatabase) {

    suspend fun addPost(post : PostEntity)
    {
        return database.postDao().insertPost(post)
    }

    suspend fun syncPosts()
    {
        val unsyncedPosts = database.postDao().getUnSyncedPosts()
        unsyncedPosts.forEach {
            val result =RetrofitClient.retrofitApi.addPost(it)
            if(result.isSuccessful)
            database.postDao().markPostSync(it.id)
        }
    }

    suspend fun getAllPosts(): List<PostEntity>
    {
        return database.postDao().getAllPosts()
    }
}