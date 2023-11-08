package com.sugerplus.ui.product

import android.util.Log
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.adapter.RecommendationsItemAdapter
import com.sugerplus.adapter.SubcategoriesAdapter2
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityProductListBinding
import com.sugerplus.response.SubcategoriesDetails
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.viewmodel.M2ViewModel

class ProductListActivity : BaseActivity<ActivityProductListBinding>() {
    private lateinit var m2ViewModel: M2ViewModel
    private val TAG = ProductDetailsActivity::class.java.simpleName
    private val sortSheet = ProductSortSheet.newInstance("gg", "")
    private val filterSheet = ProductFilterSheet.newInstance("ggg", "hffhh")
    var catId = ""
    var subCatId = ""
    var subCatList = ArrayList<SubcategoriesDetails>()

    override fun getViewBinding(): ActivityProductListBinding {
        return ActivityProductListBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        catId = intent.getStringExtra(Enums.category.toString()).toString()
        Log.e(TAG, "initViews: $catId")
        subCatList.add(0, SubcategoriesDetails("", "", "", "", "", "", 0, "All Product", 0, ""))
        val list =
            intent.getSerializableExtra(Enums.sub_category.toString()) as ArrayList<SubcategoriesDetails>?
        list?.let {
            subCatList.addAll(list)
            val subcategoriesAdapter = SubcategoriesAdapter2(this@ProductListActivity, subCatList)
            binding.rvSubcategories.adapter = subcategoriesAdapter
        }

        m2ViewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        val params = HashMap<Any?, Any?>()
        params[Enums.category.toString()] = ""
        params[Enums.discount_upto.toString()] = ""
        params[Enums.max_price.toString()] = ""
        params[Enums.sort_by.toString()] = ""
        params[Enums.min_price] = ""
        params[Enums.sub_category] = ""
        m2ViewModel.getProductList(params)
    }

    override fun initControl() {
        binding.constraintSortBy.setOnClickListener {
            CommonUtils.removeFragment(supportFragmentManager, TAG)
            sortSheet.show(supportFragmentManager, TAG)
        }

        binding.constraintFilter.setOnClickListener {
            CommonUtils.removeFragment(supportFragmentManager, TAG)
            filterSheet.show(supportFragmentManager, TAG)
        }
        binding.tvBack.setOnClickListener { finish() }
    }

    override fun observer() {
        m2ViewModel.productListResponse.observe(this@ProductListActivity) {
            it.response?.let { item ->
                val adapter = RecommendationsItemAdapter(item)
                binding.productList.adapter = adapter
                adapter.notifyDataSetChanged()
            } ?: kotlin.run {
                Log.e(TAG, "No Data")
            }
        }
    }
}
