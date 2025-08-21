package com.unistrong.network

import android.text.TextUtils
import android.util.Log
import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.UnsupportedEncodingException
import java.net.URLDecoder
import java.util.concurrent.TimeUnit


object RetrofitManager {

    private var mRetrofit: Retrofit? = null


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
            .build()


        val gson = GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").serializeNulls().create()
        mRetrofit = Retrofit.Builder()
            .baseUrl("http://rinolog.unistrong.com:14000")
            .addConverterFactory(GsonConverterFactory.create(gson))
            .client(client)
            .build()

    }

    fun<T> createService(service: Class<T>): T? {
        return mRetrofit!!.create<T>(service)
    }
}