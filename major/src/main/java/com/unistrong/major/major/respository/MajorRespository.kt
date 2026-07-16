package com.unistrong.major.major.respository

import android.app.Application
import com.unistrong.database.AppDatabase
import com.unistrong.database.dao.NtripDAO
import com.unistrong.database.entity.Ntrip
import com.unistrong.network.ApiService
import com.unistrong.network.RetrofitManager
import com.unistrong.network.entity.Account
import com.unistrong.network.entity.ResponseWrapper
import kotlinx.coroutines.flow.Flow

class MajorRespository(application: Application) {

    val ntripDAO: NtripDAO by lazy {
        AppDatabase.getInstance(application).ntripDAO()
    }


    fun insert(ntrip: Ntrip) {
        ntripDAO.insert(Ntrip(username = "赵辉", password = "123456"))

    }

    fun update(ntrip: Ntrip) {
        ntripDAO.update(Ntrip(pid = 1, username = "赵辉666", password = "123456"))
    }

    fun getAll(pid: Int): Flow<Ntrip> {
        return ntripDAO.getAllNtrip(pid)
    }

    suspend fun login(username: String, password: String): Flow<Account> {
        val apiService = RetrofitManager.getApiServeice()
            ?: throw IllegalStateException("ApiService is not initialized")
        return RetrofitManager.request(apiService.login(username, password))
    }

}