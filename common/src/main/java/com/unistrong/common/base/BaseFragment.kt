package com.unistrong.common.base

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider

abstract class BaseFragment<T : ViewDataBinding, E : BaseViewModel> : Fragment() {
    protected var mBinding: T? = null
    protected var vm: E? = null
    protected var viewModelProvider: ViewModelProvider? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        mBinding = DataBindingUtil.inflate<T>(inflater, getLayout(),container,false)
        return mBinding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        init()
        initView(savedInstanceState)
        initData()
    }

    private fun init() {
        mBinding?.lifecycleOwner = this
        viewModelProvider = ViewModelProvider(requireActivity())
        vm = initViewModel()
    }


    abstract fun getLayout(): Int
    abstract fun initViewModel() : E?
    abstract fun initView(savedInstanceState: Bundle?)
    abstract fun initData()

}