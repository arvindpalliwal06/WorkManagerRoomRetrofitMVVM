package com.workmanagerroomretrofit.utils

sealed class Result<out T> {
    data class SUCCESS<T>(val data : T) : Result<T>()
    data class ERROR(val error : String): Result<Nothing>()
    object LOADING: Result<Nothing>()
}