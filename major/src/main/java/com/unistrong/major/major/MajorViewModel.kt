package com.unistrong.major.major

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.unistrong.common.base.BaseViewModel
import com.unistrong.database.entity.Ntrip
import com.unistrong.major.BuildConfig
import com.unistrong.major.major.entity.NtripBean
import com.unistrong.major.major.respository.MajorRespository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope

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
//        respository.insert(Ntrip(username = "赵辉", password = "123456"))
//        respository.update(Ntrip(pid = 1, username = "赵辉666", password = "123456"))

        val username = BuildConfig.DEMO_LOGIN_USERNAME
        val password = BuildConfig.DEMO_LOGIN_PASSWORD
        if (username.isEmpty() || password.isEmpty()) return

        viewModelScope.launch(Dispatchers.IO) {
            respository.login(username, password)
                ?.collect {
                    ntrip.postValue(NtripBean(username = it.username))
                }
        }
    }

    fun onClick1(){

    }

    fun onClick2(){

    }

    fun onClick3(){

    }

    fun onClick4(){

    }

}