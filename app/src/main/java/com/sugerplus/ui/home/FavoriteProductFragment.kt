package com.sugerplus.ui.home

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.adapter.RecommendationsItemAdapter
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentFavoriteProductBinding
import com.sugerplus.ui.product.ProductDetailsActivity
import com.sugerplus.util.Enums
import com.sugerplus.viewmodel.M2ViewModel

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"


class FavoriteProductFragment :BaseFragment<FragmentFavoriteProductBinding>(),RecommendationsItemAdapter.ProductItemClickListener{
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var viewModel: M2ViewModel
    lateinit var adapter: RecommendationsItemAdapter
    val TAG =FavoriteProductFragment::class.java.simpleName

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun getViewBinding(container: ViewGroup?): FragmentFavoriteProductBinding {
        return FragmentFavoriteProductBinding.inflate(layoutInflater,container,false)
    }

    override fun initViews() {
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        viewModel.favoriteList(sharedPreference.accessToken)

    }

    override fun initControl() {
    }

    override fun observer() {
        viewModel.progress.observe(this){
            if (it) binding.progressBar11.visibility = View.VISIBLE
            else binding.progressBar11.visibility = View.INVISIBLE
        }

        viewModel.error.observe(this){
            Log.e(TAG, "observer: ${it}" )
        }
        viewModel.favoriteListRes.observe(this){
            it.response?.let { item ->
                adapter = RecommendationsItemAdapter(requireContext(), item,Enums.favorites.toString())
                adapter.setListener(this)
                binding.rvFavorite.adapter = adapter
                adapter.notifyDataSetChanged()
            } ?: kotlin.run {
                Log.e(TAG, "No Data")
            }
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
        Log.e(TAG, "onProductItemClick: $id", )
        startActivity(
            Intent(requireContext(), ProductDetailsActivity::class.java)
                .putExtra(Enums.id.toString(), id)
        )

    }

    override fun onFavoriteClick(id: String) {
        val params = HashMap<Any?,Any?>()
        params[Enums.product_id.toString()]=id
        viewModel.addRemoveFavorite(sharedPreference.accessToken,params)
    }


}