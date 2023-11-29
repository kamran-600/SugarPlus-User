package com.sugerplus.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.ViewGroup
import com.sugerplus.R
import com.sugerplus.adapter.CartAdapter
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentBagBinding
import com.sugerplus.ui.order.OrderDetailsActivity

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"


class BagFragment : BaseFragment<FragmentBagBinding>() {
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var cartAdapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun getViewBinding(container: ViewGroup?): FragmentBagBinding {
        return FragmentBagBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
        cartAdapter = CartAdapter(requireContext())
        binding.rvCart.adapter = cartAdapter
        binding.included122.btnAction.text = getString(R.string.place_Order)
        binding.included122.mainLayout.setOnClickListener {
            startActivity(Intent(requireContext(), OrderDetailsActivity::class.java))
        }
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