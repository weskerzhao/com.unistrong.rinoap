package com.unistrong.network.entity

import java.io.IOException

/**
 * Thrown when the server responds with a non-successful [ResponseWrapper.errorCode].
 * Carries the original error code and message so callers can react to (and surface)
 * the failure instead of it being silently dropped.
 */
class ApiException(
    val errorCode: Int,
    val errorMsg: String
) : IOException(errorMsg)
