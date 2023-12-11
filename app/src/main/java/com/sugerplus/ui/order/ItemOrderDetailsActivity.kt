package com.sugerplus.ui.order

import android.os.Bundle
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityItemOrderDetailsBinding
import com.sugerplus.util.Enums

class ItemOrderDetailsActivity : BaseActivity<ActivityItemOrderDetailsBinding>() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_item_order_details)
    }

    override fun getViewBinding(): ActivityItemOrderDetailsBinding {
        return ActivityItemOrderDetailsBinding.inflate(layoutInflater)

    }

    override fun initViews() {
        val redierected_from = intent.getStringExtra(Enums.redirected_from.toString()).toString()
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