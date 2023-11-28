package com.sugerplus.ui.home

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.sugerplus.R
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentBagBinding

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"


class BagFragment : BaseFragment<FragmentBagBinding>() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun getViewBinding(container: ViewGroup?): FragmentBagBinding {
        return  FragmentBagBinding.inflate(layoutInflater,container,false)
    }

    override fun initViews() {
    }

    override fun initControl() {
    }

    override fun observer() {
    }


    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            BagFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}