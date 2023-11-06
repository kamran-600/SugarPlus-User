package com.sugerplus.base

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.viewbinding.ViewBinding
import com.sugerplus.util.SharedPreferenceUtil


abstract class BaseActivity<T : ViewBinding> : AppCompatActivity() {
    lateinit var binding: T

    lateinit var sharedPreference: SharedPreferenceUtil

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        sharedPreference = SharedPreferenceUtil.getInstance(this)
        binding = getViewBinding()
        if (this::binding.isInitialized) {
            initViews()
            initControl()
            observer()
        }


    }

    abstract fun getViewBinding(): T
    abstract fun initViews()
    abstract fun initControl()
    abstract fun observer()
}