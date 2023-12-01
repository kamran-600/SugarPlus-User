package com.sugerplus.base

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.viewbinding.ViewBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.sugerplus.R
import com.sugerplus.util.SharedPreferenceUtil

abstract class BaseBottomSheetFragment<T : ViewBinding> : BottomSheetDialogFragment() {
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
        sharedPreference= SharedPreferenceUtil.getInstance(requireContext())
        if (this::binding.isInitialized) {
            initViews()
            initControl()
            observer()
        }
    }

    abstract fun getViewBinding(container: ViewGroup?): T

    abstract fun initViews()

    abstract fun initControl()
    abstract fun observer()

    override fun getTheme(): Int {
        return R.style.CustomBottomSheetDialog
    }


}