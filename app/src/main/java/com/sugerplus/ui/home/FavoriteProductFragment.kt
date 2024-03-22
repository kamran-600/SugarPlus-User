package com.sugerplus.ui.home
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.adapter.RecommendationsItemAdapter
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentFavoriteProductBinding
import com.sugerplus.response.ProductDetails
import com.sugerplus.ui.other.MessageDialog
import com.sugerplus.ui.product.ProductDetailsActivity
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class FavoriteProductFragment : BaseFragment<FragmentFavoriteProductBinding>(),
    RecommendationsItemAdapter.ProductItemClickListener {
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var viewModel: M2ViewModel
    lateinit var list: ArrayList<ProductDetails>
    lateinit var adapter: RecommendationsItemAdapter
    private val messageDialog: MessageDialog by lazy {
        MessageDialog.newInstance(
            Enums.recommendation.toString(),
            requireContext().getString(R.string.login_first))
    }
    val TAG = FavoriteProductFragment::class.java.simpleName
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }
    override fun getViewBinding(container: ViewGroup?): FragmentFavoriteProductBinding {
        return FragmentFavoriteProductBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        if (sharedPreference.isLogin)
            viewModel.favoriteList(sharedPreference.accessToken,sharedPreference.language)
        else {
            CommonUtils.removeFragment(requireActivity().supportFragmentManager, TAG)
            messageDialog.show(requireActivity().supportFragmentManager, TAG)
        }
    }
    override fun initControl() {
        binding.root.setOnClickListener {
            messageDialog.dismiss()
        }
    }
    override fun observer() {
        viewModel.progress.observe(this) {
            if (it) binding.progressBar11.visibility = View.VISIBLE
            else binding.progressBar11.visibility = View.INVISIBLE
        }
        viewModel.addFavoritesRes.observe(this) {
           // Toast.makeText(requireContext(), it.message.toString(), Toast.LENGTH_SHORT).show()
        }

        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(requireContext(), it)
        }
        viewModel.favoriteListRes.observe(this) {
            it.response?.let { item ->
                list = item
                adapter =
                    RecommendationsItemAdapter(requireContext(), item, Enums.favorites.toString())
                adapter.setListener(this)
                binding.rvFavorite.adapter = adapter
                adapter.notifyDataSetChanged()
            } ?: kotlin.run {
                Log.e(TAG, "No Data")
            }
        }

        viewModel.notifyRes.observe(this) {
          //  requireContext().showToastMessage(it.message ?: "")
        }
    }
    companion object {
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            FavoriteProductFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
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
        viewModel.addRemoveFavorite(sharedPreference.accessToken,sharedPreference.language, params)
        if (this::list.isInitialized) {
            list.removeAt(position)
            adapter.notifyDataSetChanged()
        }

    }

    override fun onNotifyProduct(id: String) {
        val params = HashMap<Any?, Any?>()
        params[Enums.product_id.toString()] = id
        params[Enums.email.toString()] = sharedPreference.email_id
        params[Enums.device_token.toString()] = sharedPreference.deviceToken
        viewModel.notifyProduct(sharedPreference.accessToken,sharedPreference.language, params)

    }

    override fun showMessage() {
        CommonUtils.removeFragment(requireActivity().supportFragmentManager, TAG)
        messageDialog.show(requireActivity().supportFragmentManager, TAG)
    }


}