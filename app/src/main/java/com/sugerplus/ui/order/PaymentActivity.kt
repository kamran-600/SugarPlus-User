package com.sugerplus.ui.order

import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityPaymentBinding

class PaymentActivity : BaseActivity<ActivityPaymentBinding>() {

    override fun getViewBinding(): ActivityPaymentBinding {
        return ActivityPaymentBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        binding.included55.btnAction.text = getString(R.string.pay_now)
    }

    override fun initControl() {
    }

    override fun observer() {
    }
}