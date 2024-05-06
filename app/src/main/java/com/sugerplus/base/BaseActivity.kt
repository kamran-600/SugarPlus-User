package com.sugerplus.base

import android.content.Context
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.viewbinding.ViewBinding
import com.dietstationrestaurant.Localization.LocaleHelper
import com.sugerplus.util.Const
import com.sugerplus.util.ConvertLanguage
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.statusBarTransparentWithWhite


abstract class BaseActivity<T : ViewBinding> : AppCompatActivity() {
    lateinit var binding: T

    lateinit var sharedPreference: SharedPreferenceUtil

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)

        sharedPreference = SharedPreferenceUtil.getInstance(this)
        LocaleHelper.setLocale(this, sharedPreference.language)
        binding = getViewBinding()
        if (this::binding.isInitialized) {
            statusBarTransparentWithWhite()
            initViews()
            initControl()
            observer()

        }
        setContentView(binding.root)
    }
    //for change Language (Arabic||English)
    override fun attachBaseContext(newBase: Context?) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            super.attachBaseContext(ConvertLanguage.wrap(newBase, Const.lang))
        } else {
            super.attachBaseContext(newBase)
        }
    }

    abstract fun getViewBinding(): T
    abstract fun initViews()
    abstract fun initControl()
    abstract fun observer()
}