package com.workmanagerroomretrofit.data.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.workmanagerroomretrofit.data.local.AppDatabase
import com.workmanagerroomretrofit.data.remote.RetrofitClient
import com.workmanagerroomretrofit.data.repository.PostRepository

class PostWorker(val appContext : Context ,val params  : WorkerParameters) : CoroutineWorker(appContext , params) {
    override suspend fun doWork(): Result {
        val database = AppDatabase.getDatabase(context = appContext)
        val repo = PostRepository(RetrofitClient.retrofitApi , database)

        try {
            repo.syncPosts()
            return Result.success()
        }
        catch (e: Exception)
        {
            return Result.retry()
        }
    }
}