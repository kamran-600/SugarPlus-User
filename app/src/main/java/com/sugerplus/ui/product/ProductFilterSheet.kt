package com.sugerplus.ui.product

import android.os.Bundle
import android.util.Log
import android.view.ViewGroup
import com.sugerplus.R
import com.sugerplus.adapter.SubcategoryAdapter3
import com.sugerplus.base.BaseBottomSheetFragment
import com.sugerplus.databinding.FragmentProductFilterSheetBinding
import com.sugerplus.response.categoryListRespnse
import com.sugerplus.response.subsubCategoryResponse


private const val SUB_CAT = "sub_cate_list"
private const val SUBSUB_CAT = "sub_sub_cate_list"
private const val ARG_PARAM2 = "param2"
private var type=0

class ProductFilterSheet : BaseBottomSheetFragment<FragmentProductFilterSheetBinding>(),
    SubcategoryAdapter3.ItemClickListener {
    var TAG = ProductFilterSheet::class.java.simpleName
    private  var subCatList=ArrayList<categoryListRespnse.Response>()
    private  var subsubCatList= ArrayList<subsubCategoryResponse.Response>()
    private lateinit var listenerrr: FilterListener
    private var param2: String? = null
    private var subCatId = ""
    private var minPrice = 0

    private var maxPrice = 0
    private var discount = 0
    private var mSelectedPosition = -1
    private lateinit var subcategoriesAdapter: SubcategoryAdapter3

    fun setListener(ltt: FilterListener) {
        listenerrr = ltt
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (type==0) {
            arguments?.let {
                subCatList = it.getSerializable(SUB_CAT) as ArrayList<categoryListRespnse.Response>
                param2 = it.getString(ARG_PARAM2)
            }
        }
        else{
            arguments?.let {
                subsubCatList = it.getSerializable(SUB_CAT) as ArrayList<subsubCategoryResponse.Response>
                param2 = it.getString(ARG_PARAM2)
            }

        }

    }


    override fun getViewBinding(container: ViewGroup?): FragmentProductFilterSheetBinding {
        return FragmentProductFilterSheetBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
        if (sharedPreference.language == "ar") {
            binding.tvBack.setCompoundDrawablesWithIntrinsicBounds(
                null, null, resources.getDrawable(
                    R.drawable.pink_arrow
                ), null
            )

        }

        if (type==1) {
            subcategoriesAdapter = SubcategoryAdapter3(requireContext(), null, subsubCatList)
        }
        else{
            subcategoriesAdapter = SubcategoryAdapter3(requireContext(), subCatList, null)

        }
        subcategoriesAdapter.setListener(this@ProductFilterSheet)
        binding.recyclerView2.adapter = subcategoriesAdapter
        subcategoriesAdapter.notifyDataSetChanged()
    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { dismiss() }

        binding.btnClear.setOnClickListener {
            if (mSelectedPosition > -1)
                subcategoriesAdapter.clearSelectedItem(mSelectedPosition)
            listenerrr.onClearFilter()
            binding.radioGroup.clearCheck()
            subcategoriesAdapter.clearItemSelection()
            dismiss()
        }

        binding.btnApply.setOnClickListener {
            listenerrr.onApplyFilter(subCatId, minPrice, maxPrice, discount)
            subcategoriesAdapter.notifyDataSetChanged()
            dismiss()
        }

        binding.seekBar.addOnChangeListener { slider, value, fromUser ->
            val values = binding.seekBar.values
            minPrice = values[0].toInt()
            maxPrice = values[1].toInt()
            Log.e("TAG", "initControl: ${minPrice} ${maxPrice}")
        }

        binding.radioGroup.setOnCheckedChangeListener { radioGroup, i ->
            when (i) {
                binding.rb20.id -> {
                    discount = 20
                }

                binding.rb30.id -> {
                    discount = 30
                }

                binding.rb40.id -> {
                    discount = 40
                }

                binding.rb50.id -> {
                    discount = 40
                }
            }
        }
    }

    override fun observer() {
    }

    companion object {

        @JvmStatic
        fun newInstance(
            subCateList: ArrayList<categoryListRespnse.Response>?,
            subsubCategory: ArrayList<subsubCategoryResponse.Response>?, param2: String
        ) =
            if (subCateList!=null) {
                type=0
                ProductFilterSheet().apply {
                    arguments = Bundle().apply {
                        putSerializable(SUB_CAT, subCateList)
                        putString(ARG_PARAM2, param2)
                    }
                }
            }
        else{
            type=1
                ProductFilterSheet().apply {
                    arguments = Bundle().apply {
                        putSerializable(SUB_CAT, subsubCategory)
                        putString(ARG_PARAM2, param2)
                    }
                }

            }
    }


    interface FilterListener {
        fun onClearFilter()
        fun onApplyFilter(
            subCatId: String,
            minPrice: Int,
            maxPrice: Int,
            discount: Int,
        )
    }

    override fun onItemClick(id: String, selectedPosition: Int) {
        subCatId = id
        mSelectedPosition = selectedPosition
    }
}