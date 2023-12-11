package com.sugerplus.ui.product

import android.os.Bundle
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentProductReviewBinding
import com.sugerplus.viewmodel.M2ViewModel


private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"


class ProductReviewFragment : BaseFragment<FragmentProductReviewBinding>() {
    lateinit var viewModel: M2ViewModel
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun getViewBinding(container: ViewGroup?): FragmentProductReviewBinding {
        return FragmentProductReviewBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
    }

    override fun initControl() {

    }

    override fun observer() {

    }


    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            ProductReviewFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}