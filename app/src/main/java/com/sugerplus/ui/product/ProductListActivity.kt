package com.sugerplus.ui.product

import android.content.Intent
import android.os.Build
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.adapter.RecommendationsItemAdapter
import com.sugerplus.adapter.SubcategoriesAdapter2
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityProductListBinding
import com.sugerplus.response.SubcategoriesDetails
import com.sugerplus.ui.other.MessageDialog
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel

class ProductListActivity : BaseActivity<ActivityProductListBinding>(),
    SubcategoriesAdapter2.ItemClickListener, ProductSortSheet.SortListener,
    ProductFilterSheet.FilterListener, RecommendationsItemAdapter.ProductItemClickListener {
    private lateinit var m2ViewModel: M2ViewModel
    private val TAG = ProductDetailsActivity::class.java.simpleName
    lateinit var adapter: RecommendationsItemAdapter
    private val sortSheet = ProductSortSheet.newInstance("gg", "")
    private lateinit var filterSheet: ProductFilterSheet
    private var catId = ""
    private var subCatId = ""
    private var disUpto = 0
    private var minPrice = 0
    private var maxPrice = 0
    private var sortBy = 0
    private var redirected_from = ""
    private val messageDialog: MessageDialog by lazy {
        MessageDialog.newInstance(Enums.recommendation.toString(), getString(R.string.login_first))
    }


    override fun getViewBinding(): ActivityProductListBinding {
        return ActivityProductListBinding.inflate(layoutInflater)
    }

    @RequiresApi(Build.VERSION_CODES.R)
    override fun initViews() {
        window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
        )
        redirected_from = intent.getStringExtra(Enums.redirected_from.toString()).toString()
        catId = intent.getStringExtra(Enums.category.toString()).toString()
        redirected_from = intent.getStringExtra(Enums.redirected_from.toString()).toString()
        m2ViewModel = ViewModelProvider(this)[M2ViewModel::class.java]

        if (redirected_from == Enums.banner.toString()) {
            m2ViewModel.sub_category_list(sharedPreference.accessToken, catId)
        } else if (redirected_from == Enums.recommendation.toString() || redirected_from ==Enums.add_to_bag.toString()) {
            m2ViewModel.category_list(sharedPreference.accessToken)
            binding.textView2.text="Recommend Product List"
        } else {
            subCatId = intent.getStringExtra(Enums.sub_category.toString()).toString()
            val list =
                intent.getSerializableExtra(Enums.sub_category_list.toString()) as ArrayList<SubcategoriesDetails>?
            list?.let {
                val subCatList = ArrayList<SubcategoriesDetails>()
                subCatList.add(
                    0,
                    SubcategoriesDetails(
                        "dev1234413l123",
                        "",
                        "",
                        "",
                        "",
                        "",
                        0,
                        "All Product",
                        0,
                        ""
                    )
                )

                subCatList.addAll(list)
                val subcategoriesAdapter =
                    SubcategoriesAdapter2(this@ProductListActivity, subCatList, subCatId)
                subcategoriesAdapter.setListener(this@ProductListActivity)
                binding.rvSubcategories.adapter = subcategoriesAdapter
                filterSheet = ProductFilterSheet.newInstance(it, "hffhh")
                filterSheet.setListener(this@ProductListActivity)

            }


        }
        getProductListApi()

        sortSheet.setSortListener(this@ProductListActivity)

    }

    private fun getProductListApi() {
        val params = HashMap<Any?, Any?>()
        params[Enums.category.toString()] = catId
        params[Enums.discount_upto.toString()] = disUpto
        params[Enums.max_price.toString()] = maxPrice
        params[Enums.sort_by.toString()] = sortBy
        params[Enums.min_price] = minPrice
        params[Enums.sub_category] = subCatId
        m2ViewModel.getProductList(sharedPreference.accessToken, params)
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
        binding.edtSearch.setOnClickListener {
            startActivity(Intent(this, SearchProductActivity::class.java))
            /* if (sharedPreference.isLogin)
                 startActivity(Intent(this,SearchProductActivity::class.java))
                 else showToastMessage("Please login first")*/
        }
        binding.tvBack.setOnClickListener {
            finish()
        }
    }

    override fun observer() {
        m2ViewModel.progress.observe(this@ProductListActivity) {
            if (it) binding.progressCircular.visibility =
                View.VISIBLE else binding.progressCircular.visibility = View.INVISIBLE
        }
        m2ViewModel.addFavoritesRes.observe(this){
           // Toast.makeText(this,it.message, Toast.LENGTH_SHORT).show()
        }
        m2ViewModel.error.observe(this@ProductListActivity) {
            ErrorUtil.handlerGeneralError(this, it)
        }
        m2ViewModel.productListResponse.observe(this@ProductListActivity) {
            it.response?.let { item ->
                if (item.isEmpty()) {
                    binding.notProduct.visibility = View.VISIBLE
                } else {
                    binding.notProduct.visibility = View.INVISIBLE
                }
                adapter = RecommendationsItemAdapter(
                    this@ProductListActivity,
                    item,
                    Enums.product.toString()
                )
                adapter.setListener(this@ProductListActivity)
                binding.productList.adapter = adapter
                adapter.notifyDataSetChanged()
            } ?: kotlin.run {
                Log.e(TAG, "No Data")
            }
        }

        m2ViewModel.subcategoryResponse.observe(this@ProductListActivity) {
            it?.response?.let {
                val subCatList = ArrayList<SubcategoriesDetails>()
                subCatList.add(
                    0,
                    SubcategoriesDetails(
                        "dev1234413l123",
                        "",
                        "",
                        "",
                        "",
                        "",
                        0,
                        "All Product",
                        0,
                        ""
                    )
                )
                subCatList.addAll(it)
                val subcategoriesAdapter =
                    SubcategoriesAdapter2(this@ProductListActivity, subCatList, subCatId)
                subcategoriesAdapter.setListener(this@ProductListActivity)
                binding.rvSubcategories.adapter = subcategoriesAdapter
                filterSheet = ProductFilterSheet.newInstance(it, "hffhh")
                filterSheet.setListener(this@ProductListActivity)
            }
        }

        m2ViewModel.notifyRes.observe(this) {
            //showToastMessage(it.message ?: "")
        }

        m2ViewModel.categoryListResponse.observe(this) {
            it?.response?.let {
                val subCatList = ArrayList<SubcategoriesDetails>()
                subCatList.add(
                    0,
                    SubcategoriesDetails(
                        "dev1234413l123",
                        "",
                        "",
                        "",
                        "",
                        "",
                        0,
                        "All Product",
                        0,
                        ""
                    )
                )
                subCatList.addAll(it)
                val subcategoriesAdapter =
                    SubcategoriesAdapter2(this@ProductListActivity, subCatList, "dev1234413l123")
                subcategoriesAdapter.setListener(this@ProductListActivity)
                binding.rvSubcategories.adapter = subcategoriesAdapter
                filterSheet = ProductFilterSheet.newInstance(it, "hffhh")
                filterSheet.setListener(this@ProductListActivity)
            }
        }
    }

    override fun onItemClick(subCatId1: String) {
        if (redirected_from == Enums.recommendation.toString()) {
            catId = subCatId1
            this.subCatId = ""
        } else {
            this.subCatId = subCatId1
        }
        if (subCatId1 == "dev1234413l123") {
            catId = ""
            subCatId = ""
            disUpto = 0
            minPrice = 0
            maxPrice = 0
            sortBy = 0
        }
        getProductListApi()
    }

    override fun onItemClick(sort: Int) {
        sortBy = sort
        getProductListApi()
    }

    override fun onClearFilter() {
        catId = ""
        subCatId = ""
        disUpto = 0
        minPrice = 0
        maxPrice = 0
        sortBy = 0
        getProductListApi()
    }

    override fun onApplyFilter(subCatId1: String, minPrice1: Int, maxPrice1: Int, discount: Int) {
        if (redirected_from == Enums.recommendation.toString()) {
            catId = subCatId1
            subCatId = ""
        } else {
            subCatId = subCatId1
        }
        minPrice = minPrice1
        maxPrice = maxPrice1
        disUpto = discount
        getProductListApi()
    }

    override fun onProductItemClick(id: String) {
        startActivity(
            Intent(this@ProductListActivity, ProductDetailsActivity::class.java)
                .putExtra(Enums.id.toString(), id)
        )
    }

    override fun onFavoriteClick(id: String, position: Int) {
        val params = HashMap<Any?, Any?>()
        params[Enums.product_id.toString()] = id
        m2ViewModel.addRemoveFavorite(sharedPreference.accessToken, params)
    }

    override fun onNotifyProduct(id: String) {
        val params = HashMap<Any?, Any?>()
        params[Enums.product_id.toString()] = id
        params[Enums.email.toString()] = sharedPreference.email_id
        params[Enums.device_token.toString()] = sharedPreference.deviceToken
        m2ViewModel.notifyProduct(sharedPreference.accessToken, params)
    }

    override fun showMessage() {
        CommonUtils.removeFragment(supportFragmentManager, TAG)
        messageDialog.show(supportFragmentManager, TAG)
    }

}
