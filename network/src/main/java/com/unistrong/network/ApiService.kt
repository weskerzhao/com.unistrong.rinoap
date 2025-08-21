package com.unistrong.network

import com.unistrong.network.entity.Account
import com.unistrong.network.entity.ResponseWrapper
import kotlinx.coroutines.flow.Flow
import retrofit2.Call
import retrofit2.http.POST
import retrofit2.http.GET
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.Header

interface ApiService {
    @FormUrlEncoded
    @POST("https://www.wanandroid.com/user/login")
    suspend fun login(
       @Field("username") username: String?,
       @Field("password") password: String?
    ): ResponseWrapper<Account>


    @GET("update/agriculture/ODM")
    fun checkSoftwareVersion(
        @Header("device") device: String?,
        @Header("kind") kind: String?,
        @Header("custom_name") customName: String?,
        @Header("odm_customer") odm: String?
    ): Call<String?>?

    @GET("update/agriculture/firmware")
    fun checkFirmwareVersion(
        @Header("device") device: String?,
        @Header("kind") kind: String?,
        @Header("custom_name") customName: String?,
        @Header("odm_customer") odm: String?
    ): Call<String?>?
}
