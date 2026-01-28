package com.workmanagerroomretrofit.data.remote

import com.workmanagerroomretrofit.data.local.entities.PostEntity
import com.workmanagerroomretrofit.data.models.PostX
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiInterface {

    @POST("posts/add")
    fun addPost(@Body post : PostEntity) : Response<PostEntity>
}