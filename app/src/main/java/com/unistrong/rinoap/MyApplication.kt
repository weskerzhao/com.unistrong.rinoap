package com.unistrong.rinoap

import android.util.Log
import com.unistrong.common.base.BaseApplication
import com.unistrong.router.ArouterUtil

class MyApplication : BaseApplication(){
    override fun onCreate() {
        super.onCreate()
        ArouterUtil.init(this, BuildConfig.DEBUG)
        Log.d(javaClass.name, "Arouter init()")

    }
}