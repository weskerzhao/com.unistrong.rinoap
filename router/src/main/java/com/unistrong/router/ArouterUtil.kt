package com.unistrong.router

import android.app.Application
import android.content.Context
import com.alibaba.android.arouter.launcher.ARouter


object ArouterUtil {

    // 初始化
    fun init(application: Application, isDebug: Boolean = false) {
        if (isDebug) {
            ARouter.openLog();     // 打印日志
            ARouter.openDebug();   // 开启调试模式(如果在InstantRun模式下运行，必须开启调试模式！线上版本需要关闭,否则有安全风险)
        }
        ARouter.init(application); // 尽可能早，推荐在Application中初始化
    }

    // 应用内跳转
    fun navigation(path: String) {
        ARouter.getInstance().build(path).navigation()
    }

    // 注入
    fun inject(thiz: Context) {
        ARouter.getInstance().inject(thiz)
    }
}