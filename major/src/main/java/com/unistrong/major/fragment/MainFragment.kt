package com.unistrong.major.fragment

import android.Manifest
import android.os.Bundle
import android.util.Log
import androidx.activity.result.contract.ActivityResultContracts
import com.amap.api.location.AMapLocation
import com.amap.api.location.AMapLocationClient
import com.amap.api.location.AMapLocationClientOption
import com.amap.api.location.AMapLocationClientOption.AMapLocationMode
import com.amap.api.maps.AMap
import com.amap.api.maps.CameraUpdateFactory
import com.amap.api.maps.LocationSource
import com.amap.api.maps.MapView
import com.amap.api.maps.model.CameraPosition
import com.amap.api.maps.model.LatLng
import com.amap.api.maps.model.MyLocationStyle
import com.unistrong.common.base.BaseFragment
import com.unistrong.major.R
import com.unistrong.major.databinding.FragmentMainBinding


class MainFragment : BaseFragment<FragmentMainBinding, MainViewModel>() {
    var aMap : AMap? = null
    var mapView: MapView? = null

    override fun getLayout(): Int = R.layout.fragment_main

    override fun initViewModel(): MainViewModel? {
        return viewModelProvider?.get(MainViewModel::class.java)
    }

    override fun initView(savedInstanceState: Bundle?) {
        mBinding?.map?.onCreate(savedInstanceState)
        requestLocationPermission()


    }

    override fun initData() {

    }

    override fun onResume() {
        super.onResume()
        mapView?.onResume()
    }

    override fun onPause() {
        super.onPause()
        mapView?.onPause()
    }

    override fun onDestroy() {
        super.onDestroy()
        mapView?.onDestroy()
    }

    fun requestLocationPermission() {
        // 请求权限
        permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)

    }

    val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {

            Log.d("map", "---------------------OKOKOKOKOKOKOKO")
            initMap()
        } else {

            Log.d("map", "---------------------nononononononon")
            initMap()
        }
    }


    private fun initMap () {
        mapView = mBinding?.map
        aMap = mBinding?.map?.map

        aMap?.setLocationSource(object : LocationSource{
            override fun activate(p0: LocationSource.OnLocationChangedListener?) {
                var mLoc : AMapLocation? = null

                //初始化定位参数
                val mLocationOption = AMapLocationClientOption()

                //设置为高精度定位模式
                mLocationOption.setLocationMode(AMapLocationMode.Hight_Accuracy)
                //声明AMapLocationClient类对象
                val mLocationClient: AMapLocationClient? = AMapLocationClient(activity?.applicationContext)
                mLocationClient?.setLocationListener {
                    mLoc = it
                }
                mLocationClient?.setLocationOption(mLocationOption)
                mLocationClient?.startLocation()
            }

            override fun deactivate() {
            }

        })

        val myLocationStyle: MyLocationStyle?
        myLocationStyle =
            MyLocationStyle() //初始化定位蓝点样式类myLocationStyle.myLocationType(MyLocationStyle.LOCATION_TYPE_LOCATION_ROTATE);//连续定位、且将视角移动到地图中心点，定位点依照设备方向旋转，并且会跟随设备移动。（1秒1次定位）如果不设置myLocationType，默认也会执行此种模式。
        myLocationStyle.interval(2000) //设置连续定位模式下的定位间隔，只在连续定位模式下生效，单次定位模式下不会生效。单位为毫秒。
        aMap?.myLocationStyle = myLocationStyle //设置定位蓝点的Style
        aMap?.isMyLocationEnabled = true // 设置为true表示启动显示定位蓝点，false表示隐藏定位蓝点并不进行定位，默认是false。

        myLocationStyle.myLocationType(MyLocationStyle.LOCATION_TYPE_FOLLOW)



        mBinding?.zoom3d?.setOnClickListener {
            aMap?.apply {
                animateCamera(CameraUpdateFactory.newCameraPosition(CameraPosition(
                    LatLng(39.9042, 116.4074),
                    21F,
                    90F,
                    0F
                )))//设置地图的放缩
            }
        }

        mBinding?.zoom2d?.setOnClickListener {
            aMap?.apply {
                animateCamera(CameraUpdateFactory.newCameraPosition(CameraPosition(
                    LatLng(39.9042, 116.4074),
                    21F,
                    0F,
                    0F
                )))//设置地图的放缩
            }
        }
    }

}