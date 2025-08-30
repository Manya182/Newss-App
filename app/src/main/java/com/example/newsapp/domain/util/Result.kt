package com.example.newsapp.domain.util

sealed class Result<out T> {
    object Idle: Result<Nothing>()
    object Loading: Result<Nothing>()
    class Success<T>(var data: T?): Result<T>()
    class Error(var messag: String): Result<Nothing>()
}