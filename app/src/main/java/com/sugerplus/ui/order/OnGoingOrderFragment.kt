package com.sugerplus.ui.order

import android.app.AlertDialog
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.dietstationrestaurant.Localization.LocaleHelper
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.adapter.OnGoingOrderHistoryAdapter
import com.sugerplus.adapter.OrderTrackAdapter
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentOnGoingOrderBinding
import com.sugerplus.databinding.FragmentTrackOrderBinding
import com.sugerplus.response.OrderHistoryData
import com.sugerplus.response.shipmentOrderTrackResponse
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.viewmodel.M2ViewModel
import kotlin.math.log

class OnGoingOrderFragment : BaseFragment<FragmentOnGoingOrderBinding>(),
    OnGoingOrderHistoryAdapter.OrderHistoryListener, OrderCancelSheet.CancelOrderListener {
    private val TAG = OnGoingOrderHistoryAdapter::class.java.simpleName
    var OrderId:String?=""
    private val dialog: AlertDialog by lazy { AlertDialog.Builder(requireContext()).create() }
    lateinit var listTrackOrder : shipmentOrderTrackResponse.Response
    lateinit var viewModel: M2ViewModel
    /*val adapter: OnGoingOrderHistoryAdapter by lazy {
        OnGoingOrderHistoryAdapter(requireContext())
    }*/
    private val cancelSheet: OrderCancelSheet by lazy {
        OrderCancelSheet.newInstance()
    }
    override fun getViewBinding(container: ViewGroup?): FragmentOnGoingOrderBinding {
        return FragmentOnGoingOrderBinding.inflate(layoutInflater, container, false)
    }
    override fun initViews() {
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
    }

    override fun initControl() {
        binding.root.setOnClickListener {
            dialog.dismiss()
        }

    }


    private fun apiCall() {
        binding.onGoingOrderRecyclerView.visibility = View.GONE
        val params = HashMap<Any?, Any?>()
        params[Enums.order_type.toString()] = 0
        params[Enums.limit.toString()] = 20
        viewModel.orderHistory(sharedPreference.accessToken,sharedPreference.language, params)
    }

    override fun observer() {
        viewModel.shipmentOrderTrackResponse.observe(this) {
            if (it.response!= null){
                listTrackOrder  = it.response
                DialogtrackOrder()
            }

        }
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(requireContext(), it)
        }
        viewModel.progress.observe(this) {
            binding.progressBar123.isVisible = it
        }
        viewModel.orderHistoryRes.observe(this) {
            binding.onGoingOrderRecyclerView.visibility = View.VISIBLE
            it.response?.let { dataList ->
                val adapter = OnGoingOrderHistoryAdapter(requireContext(), dataList)
                binding.onGoingOrderRecyclerView.adapter = adapter
                // adapter.setData(dataList)
                adapter.setListener(this)
            }
        }
        viewModel.cancelOrderRes.observe(this) {
            Log.e(TAG, "observer: ")
        }
    }
    var dialogBottom:BottomSheetDialog?=null
    lateinit var bindingbottom: FragmentTrackOrderBinding

    private fun DialogtrackOrder() {
        bindingbottom = FragmentTrackOrderBinding.inflate(layoutInflater)
        dialogBottom = BottomSheetDialog(requireContext())
        dialogBottom?.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialogBottom?.setCancelable(false)
        dialogBottom?.setContentView(bindingbottom.root)
        bindingbottom.tvTrackHere.apply {
            isVisible = listTrackOrder.trackingURL != null
            text = context.getString(R.string.track_here)+ listTrackOrder.trackingURL
        }
        bindingbottom.rvTrackOrder.adapter = OrderTrackAdapter(null, listTrackOrder)
        bindingbottom.tvBackTrack.setOnClickListener {
            dialogBottom?.dismiss()
        }
        dialogBottom?.show()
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
                .putExtra(Enums.data.toString(), stringData))
    }

    override fun onDownLoad() {

    }

    override fun trackOrder(orderId: String) {
        viewModel.shipmentOrderTrack(access_token = sharedPreference.accessToken, _id = orderId)
    }

    override fun onCancelSuccess() {
        showDialog()
        binding.onGoingOrderRecyclerView.visibility = View.GONE
        apiCall()
    }

    private fun showDialog() {
        val v = LayoutInflater.from(requireContext()).inflate(R.layout.cancel_successfully_dialog, null)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.apply {
            dialog.setView(v)
            setCancelable(true)
        }.show()
    }

    override fun onResume() {
        super.onResume()
        apiCall()
        LocaleHelper.setLocale(requireContext(), sharedPreference.language)

    }
}