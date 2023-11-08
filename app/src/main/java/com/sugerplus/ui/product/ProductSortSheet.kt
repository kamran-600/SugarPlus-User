package com.sugerplus.ui.product

import android.os.Bundle
import android.view.ViewGroup
import com.sugerplus.base.BaseBottomSheetFragment
import com.sugerplus.databinding.FragmentProductSortSheetBinding

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"


class ProductSortSheet : BaseBottomSheetFragment<FragmentProductSortSheetBinding>() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }


    override fun getViewBinding(container: ViewGroup?): FragmentProductSortSheetBinding {
        return FragmentProductSortSheetBinding.inflate(layoutInflater, container, false)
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
            ProductSortSheet().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}