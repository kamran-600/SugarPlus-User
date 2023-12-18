package com.sugerplus.ui.other

import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityFaqsBinding

class FaqsActivity : BaseActivity<ActivityFaqsBinding>() {

    override fun getViewBinding(): ActivityFaqsBinding {
        return ActivityFaqsBinding.inflate(layoutInflater)
    }

    override fun initViews() {

    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }
    }

    override fun observer() {

    }
}