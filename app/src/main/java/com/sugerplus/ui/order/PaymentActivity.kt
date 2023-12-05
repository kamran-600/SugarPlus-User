package com.sugerplus.ui.order

import android.content.Intent
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.adapter.CardAdapter
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityPaymentBinding
import com.sugerplus.model.PlaceOrderModel
import com.sugerplus.response.PlaceOrderRes
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.util.Enums
import com.sugerplus.util.showToastMessage

class PaymentActivity : BaseActivity<ActivityPaymentBinding>() {

    override fun getViewBinding(): ActivityPaymentBinding {
        return ActivityPaymentBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        binding.included55.btnAction.text = getString(R.string.pay_now)
        binding.rvCard.adapter = CardAdapter(this, arrayListOf("Rama", "Syam"))


        binding.included55.btnAction.setOnClickListener {
            showToastMessage("Payment Success")
            startActivity(Intent(this, HomeActivity::class.java))
            finishAffinity()
        }

        val data = intent.getStringExtra(Enums.place_order.toString()).toString()
        if (data.isNotEmpty() && data != "null") {
            val place = Gson().fromJson(data, PlaceOrderModel::class.java)
            binding.totalMrp.text = place.total_mrp.toString()
            binding.tvDiscount.text = place.discount_on_mrp.toString()
            binding.tvCouponDiscount1.text = place.coupon_discount.toString()
            binding.tvSelingPrice.text = place.total_amount.toString()
            binding.totalFinally.text = place.total_amount.toString()
        }
    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }
    }

    override fun observer() {

    }
}