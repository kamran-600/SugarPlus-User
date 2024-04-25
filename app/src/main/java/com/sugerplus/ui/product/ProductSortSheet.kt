package com.sugerplus.ui.product

import android.os.Bundle
import android.view.ViewGroup
import com.sugerplus.R
import com.sugerplus.base.BaseBottomSheetFragment
import com.sugerplus.databinding.FragmentProductSortSheetBinding

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"


class ProductSortSheet : BaseBottomSheetFragment<FragmentProductSortSheetBinding>() {
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var listener122: SortListener

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    fun setSortListener(lit: SortListener) {
        this.listener122 = lit
    }


    override fun getViewBinding(container: ViewGroup?): FragmentProductSortSheetBinding {
        return FragmentProductSortSheetBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
    }

    override fun initControl() {
        if (sharedPreference.language == "ar") {
            binding.tvBack.setCompoundDrawablesWithIntrinsicBounds(
                null, null, resources.getDrawable(
                    R.drawable.pink_arrow
                ), null
            )
        }
        binding.tvBack.setOnClickListener { dismiss() }
        binding.productSortBy.setOnCheckedChangeListener { radioGroup, i ->
            when (i) {
                binding.rbHighLow.id -> {
                    listener122.onItemClick(1)
                }

                binding.rbLowHigh.id -> {
                    listener122.onItemClick(2)
                }

                binding.rbHighestRating.id -> {
                    listener122.onItemClick(3)
                }

                binding.rbLowestRating.id -> {
                    listener122.onItemClick(4)
                }

                binding.rbAZ.id -> {
                    listener122.onItemClick(5)
                }

                binding.zA.id -> {
                    listener122.onItemClick(6)
                }
            }
        }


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

    interface SortListener {
        fun onItemClick(sort: Int)
    }
}