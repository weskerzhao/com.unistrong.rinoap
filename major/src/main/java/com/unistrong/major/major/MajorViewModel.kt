package com.unistrong.major.major

import android.app.Application
import android.util.Log
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.unistrong.common.base.BaseViewModel
import com.unistrong.database.AppDatabase
import com.unistrong.database.dao.NtripDAO
import com.unistrong.database.entity.Ntrip
import com.unistrong.major.major.entity.NtripBean
import com.unistrong.major.major.respository.MajorRespository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.withContext

class MajorViewModel(application: Application) : BaseViewModel(application) {


    val ntrip by lazy { MutableLiveData<NtripBean>() }

    val respository by lazy { MajorRespository(application) }


    fun getAppDateBase() {
        respository.insert(Ntrip(username = "赵辉", password = "123456"))
    }

    fun setNtripInfo() {
        ntrip.value = NtripBean(username = "赵辉")
    }

    fun onclick() {
        respository.insert(Ntrip(username = "赵辉", password = "123456"))
        respository.update(Ntrip(pid = 1, username = "赵辉666", password = "123456"))

        viewModelScope.launch(Dispatchers.IO) {
            val login = respository.login("ly02564828", "mypcb89sj4")
            Log.d("Major--->", login.toString())
            var data = login?.data
            Log.d("Major--->", data?.username!!)
            withContext (Dispatchers.Main ){
                ntrip.value = NtripBean(username = data?.username)
            }
            println("My events are consumed successfully")






        }
    }
}