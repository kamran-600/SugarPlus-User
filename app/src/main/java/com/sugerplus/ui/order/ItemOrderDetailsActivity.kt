package com.sugerplus.ui.order

import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.WindowInsetsController
import androidx.annotation.RequiresApi
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.adapter.OrderItemAdapter
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityItemOrderDetailsBinding
import com.sugerplus.response.OrderHistoryData
import com.sugerplus.util.Enums

class ItemOrderDetailsActivity : BaseActivity<ActivityItemOrderDetailsBinding>() {
    val TAG = ItemOrderDetailsActivity::class.java.simpleName
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_item_order_details)
    }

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
        val data = intent.getStringExtra(Enums.data.toString()).toString()
        Log.e(TAG, "${data}")
        if (data != "null") {
            val orderHistoryData = Gson().fromJson(data, OrderHistoryData::class.java)
            orderHistoryData.order_details?.let {
                binding.itemDetailRecyclerView.adapter = OrderItemAdapter(this, it)
            }

        }
        if (redierected_from == Enums.past.toString()) {
            binding.tvBack.text = getString(R.string.past_order)
        } else {
            binding.orderTxt.text = getString(R.string.on_going_order)
        }
    }

    override fun initControl() {
        binding.tvBack.setOnClickListener {
            finish()
        }
    }

    override fun observer() {

    }
}