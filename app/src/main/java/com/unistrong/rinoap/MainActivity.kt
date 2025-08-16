package com.unistrong.rinoap

import android.os.Bundle
import com.unistrong.common.base.BaseActivity
import com.unistrong.common.base.BaseViewModel
import com.alibaba.android.arouter.facade.annotation.Route
import com.unistrong.rinoap.databinding.ActivityMainBinding
import com.unistrong.router.ArouterUtil
import com.unistrong.router.RoutingTable


@Route(path = RoutingTable.APP_MAIN_ACTIVITY)
class MainActivity : BaseActivity<ActivityMainBinding, BaseViewModel>() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ArouterUtil.navigation("/major/MajorActivity")
    }

    override fun getLayout(): Int = R.layout.activity_main
    override fun initView() {
    }

    override fun initData() {
    }

    override fun initViewModel(): BaseViewModel? {
        return null
    }
}