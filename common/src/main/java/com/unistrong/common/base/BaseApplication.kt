package com.unistrong.common.base

import android.app.Application
import com.unistrong.router.ArouterUtil

open class BaseApplication : Application(){

    override fun onCreate() {
        super.onCreate()
        // Every application entry point in the project needs ARouter initialised as
        // early as possible, so centralise it here instead of repeating it per module.
        ArouterUtil.init(this)
    }
}