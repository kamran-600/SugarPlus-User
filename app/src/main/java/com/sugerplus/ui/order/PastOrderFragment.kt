package com.sugerplus.ui.order

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.dietstationrestaurant.Localization.LocaleHelper
import com.google.gson.Gson
import com.sugerplus.adapter.OrderPastHistoryAdapter
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentPastOrderBinding
import com.sugerplus.response.OrderHistoryData
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.DownloadFile
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.viewmodel.M2ViewModel

class PastOrderFragment : BaseFragment<FragmentPastOrderBinding>(),
    OrderPastHistoryAdapter.PastListener {
    lateinit var viewModel: M2ViewModel
    var orderId2 = ""
    val adapter: OrderPastHistoryAdapter by lazy {
        OrderPastHistoryAdapter(requireContext())
    }

    override fun getViewBinding(container: ViewGroup?): FragmentPastOrderBinding {
        return FragmentPastOrderBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
    }

    override fun initControl() {

    }

    private fun callApi() {
        binding.pastOrderRecyclerView.visibility = View.GONE
        val params = HashMap<Any?, Any?>()
        params[Enums.order_type.toString()] = 1
        params[Enums.limit.toString()] = 20
        viewModel.orderHistory(sharedPreference.accessToken,sharedPreference.language, params)

    }

    override fun observer() {
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(requireContext(), it)
        }

        viewModel.progress.observe(this) {
            binding.progressBar123.isVisible = it
        }

        viewModel.orderHistoryRes.observe(this) {
            binding.pastOrderRecyclerView.visibility = View.VISIBLE
            it.response?.let { dataList ->
                binding.pastOrderRecyclerView.adapter = adapter
                adapter.setData(dataList)
                adapter.setListener(this)
            }
        }

        viewModel.invoiceRes.observe(this) {
            it.response?.invoice_url?.let {
                val url: String = "http://3.29.249.35:3000${it}"
                CommonUtils.pdfDownload(url, requireActivity())
                //  DownloadFile().execute(url, it)
            }
        }
    }

    override fun onItemClick(data: OrderHistoryData) {
        val order = Gson().toJson(data)
        startActivity(
            Intent(requireContext(), ItemOrderDetailsActivity::class.java)
                .putExtra(Enums.redirected_from.toString(), Enums.past.toString())
                .putExtra(Enums.data.toString(), order)
        )
    }

    override fun onDownloadInvoice(orderId: String) {
        orderId2 = orderId
        val params = HashMap<Any?, Any?>()
        params[Enums.order_id.toString()] = orderId
        viewModel.generateInvoice(sharedPreference.accessToken,sharedPreference.language, params)

    }
    companion object {
        fun newInstance() = PastOrderFragment().apply {
            arguments = Bundle().apply {
                putString("data", "data")
            }
        }
    }
    override fun onResume() {
        super.onResume()
        callApi()
        LocaleHelper.setLocale(requireContext(), sharedPreference.language)
    }

}


