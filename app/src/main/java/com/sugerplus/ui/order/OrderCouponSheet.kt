package com.sugerplus.ui.order

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.sugerplus.R
import com.sugerplus.base.BaseBottomSheetFragment
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentOrderCouponSheetBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [OrderCouponSheet.newInstance] factory method to
 * create an instance of this fragment.
 */
class OrderCouponSheet : BaseBottomSheetFragment<FragmentOrderCouponSheetBinding>() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }


    override fun getViewBinding(container: ViewGroup?): FragmentOrderCouponSheetBinding {
        return FragmentOrderCouponSheetBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
    }

    override fun initControl() {
    }

    override fun observer() {
    }

    companion object {

        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            OrderCouponSheet().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}