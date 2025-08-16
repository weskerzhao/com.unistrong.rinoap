package com.unistrong.common.base

import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowInsets
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.lifecycle.ViewModelProvider

abstract class BaseActivity<T : ViewDataBinding, E : BaseViewModel> : AppCompatActivity() {
    protected var mBinding: T? = null
    protected var vm: E? = null
    protected var viewModelProvider: ViewModelProvider? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(localClassName, "BaseActivity onCreate run")
        initWindow()
        init()

        initView()
        initData()

    }

    private fun init() {
        mBinding = DataBindingUtil.setContentView<T>(this, getLayout())
        mBinding?.lifecycleOwner = this
        viewModelProvider = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory(application))
        vm = initViewModel()
    }

    fun initWindow() {
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().getDecorView().getWindowInsetsController()!!.hide(
                WindowInsets.Type.statusBars() or WindowInsets.Type.navigationBars()
            )
        } else {
            getWindow().getDecorView().setSystemUiVisibility(
                (View.SYSTEM_UI_FLAG_LOW_PROFILE
                        or View.SYSTEM_UI_FLAG_FULLSCREEN
                        or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION)
            )
        }
    }


    abstract fun getLayout(): Int
    abstract fun initViewModel() : E?
    abstract fun initView()
    abstract fun initData()

}