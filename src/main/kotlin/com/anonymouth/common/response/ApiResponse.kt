package com.anonymouth.common.response

data class ApiResponse<T>(
    val success: Boolean,
    val data: T? = null,
    val error: ErrorResponse? = null,
) {
    companion object {
        fun <T> ok(data: T): ApiResponse<T> = ApiResponse(success = true, data = data)

        fun <T> ok(): ApiResponse<T> = ApiResponse(success = true)

        fun <T> fail(error: ErrorResponse): ApiResponse<T> = ApiResponse(success = false, error = error)
    }
}

data class ErrorResponse(
    val code: String,
    val message: String,
)
