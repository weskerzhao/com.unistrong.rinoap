package com.unistrong.major.major

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import androidx.core.app.ActivityCompat
import androidx.lifecycle.LiveData
import androidx.lifecycle.lifecycleScope
import com.alibaba.android.arouter.facade.annotation.Route
import com.amap.api.location.AMapLocationClient
import com.amap.api.maps.MapsInitializer
import com.amap.api.navi.NaviSetting
import com.unistrong.common.base.BaseActivity
import com.unistrong.database.entity.Ntrip
import com.unistrong.major.R
import com.unistrong.major.databinding.ActivityMajorBinding
import com.unistrong.major.major.entity.NtripBean
import com.unistrong.router.RoutingTable
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import kotlin.collections.get


@Route(path = RoutingTable.MAJOR_MAIN_ACTIVITY)
class MajorActivity : BaseActivity<ActivityMajorBinding, MajorViewModel>() {

    var ntripList: LiveData<List<Ntrip>>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun getLayout(): Int = R.layout.activity_major


    override fun initView() {
        initMap()

    }

    private fun initMap() {
        NaviSetting.updatePrivacyShow(this, true, true)
        NaviSetting.updatePrivacyAgree(this, true)
        MapsInitializer.updatePrivacyShow(this, true, true);
        MapsInitializer.updatePrivacyAgree(this, true);
        AMapLocationClient.updatePrivacyAgree(this, true);
        AMapLocationClient.updatePrivacyShow(this, true, true);

    }

    override fun initData() {
        vm!!.ntrip.value = NtripBean(username = "666 ")
        vm?.getAppDateBase()
        mBinding?.vm = vm
        registerNtripData()


    }

    override fun initViewModel(): MajorViewModel? {
        return viewModelProvider?.get(MajorViewModel::class.java)
    }

    fun registerNtripData() {

//        val allNtripList: LiveData<List<Ntrip>>? = vm?.respository?.ntripDAO?.getAllNtripList()
//        allNtripList?.observe(this) {
//            item -> {
//            vm?.ntrip?.value = NtripBean(
//                    username = item?.get(0)?.username,
//                    password = item?.get(0)?.password
//                )
//        } }


        var allNtrip = vm?.respository?.getAll(1)
        lifecycleScope.launch(Dispatchers.IO) {
            allNtrip
                ?.catch { e ->
                    Log.e("MajorActivity", "failed to load Ntrip data", e)
                    vm?.errorMessage?.postValue(e.message ?: "数据加载失败")
                }
                ?.collect { item ->
                    vm?.ntrip?.postValue(
                        NtripBean(
                            username = item?.username,
                            password = item?.password
                        )
                    )
                }
        }
    }



}