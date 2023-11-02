package com.sugerplus.base

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.sugerplus.webservice.ApiInterface
import com.sugerplus.webservice.Retrofit


abstract class BaseViewModel : ViewModel() {
    val throwable = MutableLiveData<Throwable?>()
    val success = MutableLiveData<Any>()

    val api : ApiInterface by lazy {
        Retrofit.createBaseApiService()
    }

    fun onResponseError(it: Throwable?) {
        throwable.postValue(it)
    }

}