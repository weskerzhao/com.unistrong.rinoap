package com.unistrong.common.base

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData

open class BaseViewModel(application: Application) : AndroidViewModel(application) {

    /** Emits a user-facing message whenever an operation fails, so errors are surfaced
     * to observers instead of being swallowed. */
    val errorMessage by lazy { MutableLiveData<String>() }
}