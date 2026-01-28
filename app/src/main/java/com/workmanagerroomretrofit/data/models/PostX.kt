package com.workmanagerroomretrofit.data.models

data class PostX(
    val body: String,
    val id: Int,
    val tags: List<String>,
    val title: String,
    val userId: Int,
    val views: Int
)