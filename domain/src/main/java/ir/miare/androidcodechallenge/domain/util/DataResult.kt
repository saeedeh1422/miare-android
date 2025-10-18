package ir.miare.androidcodechallenge.domain.util

sealed class DataResult<out T> {
    data class Success<out T>(val value: T) : DataResult<T>()
    data class Error(val code: Int? = null, val error: String? = null) : DataResult<Nothing>()
    object NetworkError : DataResult<Nothing>()
}