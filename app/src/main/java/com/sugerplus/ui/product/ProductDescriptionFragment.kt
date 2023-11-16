package com.sugerplus.ui.product

import android.os.Bundle
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentProductDescriptionBinding
import com.sugerplus.util.Enums
import com.sugerplus.viewmodel.M2ViewModel


private const val PRODUCT_ID = "product_id"
private const val ARG_PARAM2 = "param2"


class ProductDescriptionFragment : BaseFragment<FragmentProductDescriptionBinding>() {
    private var product_id: String? = null
    private var param2: String? = null
    lateinit var viewModel: M2ViewModel
    var token:String=""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            product_id = it.getString(PRODUCT_ID)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun getViewBinding(container: ViewGroup?): FragmentProductDescriptionBinding {
        return FragmentProductDescriptionBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
        token = sharedPreference.accessToken
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        val parms = HashMap<Any?, Any?>()
        parms[Enums.product_id.toString()] = product_id
        viewModel.getProductDetails(token =token, parms)
    }

    override fun initControl() {
    }

    override fun observer() {
        viewModel.productDetailsRes.observe(this@ProductDescriptionFragment){
           it.response?.let {
               binding.tvDescription.text =it.description
               binding.tvColorFamily.text = it.varient?.first()?.shade


           }
        }
    }


    companion object {
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(product_id: String, param2: String) =
            ProductDescriptionFragment().apply {
                arguments = Bundle().apply {
                    putString(PRODUCT_ID, product_id)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}