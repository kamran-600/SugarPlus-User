package com.sugerplus.ui.product

import android.os.Bundle
import android.text.Html
import android.util.Log
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.sugerplus.adapter.RecommendationsItemAdapter
import com.sugerplus.adapter.ReviewAdapter
import com.sugerplus.adapter.SpecificationAdapter
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentProductReviewBinding
import com.sugerplus.response.ProductId
import com.sugerplus.util.Enums
import com.sugerplus.viewmodel.M2ViewModel


private const val PRODUCT_ID = "product_id"

class ProductReviewFragment : BaseFragment<FragmentProductReviewBinding>() {
    lateinit var viewModel: M2ViewModel
    private var product_id: String? = null
    private var TAG = ProductReviewFragment::class.java.simpleName

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            product_id = it.getString(PRODUCT_ID)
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
        viewModel.productDetailsRes.observe(this@ProductReviewFragment) {
            it.response?.rating_review?.let {
                val adapter = ReviewAdapter(requireContext(), it)
                binding.rvReview.adapter = adapter
                //  adapter.notifyItemRangeChanged(0, it.size)
            }
        }
        viewModel.progress.observe(this) {
            binding.progressBar1233.isVisible = it
        }

    }


    companion object {
        @JvmStatic
        fun newInstance(id: String) =
            ProductReviewFragment().apply {
                arguments = Bundle().apply {
                    putString(PRODUCT_ID, id)
                }
            }
    }

    override fun onResume() {
        super.onResume()
        val parms = HashMap<Any?, Any?>()
        parms[Enums.product_id.toString()] = product_id
        viewModel.getProductDetails(token = sharedPreference.accessToken,sharedPreference.language, parms)
    }
}