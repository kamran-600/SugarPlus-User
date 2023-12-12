package com.sugerplus.ui.order

import android.app.AlertDialog
import android.os.Build
import android.view.LayoutInflater
import android.view.View
import android.view.WindowInsetsController
import androidx.annotation.RequiresApi
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.adapter.OrderItemAdapter
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityItemOrderDetailsBinding
import com.sugerplus.response.OrderHistoryData
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums

class ItemOrderDetailsActivity : BaseActivity<ActivityItemOrderDetailsBinding>(),
    OrderItemAdapter.OrderItemListener, OrderCancelSheet.CancelOrderListener {
    val TAG = ItemOrderDetailsActivity::class.java.simpleName
    lateinit var dialog: ReteOrderDialog
    lateinit var orderId: String
    private val dialogSuccess: AlertDialog by lazy { AlertDialog.Builder(this).create() }
    override fun getViewBinding(): ActivityItemOrderDetailsBinding {
        return ActivityItemOrderDetailsBinding.inflate(layoutInflater)
    }

    private val cancelSheet: OrderCancelSheet by lazy {
        OrderCancelSheet.newInstance()
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun initViews() {
        window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
        )
        val redierected_from = intent.getStringExtra(Enums.redirected_from.toString()).toString()
        if (redierected_from == Enums.past.toString()) {
            binding.orderTxt.text = getString(R.string.past_order)
            binding.downloadCancel.visibility = View.GONE
        } else {
            binding.orderTxt.text = getString(R.string.on_going_order)
            binding.downloadBtn.visibility = View.GONE
        }
        val data = intent.getStringExtra(Enums.data.toString()).toString()

        if (data != "null") {
            val orderHistoryData = Gson().fromJson(data, OrderHistoryData::class.java)
            orderId = orderHistoryData._id ?: ""
            binding.orderId.text = orderHistoryData.order_id.toString()
            binding.totalAmount.text = "$" + orderHistoryData.total_amount.toString()
            binding.paymentMethod.text = orderHistoryData.payment_method.toString()
            orderHistoryData.order_details?.let {
                val adapter = OrderItemAdapter(this, it, this, redierected_from)
                binding.itemDetailRecyclerView.adapter = adapter
                adapter.notifyItemRangeChanged(0, it.size)
            }

            orderHistoryData.wish_quote?.let {
                binding.from.text = it.from
                binding.to.text = it.to
                binding.message.text = it.message
            } ?: kotlin.run {
            }
        }
    }


    override fun initControl() {
        binding.tvBack.setOnClickListener {
            finish()
        }

        binding.downloadCancel.setOnClickListener {
            CommonUtils.removeFragment(supportFragmentManager, TAG)
            cancelSheet.setId(orderId)
            cancelSheet.setListener(this)
            cancelSheet.show(supportFragmentManager, TAG)
        }
    }

    override fun observer() {

    }

    override fun rateOrderClick(id: String) {
        dialog = ReteOrderDialog.newInstance(id)
        dialog.setId(id)
        CommonUtils.removeFragment(supportFragmentManager, TAG)
        dialog.show(supportFragmentManager, TAG)

    }

    override fun onCancelSuccess() {
        showDialog()
    }

    private fun showDialog() {
        val v =
            LayoutInflater.from(this).inflate(R.layout.cancel_successfully_dialog, null)
        dialogSuccess.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialogSuccess.apply {
            dialogSuccess.setView(v)
            setCancelable(true)
        }.show()
    }


}