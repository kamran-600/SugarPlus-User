package com.sugerplus.ui.order

import android.os.Bundle
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityItemOrderDetailsBinding

class ItemOrderDetailsActivity : BaseActivity<ActivityItemOrderDetailsBinding>() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_item_order_details)
    }

    override fun getViewBinding(): ActivityItemOrderDetailsBinding {
        return ActivityItemOrderDetailsBinding.inflate(layoutInflater)
    }

    override fun initViews() {
    }

    override fun initControl() {
    }

    override fun observer() {
    }
}