package com.unistrong.network

import com.coder.vincent.sharp_retrofit.call_adapter.flow.FlowCallAdapterFactory
import com.unistrong.network.RetrofitManager.mRetrofit
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit


object RetrofitManager {

    private var mRetrofit: Retrofit? = null

    init {
        val builder = OkHttpClient.Builder()
        val client = builder
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .addInterceptor(HttpLoggingInterceptor())
            .build()

        mRetrofit = Retrofit.Builder()
            .baseUrl("http://rinolog.unistrong.com:14000")
            .addCallAdapterFactory(FlowCallAdapterFactory.create())
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()

    }

    fun<T> createService(service: Class<T>): T? {
        return mRetrofit!!.create<T>(service)
    }
}