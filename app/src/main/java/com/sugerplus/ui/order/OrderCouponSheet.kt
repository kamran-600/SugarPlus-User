package com.sugerplus.ui.order

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.adapter.CouponAdapter
import com.sugerplus.base.BaseBottomSheetFragment
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentOrderCouponSheetBinding
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.viewmodel.M2ViewModel

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"

class OrderCouponSheet : BaseBottomSheetFragment<FragmentOrderCouponSheetBinding>() {
    private var param1: String? = null
    lateinit var viewModel: M2ViewModel
    lateinit var adapter: CouponAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
        }
    }


    override fun getViewBinding(container: ViewGroup?): FragmentOrderCouponSheetBinding {
        return FragmentOrderCouponSheetBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
        viewModel = ViewModelProvider(requireActivity())[M2ViewModel::class.java]
        adapter = CouponAdapter(requireContext())
    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { dismiss() }
        val params = HashMap<Any?, Any?>()
        params[Enums.category.toString()] = arrayListOf<String>("6553af52f398e936da22594a")
        params[Enums.sub_category.toString()] = arrayListOf<String>("655605e534960ec38ae00f5d")
        viewModel.getCoupon(sharedPreference.accessToken, params)
    }

    override fun observer() {
        viewModel.progress.observe(this) {
            if (it) binding.progressBar2323.visibility = View.VISIBLE
            else binding.progressBar2323.visibility = View.INVISIBLE

        }
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(requireContext(), it)
        }

        viewModel.getCouponRes.observe(this) {
            it.response?.let {
               // adapter.clearData()
                adapter.setData(it)
                binding.rvCoupon.adapter = adapter
            }
        }
    }

    companion object {

        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String) = OrderCouponSheet().apply {
            arguments = Bundle().apply {
                putString(ARG_PARAM1, param1)
            }
        }
    }
}