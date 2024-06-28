package com.sugerplus.ui.home

import android.content.Intent
import android.util.Log
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.adapter.CategoriesAdapter
import com.sugerplus.adapter.SubSubCategoriesAdapter
import com.sugerplus.adapter.SubcategoriesAdapter
import com.sugerplus.adapter.selectCat
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentCategoriesBinding
import com.sugerplus.request.subSubCategoryRequest
import com.sugerplus.response.SubcategoriesDetails
import com.sugerplus.ui.product.ProductListActivity
import com.sugerplus.ui.product.SearchProductActivity
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.viewmodel.M2ViewModel


class CategoriesFragment : BaseFragment<FragmentCategoriesBinding>(),
    SubcategoriesAdapter.SubcategoriesListener {
    lateinit var m2ViewModel: M2ViewModel
    var catId = ""
    var testcatId = ""
    var subCategoryId:String?=""
    val subCatList = ArrayList<SubcategoriesDetails>()
    val TAG = CategoriesFragment::class.java.simpleName
    var token:String=""
    var categoryPosition:Int=0
    var subCatId:String?=""

    override fun getViewBinding(container: ViewGroup?): FragmentCategoriesBinding {
        return FragmentCategoriesBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
        if (sharedPreference.language=="ar"){
            binding.ivNextCategory.setImageDrawable(resources.getDrawable(
                R.drawable.back))
        }
        token = sharedPreference.accessToken
        m2ViewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        m2ViewModel.category_list(token, language = sharedPreference.language)
    }

    override fun initControl() {
        binding.ivNextCategory.setOnClickListener {
            binding.rvCategories.smoothScrollToPosition(categoryPosition + 10);
        }
        binding.searchBox.setOnClickListener {
            startActivity(Intent(requireContext(),SearchProductActivity::class.java))
       /* if (sharedPreference.isLogin)
            startActivity(Intent(requireContext(),SearchProductActivity::class.java))
            else requireContext().showToastMessage("Please login first")*/
        }
    }
    override fun onResume() {
        super.onResume()
        /*if (!(activity as HomeActivity).catId.isNullOrEmpty()) {
            testcatId =  (activity as HomeActivity).catId
        } */
    }
    override fun observer() {
        m2ViewModel.subsubCategoryresponse.observe(viewLifecycleOwner){
            binding.rvSubSubCategory.adapter=SubSubCategoriesAdapter(requireContext(),it.response,object :SubSubCategoriesAdapter.subsubCategory{
                override fun subsubCategoryItem(id: String) {
                     startActivity(
             Intent(requireContext(), ProductListActivity::class.java)
                 .putExtra(Enums.sub_sub_category.toString(), id)
                 .putExtra(Enums.category.toString(), catId)
                 .putExtra(Enums.sub_category.toString(), subCatId))
                } })
        }
        m2ViewModel.progress.observe(viewLifecycleOwner) {
            if (it) binding.progressBar.visibility =
                View.VISIBLE else binding.progressBar.visibility = View.INVISIBLE
        }
        m2ViewModel.error.observe(viewLifecycleOwner) {
            if (it.message?.trim()=="HTTP 405 Method Not Allowed"){
                CommonUtils.logoutUser(requireContext())
            }
        }
        m2ViewModel.categoryListResponse.observe(viewLifecycleOwner) {
            if ((activity as HomeActivity).catId.isNullOrEmpty()) {
                catId = it.response?.get(0)?._id.toString()
                m2ViewModel.sub_category_list(token,sharedPreference.language,catId)
            } else {
                it.response?.find { it._id == (activity as HomeActivity).catId }?.isSelected = true
                if (it.response?.map { it._id }?.contains((activity as HomeActivity).catId) == true) {
                    m2ViewModel.sub_category_list(token,sharedPreference.language, (activity as HomeActivity).catId)
                }
                else{
                    m2ViewModel.sub_category_list(token,sharedPreference.language, it.response?.get(0)?._id.toString())
                }
            }
            binding.ivNextCategory.visibility=View.VISIBLE
            binding.rvCategories.smoothScrollToPosition((activity as HomeActivity).position)
            binding.rvCategories.adapter = CategoriesAdapter(
                requireContext(),
                it.response ?: arrayListOf(),
                object : selectCat {
                    override fun onSelectCat(id: String, position: Int) {
                        categoryPosition=position
                        m2ViewModel.sub_category_list(token,sharedPreference.language,id)
                        catId = id
                        subCatList.clear()
                    }
                },(activity as HomeActivity).position)
        }
        m2ViewModel.subcategoryResponse.observe(viewLifecycleOwner) {
            if (it.response?.size==0){
                binding.rvSubcategories.visibility=View.GONE
                binding.rvSubSubCategory.visibility=View.GONE
            }else{
                binding.rvSubcategories.visibility=View.VISIBLE
                binding.rvSubSubCategory.visibility=View.VISIBLE
            }
            if (it.response?.size!=0){
                subCatId= it.response?.get(0)?._id
            it.response?.let { subCateList ->
                m2ViewModel.subsubCategoryAPi(
                    access_token = SharedPreferenceUtil.getInstance(requireContext()).accessToken,
                    SharedPreferenceUtil.getInstance(requireContext()).language,
                    request = subSubCategoryRequest(
                        category_id = catId,
                        sub_category_id = it.response[0]._id
                    )
                )
                //    val adapter = SubcategoriesAdapter(requireContext(), subCateList)
                subCatList.addAll(subCateList)
                binding.rvSubcategories.adapter = SubcategoriesAdapter(
                    requireContext(),
                    it.response,
                    object : SubcategoriesAdapter.SubcategoriesListener {
                        override fun onItemClick(position: Int, subcategoryId: String) {
                             subCatId = subcategoryId
                            m2ViewModel.subsubCategoryAPi(
                                access_token = SharedPreferenceUtil.getInstance(requireContext()).accessToken,
                                SharedPreferenceUtil.getInstance(requireContext()).language,
                                request = subSubCategoryRequest(
                                    category_id = catId,
                                    sub_category_id = subcategoryId
                                )
                            )
                        }
                    })
                //  adapter.setListener(this@CategoriesFragment)

            }
                }
        }
    }
    override fun onItemClick(position: Int, subcategoryId: String) {
        val subCatId = subCatList[position]._id
        subCategoryId=subcategoryId
       /* startActivity(
            Intent(requireContext(), ProductListActivity::class.java)
                .putExtra(Enums.category.toString(), catId)
                .putExtra(Enums.sub_category.toString(), subCatId)
                .putExtra(Enums.sub_category_list.toString(), subCatList)
                .putExtra(Enums.redirected_from.toString(), Enums.category.toString())
        )*/
    }
    override fun onPause() {
        super.onPause()
        /*m2ViewModel.disposable?.let {
            if (it.isDisposed) it.dispose()
        }*/
    }

}