package com.unistrong.network

import android.text.TextUtils
import android.util.Log
import com.google.gson.GsonBuilder
import com.unistrong.network.entity.ResponseWrapper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.UnsupportedEncodingException
import java.net.URLDecoder
import java.util.concurrent.TimeUnit


object RetrofitManager {

    private var mRetrofit: Retrofit? = null
    private var apiservice: ApiService? = null

    init {
        val loggingInterceptor = HttpLoggingInterceptor(object : HttpLoggingInterceptor.Logger {
            override fun log(message: String) {
                try {
                    if (TextUtils.isEmpty(message)) return
                    val s = message!!.substring(0, 1)
                    //如果收到响应是json才打印
                    if ("{" == s || "[" == s) {
                        Log.e(
                            "OKHttp--如果收到响应是json才打印---RetrofitService------------>",
                            URLDecoder.decode(message, "utf-8")
                        )
                    }
                } catch (e: UnsupportedEncodingException) {
                    e.printStackTrace()
                    Log.e(
                        "OKHttp-----RetrofitService",
                        "-----UnsupportedEncodingException-----message------>" + message
                    )
                }
            }
        })
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY)


        val builder = OkHttpClient.Builder()
        val client = builder
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .addInterceptor(loggingInterceptor)
            .addNetworkInterceptor(object : Interceptor {
                override fun intercept(chain: Interceptor.Chain): Response {

                    val request = chain.request()
                    val response = chain.proceed(request)
                    Log.e("Okhttp interceptor", response.body.toString())
                    return response;
                }

            })
            .build()


        val gson = GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").serializeNulls().create()
        mRetrofit = Retrofit.Builder()
            .baseUrl("http://rinolog.unistrong.com:14000")
            .addConverterFactory(GsonConverterFactory.create(gson))
            .client(client)
            .build()

        apiservice = mRetrofit?.create(ApiService::class.java)

    }

    fun <T> createService(service: Class<T>): T? {
        return mRetrofit!!.create<T>(service)
    }

    fun getApiServeice() = apiservice


    suspend fun <T> request(responseWrapper: ResponseWrapper<T>): Flow<T> {
        val response: Flow<T> = flow {
            if (responseWrapper.errorCode == 0) {
                emit(responseWrapper.data)
            } else {
                Log.e("RetrofitManager", responseWrapper.errorMsg)
            }

        }
        return response
    }
}

