package com.sugerplus.ui.order

import android.content.Intent
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.adapter.OnGoingOrderHistoryAdapter
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentOnGoingOrderBinding
import com.sugerplus.response.OrderHistoryData
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.viewmodel.M2ViewModel

class OnGoingOrderFragment : BaseFragment<FragmentOnGoingOrderBinding>(),
    OnGoingOrderHistoryAdapter.OrderHistoryListener {

    lateinit var viewModel: M2ViewModel
    val adapter: OnGoingOrderHistoryAdapter by lazy {
        OnGoingOrderHistoryAdapter(requireContext())
    }

    override fun getViewBinding(container: ViewGroup?): FragmentOnGoingOrderBinding {
        return FragmentOnGoingOrderBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        val params = HashMap<Any?, Any?>()
        params[Enums.order_type.toString()] = 0
        params[Enums.skip.toString()] = 1
        params[Enums.limit.toString()] = 20
        viewModel.orderHistory(sharedPreference.accessToken, params)
    }

    override fun initControl() {

    }

    override fun observer() {
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(requireContext(), it)
        }

        viewModel.progress.observe(this) {
            binding.progressBar123.isVisible = it
        }

        viewModel.orderHistoryRes.observe(this) {
            it.response?.let { dataList ->
                binding.onGoingOrderRecyclerView.adapter = adapter
                adapter.setData(dataList)
                adapter.setListener(this)
            }
        }
    }

    override fun onCancelClick(orderId: String) {

    }

    override fun onDetails(data:OrderHistoryData) {
        startActivity(Intent(requireContext(), ItemOrderDetailsActivity::class.java)
            .putExtra(Enums.redirected_from.toString(), Enums.ongoing)
        )
    }

    override fun onDownLoad() {
    }
}