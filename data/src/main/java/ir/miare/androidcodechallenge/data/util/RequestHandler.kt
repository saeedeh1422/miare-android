package ir.miare.androidcodechallenge.data.util

import ir.miare.androidcodechallenge.domain.util.DataResult
import retrofit2.HttpException
import java.io.IOException


suspend fun <T> safeApiCall( apiCall: suspend () -> T): DataResult<T> {
    return try {
            DataResult.Success(apiCall.invoke())
        } catch (throwable: Throwable) {
            when (throwable) {
                is IOException -> DataResult.NetworkError
                is HttpException -> {
                    val code = throwable.code()
                    val errorResponse = convertErrorBody(throwable)
                    DataResult.Error(code, errorResponse)
                }
                else -> {
                    DataResult.Error(null, null)
                }
            }
        }

}

private fun convertErrorBody(throwable: HttpException): String {
    return try {
        throwable.response()?.errorBody()?.string() ?: "Unknown Error!"
    } catch (exception: Exception) {
        "Unknown Error!"
    }
}