package com.sugerplus.ui.product

import android.os.Bundle
import android.util.Log
import android.view.ViewGroup
import com.sugerplus.adapter.SubcategoryAdapter3
import com.sugerplus.base.BaseBottomSheetFragment
import com.sugerplus.databinding.FragmentProductFilterSheetBinding
import com.sugerplus.response.SubcategoriesDetails


private const val SUB_CAT = "sub_cate_list"
private const val ARG_PARAM2 = "param2"


class ProductFilterSheet : BaseBottomSheetFragment<FragmentProductFilterSheetBinding>(),
    SubcategoryAdapter3.ItemClickListener {
    private lateinit var subCatList: ArrayList<SubcategoriesDetails>
    private lateinit var listenerrr: FilterListener
    private var param2: String? = null
    private var subCatId = ""
    private var minPrice = 0
    private var maxPrice = 0
    private var discount = 0
    private var mSelectedPosition = -1
    private lateinit var   subcategoriesAdapter:SubcategoryAdapter3

    fun setListener(ltt: FilterListener) {
        listenerrr = ltt
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            subCatList = it.getSerializable(SUB_CAT) as ArrayList<SubcategoriesDetails>
            param2 = it.getString(ARG_PARAM2)
        }
    }


    override fun getViewBinding(container: ViewGroup?): FragmentProductFilterSheetBinding {
        return FragmentProductFilterSheetBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
        subcategoriesAdapter = SubcategoryAdapter3(requireContext(), subCatList)
        subcategoriesAdapter.setListener(this@ProductFilterSheet)
        binding.recyclerView2.adapter = subcategoriesAdapter
        subcategoriesAdapter.notifyDataSetChanged()
    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { dismiss() }

        binding.btnClear.setOnClickListener {
            subcategoriesAdapter.clearSelectedItem(mSelectedPosition)
            listenerrr.onClearFilter()
            binding.radioGroup.clearCheck()
            subcategoriesAdapter.clearItemSelection()
            dismiss()
        }

        binding.btnApply.setOnClickListener {
            listenerrr.onApplyFilter(subCatId, minPrice, maxPrice, discount)
            subcategoriesAdapter.selectedPosition=-1
           // subcategoriesAdapter.updatePrivousPos(mSelectedPosition)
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
        fun newInstance(subCateList: ArrayList<SubcategoriesDetails>, param2: String) =
            ProductFilterSheet().apply {
                arguments = Bundle().apply {
                    putSerializable(SUB_CAT, subCateList)
                    putString(ARG_PARAM2, param2)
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

    override fun onItemClick(id: String, selectedPosition:Int) {
        subCatId = id
        mSelectedPosition = selectedPosition
       // binding.recyclerView2.post { subcategoriesAdapter.notifyDataSetChanged() }
        // subcategoriesAdapter.notifyDataSetChanged()
    }
}