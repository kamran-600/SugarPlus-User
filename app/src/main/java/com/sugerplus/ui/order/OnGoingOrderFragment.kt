package com.sugerplus.ui.order

import android.app.AlertDialog
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.adapter.OnGoingOrderHistoryAdapter
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentOnGoingOrderBinding
import com.sugerplus.response.OrderHistoryData
import com.sugerplus.response.ResponsePayment
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.viewmodel.M2ViewModel

class OnGoingOrderFragment : BaseFragment<FragmentOnGoingOrderBinding>(),
    OnGoingOrderHistoryAdapter.OrderHistoryListener, OrderCancelSheet.CancelOrderListener {
    private val TAG = OnGoingOrderHistoryAdapter::class.java.simpleName

    lateinit var viewModel: M2ViewModel
    val adapter: OnGoingOrderHistoryAdapter by lazy {
        OnGoingOrderHistoryAdapter(requireContext())
    }
    private val cancelSheet: OrderCancelSheet by lazy {
        OrderCancelSheet.newInstance()
    }

    override fun getViewBinding(container: ViewGroup?): FragmentOnGoingOrderBinding {
        return FragmentOnGoingOrderBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        val params = HashMap<Any?, Any?>()
        params[Enums.order_type.toString()] = 0
        params[Enums.skip.toString()] = 1
        params[Enums.limit.toString()] = 10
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

        viewModel.cancelOrderRes.observe(this) {
            Log.e(TAG, "observer: ")
        }

    }

    override fun onCancelClick(orderId: String) {
        CommonUtils.removeFragment(requireActivity().supportFragmentManager, TAG)
        cancelSheet.setId(orderId)
        cancelSheet.setListener(this)
        cancelSheet.show(requireActivity().supportFragmentManager, TAG)
    }

    override fun onDetails(data: OrderHistoryData) {
        val stringData = Gson().toJson(data)
        startActivity(
            Intent(requireContext(), ItemOrderDetailsActivity::class.java)
                .putExtra(Enums.redirected_from.toString(), Enums.ongoing.toString())
                .putExtra(Enums.data.toString(), stringData)

        )
    }

    override fun onDownLoad() {

    }

    override fun onCancelSuccess() {

    }

    private fun showDialog(data: ResponsePayment.Response) {
        val dialog = AlertDialog.Builder(requireContext()).create()
        val v = LayoutInflater.from(requireContext()).inflate(R.layout.cancel_order_item_layout, null)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

      /*  dialog.apply {
            dialog.setView(v)
            setCancelable(false)
            val order = v.findViewById<TextView>(R.id.tvOrderId)
            val date = v.findViewById<TextView>(R.id.tvdeliveryDate)
            val tvamount = v.findViewById<TextView>(R.id.tvAmount)
            val btn = v.findViewById<TextView>(R.id.aa)
            order.text = "# ${data.order_id}"
            getdata(order, tvamount, date)
            btn.setOnClickListener {
                dialog.dismiss()
                startActivity(Intent(this@PaymentActivity, HomeActivity::class.java))
                finishAffinity()
            }
        }.show()*/

    }

}