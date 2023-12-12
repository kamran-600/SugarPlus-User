package com.sugerplus.ui.order

import android.os.Build
import android.view.WindowInsetsController
import androidx.annotation.RequiresApi
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.adapter.OrderItemAdapter
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityItemOrderDetailsBinding
import com.sugerplus.databinding.RatingDialogBinding
import com.sugerplus.response.OrderHistoryData
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums

class ItemOrderDetailsActivity : BaseActivity<ActivityItemOrderDetailsBinding>(),
    OrderItemAdapter.OrderItemListener {
    val TAG = ItemOrderDetailsActivity::class.java.simpleName
    lateinit var dialog: ReteOrderDialog
    override fun getViewBinding(): ActivityItemOrderDetailsBinding {
        return ActivityItemOrderDetailsBinding.inflate(layoutInflater)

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
        } else {
            binding.orderTxt.text = getString(R.string.on_going_order)
        }
        val data = intent.getStringExtra(Enums.data.toString()).toString()

        if (data != "null") {
            val orderHistoryData = Gson().fromJson(data, OrderHistoryData::class.java)
            binding.orderId.text = orderHistoryData.order_id.toString()
            binding.totalAmount.text = "$" + orderHistoryData.total_amount.toString()
            binding.paymentMethod.text = orderHistoryData.payment_method.toString()
            orderHistoryData.order_details?.let {
                val adapter = OrderItemAdapter(this, it, this, redierected_from)
                binding.itemDetailRecyclerView.adapter = adapter
                adapter.notifyItemRangeChanged(0, it.size)
            }
        }
    }


    override fun initControl() {
        binding.tvBack.setOnClickListener {
            finish()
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


}