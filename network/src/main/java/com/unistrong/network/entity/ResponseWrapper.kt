package com.unistrong.network.entity

data class ResponseWrapper<T>(
    val `data`: T,
    val errorCode: Int,
    val errorMsg: String
)