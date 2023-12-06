package com.sugerplus.ui.home

import android.content.Intent
import android.util.Log
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.adapter.CategoriesAdapter
import com.sugerplus.adapter.SubcategoriesAdapter
import com.sugerplus.adapter.selectCat
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentCategoriesBinding
import com.sugerplus.response.SubcategoriesDetails
import com.sugerplus.ui.product.ProductListActivity
import com.sugerplus.ui.product.SearchProductActivity
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.viewmodel.M2ViewModel


class CategoriesFragment : BaseFragment<FragmentCategoriesBinding>(),
    SubcategoriesAdapter.SubcategoriesListener {
    lateinit var m2ViewModel: M2ViewModel
    var catId = ""
    val subCatList = ArrayList<SubcategoriesDetails>()
    val TAG = CategoriesFragment::class.java.simpleName
    var token:String=""

    override fun getViewBinding(container: ViewGroup?): FragmentCategoriesBinding {
        return FragmentCategoriesBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
        token = sharedPreference.accessToken
        m2ViewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        m2ViewModel.category_list(token)

    }

    override fun initControl() {
        binding.searchBox.setOnClickListener {
            startActivity(Intent(requireContext(),SearchProductActivity::class.java))
       /* if (sharedPreference.isLogin)
            startActivity(Intent(requireContext(),SearchProductActivity::class.java))
            else requireContext().showToastMessage("Please login first")*/
        }

    }


    override fun onResume() {
        super.onResume()
        if (!(activity as HomeActivity).catId.isNullOrEmpty()) {

        }
    }


    override fun observer() {
        m2ViewModel.progress.observe(viewLifecycleOwner) {
            if (it) binding.progressBar.visibility =
                View.VISIBLE else binding.progressBar.visibility = View.INVISIBLE
        }
        m2ViewModel.error.observe(viewLifecycleOwner) {
            if (it.message?.trim()=="HTTP 405 Method Not Allowed"){
                CommonUtils.logoutUser(requireContext())
            }
            Log.e(TAG, "observer: $it")
        }
        m2ViewModel.categoryListResponse.observe(viewLifecycleOwner)
        {


            if ((activity as HomeActivity).catId.isNullOrEmpty()) {
                catId = it.response?.get(0)?._id.toString()
                m2ViewModel.sub_category_list(token,catId)

            } else {
                it.response?.find { it._id == (activity as HomeActivity).catId }?.isSelected = true
                if (it.response?.map { it._id }?.contains((activity as HomeActivity).catId) == true) {
                    m2ViewModel.sub_category_list(token, (activity as HomeActivity).catId)
                }
                else{
                    m2ViewModel.sub_category_list(token, it.response?.get(0)?._id.toString())
                }

            }
            binding.rvCategories.adapter = CategoriesAdapter(
                requireContext(),
                it.response ?: arrayListOf(),
                object : selectCat {
                    override fun onSelectCat(id: String) {
                        m2ViewModel.sub_category_list(token,id)
                        catId = id
                        subCatList.clear()
                    }

                })
        }
        m2ViewModel.subcategoryResponse.observe(viewLifecycleOwner) {
            it.response?.let { subCateList ->
                val adapter = SubcategoriesAdapter(requireContext(), subCateList)
                subCatList.addAll(subCateList)
                binding.rvSubcategories.adapter = adapter
                adapter.setListener(this@CategoriesFragment)
            }

        }

    }

    override fun onItemClick(position: Int) {
        val subCatId = subCatList[position]._id
        startActivity(
            Intent(requireContext(), ProductListActivity::class.java)
                .putExtra(Enums.category.toString(), catId)
                .putExtra(Enums.sub_category.toString(), subCatId)
                .putExtra(Enums.sub_category_list.toString(), subCatList)
                .putExtra(Enums.redirected_from.toString(), Enums.category.toString())
        )


    }


    override fun onPause() {
        super.onPause()
        /*m2ViewModel.disposable?.let {
            if (it.isDisposed) it.dispose()
        }*/
    }



}