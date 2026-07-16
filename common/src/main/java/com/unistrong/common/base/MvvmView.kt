package com.unistrong.common.base

import androidx.databinding.ViewDataBinding

/**
 * Shared MVVM contract for data-binding backed views (Activities and Fragments).
 * Centralises the lifecycle hooks that both [BaseActivity] and [BaseFragment]
 * previously declared independently.
 */
interface MvvmView<T : ViewDataBinding, E : BaseViewModel> {

    /** Layout resource inflated for this view. */
    fun getLayout(): Int

    /** Creates the [BaseViewModel] backing this view, or null when none is needed. */
    fun initViewModel(): E?

    /** Called once the binding and view model are ready to populate data. */
    fun initData()
}
