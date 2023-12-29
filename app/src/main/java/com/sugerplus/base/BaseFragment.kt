package com.sugerplus.base

import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import androidx.viewbinding.ViewBinding
import com.sugerplus.util.SharedPreferenceUtil


abstract class BaseFragment<T : ViewBinding> : Fragment() {
    lateinit var binding: T
    lateinit var sharedPreference: SharedPreferenceUtil

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = getViewBinding(container)
        return if (this::binding.isInitialized) binding.root else null
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        initViews()
        initControl()
        observer()
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        sharedPreference = SharedPreferenceUtil.getInstance(requireActivity())
    }

    abstract fun getViewBinding(container: ViewGroup?): T
    abstract fun initViews()
    abstract fun initControl()

    abstract fun observer()



}