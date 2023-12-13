package com.sugerplus.ui.product

import android.content.Intent
import android.os.Bundle
import android.text.Html
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.adapter.RecommendationsItemAdapter
import com.sugerplus.adapter.SpecificationAdapter
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentProductDescriptionBinding
import com.sugerplus.ui.other.MessageDialog
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.viewmodel.M2ViewModel


private const val PRODUCT_ID = "product_id"
private const val ARG_PARAM2 = "param2"


class ProductDescriptionFragment : BaseFragment<FragmentProductDescriptionBinding>(),
    RecommendationsItemAdapter.ProductItemClickListener {
    private var product_id: String? = null
    private var param2: String? = null
    lateinit var viewModel: M2ViewModel
    private var token: String = ""
    private val TAG = ProductDescriptionFragment::class.java.simpleName
    private val messageDialog: MessageDialog by lazy {
        MessageDialog.newInstance(
            Enums.recommendation.toString(),
            requireContext().getString(R.string.login_first)
        )
    }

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

    }

    override fun initControl() {
    }

    override fun observer() {
        viewModel.addFavoritesRes.observe(viewLifecycleOwner){
           // Toast.makeText(requireContext(),it.message,Toast.LENGTH_SHORT).show()
        }
        viewModel.productDetailsRes.observe(this@ProductDescriptionFragment) {
            it.response?.let {
                binding.tvDescription.text =
                    Html.fromHtml(it.description, Html.FROM_HTML_MODE_COMPACT)
                if (it.specification.isNullOrEmpty()){
                    binding.noSpe.isVisible=true
                }
                it.specification?.let {
                    val adapter = SpecificationAdapter(requireContext(), it)
                    binding.rvSpecification.adapter = adapter
                    adapter.notifyDataSetChanged()
                }
                binding.noSimi.isVisible = it.similar_product_list.isNullOrEmpty()
                it.similar_product_list?.let {
                    val adapter =
                        RecommendationsItemAdapter(requireContext(), it, Enums.product.toString())
                    adapter.setListener(this)
                    binding.rvSimilar.adapter = adapter
                    adapter.notifyDataSetChanged()
                }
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

    override fun onProductItemClick(id: String) {
        startActivity(
            Intent(requireContext(), ProductDetailsActivity::class.java)
                .putExtra(Enums.id.toString(), id)
        )

    }

    override fun onFavoriteClick(id: String, position: Int) {
        val params = HashMap<Any?, Any?>()
        params[Enums.product_id.toString()] = id
        viewModel.addRemoveFavorite(sharedPreference.accessToken, params)

    }

    override fun onNotifyProduct(id: String) {
        val params = HashMap<Any?, Any?>()
        params[Enums.product_id.toString()] = id
        params[Enums.email.toString()] = sharedPreference.email_id
        params[Enums.device_token.toString()] = sharedPreference.deviceToken
        viewModel.notifyProduct(sharedPreference.accessToken, params)

    }

    override fun showMessage() {
        CommonUtils.removeFragment(requireActivity().supportFragmentManager, TAG)
        messageDialog.show(requireActivity().supportFragmentManager, TAG)
    }

    override fun onResume() {
        super.onResume()
        val parms = HashMap<Any?, Any?>()
        parms[Enums.product_id.toString()] = product_id
        viewModel.getProductDetails(token = sharedPreference.accessToken, parms)
    }
}