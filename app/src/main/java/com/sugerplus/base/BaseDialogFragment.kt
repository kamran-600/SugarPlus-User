package com.sugerplus.base

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import androidx.viewbinding.ViewBinding
import com.sugerplus.R
import com.sugerplus.util.SharedPreferenceUtil

abstract class BaseDialogFragment<T : ViewBinding> : DialogFragment() {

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
        if (this::binding.isInitialized) {
            sharedPreference= SharedPreferenceUtil.getInstance(ctx = requireContext())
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