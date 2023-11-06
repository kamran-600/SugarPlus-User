package com.sugerplus.ui.home

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.adapter.CategoriesAdapter
import com.sugerplus.adapter.LatestItemAdapter
import com.sugerplus.adapter.SubcategoriesAdapter
import com.sugerplus.adapter.selectCat
import com.sugerplus.databinding.FragmentCategoriesBinding
import com.sugerplus.databinding.FragmentHomeBinding
import com.sugerplus.request.SubcategoryRequest
import com.sugerplus.viewmodel.M2ViewModel


class CategoriesFragment : Fragment(), View.OnClickListener {
    lateinit var binding: FragmentCategoriesBinding
    lateinit var m2ViewModel: M2ViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentCategoriesBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initview()
        initcontrol()
        observer()
    }

    private fun initview() {
        m2ViewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        m2ViewModel.category_list()



    }

    override fun onResume() {
        super.onResume()
        if (!(activity as HomeActivity).catId.isNullOrEmpty()) {
        }
    }

    private fun initcontrol() {

    }

    private fun observer() {
        m2ViewModel.categoryListResponse.observe(viewLifecycleOwner)
        {


            if ((activity as HomeActivity).catId.isNullOrEmpty()) {
                m2ViewModel.sub_category_list(model = SubcategoryRequest(category_id = it.response[0]._id))
            } else {
                it.response.find { it._id == (activity as HomeActivity).catId }?.selected = true
                m2ViewModel.sub_category_list(model = SubcategoryRequest(category_id = (activity as HomeActivity).catId))

            }
            binding.rvCategories.adapter = CategoriesAdapter(
                requireContext(),
                it.response ?: arrayListOf(),
                object : selectCat {
                    override fun onSelectCat(id: String) {
                        m2ViewModel.sub_category_list(model = SubcategoryRequest(category_id = id))
                    }

                })
        }
        m2ViewModel.subcategoryResponse.observe(viewLifecycleOwner)
        {
            binding.rvSubcategories.adapter =
                SubcategoriesAdapter(requireContext(), it.response ?: arrayListOf())
        }

    }

    override fun onClick(v: View?) {

    }


}