package com.unistrong.major

import com.unistrong.common.base.BaseApplication
import com.unistrong.router.ArouterUtil

class MajorApplication: BaseApplication() {
    override fun onCreate() {
        super.onCreate()        // 这两行必须写在init之前，否则这些配置在init过程中将无效
        ArouterUtil.init(this)
    }
}