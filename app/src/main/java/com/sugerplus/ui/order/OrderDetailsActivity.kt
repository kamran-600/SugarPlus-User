package com.sugerplus.ui.order

import android.content.Intent
import android.os.Build
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.adapter.ProductOrderAdapter
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityOrderDetailsBinding
import com.sugerplus.model.PlaceOrderModel
import com.sugerplus.ui.address.AddressActivity
import com.sugerplus.ui.address.AddressListActivity
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.moveActivity
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel

class OrderDetailsActivity : BaseActivity<ActivityOrderDetailsBinding>() {
    lateinit var viewModel: M2ViewModel
    lateinit var cartAdapter: ProductOrderAdapter
    private var redirected_from = ""
    private var data = ""
    private var type = ""
    private var buttonClickAble = false

    override fun getViewBinding(): ActivityOrderDetailsBinding {
        return ActivityOrderDetailsBinding.inflate(layoutInflater)
    }

    @RequiresApi(Build.VERSION_CODES.R)
    override fun initViews() {
        if (sharedPreference.language == "ar") {
            binding.tvBack.setCompoundDrawablesWithIntrinsicBounds(
                null, null, resources.getDrawable(
                    R.drawable.pink_arrow
                ), null
            )

        }
        CommonUtils.changeStatusBar(this@OrderDetailsActivity)
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        binding.includedrrr.btnAction.text = getString(R.string.t_continue)
        redirected_from = intent.getStringExtra(Enums.redirected_from.toString()).toString()
        data = intent.getStringExtra(Enums.place_order.toString()).toString()
        cartAdapter = ProductOrderAdapter(this)
        if (redirected_from == Enums.buy_now.toString()) {
            type = "buyNow"
        } else {
            type = "add"
        }
    }

    override fun onResume() {
        super.onResume()
        CommonUtils.commonActionButton(binding.includedrrr, false)
        if (type == "buyNow") {
            if (!data.isNullOrEmpty() && data != "null") {
                val placeOrderModel = Gson().fromJson(data, PlaceOrderModel::class.java)
                val params = HashMap<Any?, Any?>()
                params[Enums.product_id.toString()] = placeOrderModel.product_id
                params[Enums.size.toString()] = placeOrderModel.size
                params[Enums.varient_id.toString()] = placeOrderModel.varient_id
                params[Enums.quantity.toString()] = placeOrderModel.quantity
                /*  params[Enums.device_token.toString()] = sharedPreference.deviceToken*/
                viewModel.getBuyNow(sharedPreference.accessToken,sharedPreference.language, params)
            }

        } else {
            val params = HashMap<Any?, Any?>()
            params[Enums.device_token.toString()] = sharedPreference.deviceToken
            viewModel.getCartItem(sharedPreference.accessToken,sharedPreference.language, params)
        }
    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }


        binding.tvChangeAddress.setOnClickListener {
            //     moveActivity(AddressListActivity::class.java)
            startActivity(
                Intent(this, AddressListActivity::class.java)
                    .putExtra("order", "order")
            )
        }
        binding.includedrrr.btnAction.setOnClickListener {
            if (data.isEmpty() && data == "null")
                return@setOnClickListener
            val params = Gson().fromJson(data, PlaceOrderModel::class.java)
            buttonClickAble = true
            if (redirected_from == Enums.buy_now.toString()) {
                viewModel.placeOrderBuyNow(sharedPreference.accessToken,sharedPreference.language, params)
            } else {
                viewModel.placeOrder(sharedPreference.accessToken,sharedPreference.language, params)
            }
        }
    }

    override fun observer() {
        viewModel.progress.observe(this) {
            if (buttonClickAble) {
                CommonUtils.commonActionButton(binding.includedrrr, it)
                return@observe
            }
            if (it) binding.progressBar1233.visibility = View.VISIBLE
            else binding.progressBar1233.visibility = View.INVISIBLE
        }
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(this, it)
        }

        viewModel.cartResponse.observe(this) {
            it.response?.cartData?.let {
                cartAdapter.clearData()
                cartAdapter.setData(it)
                binding.rvCart22.adapter = cartAdapter
            }

            it.response?.primaryAddress?.let { address ->
                val completeAddress =
                    "${address.address},${address.locality}, ${address.city},${address.state}"
                binding.tvName.text = address.name ?: ""
                binding.tvMobile.text = address.mobile_number ?: ""
                binding.tvAddress.text = completeAddress
            }
            it.response?.paymentDetails?.let {

            }
        }

        viewModel.buyNowResponse.observe(this) {
            it.response?.cartData?.let {
                cartAdapter.clearData()
                cartAdapter.setData(it)
                binding.rvCart22.adapter = cartAdapter

            }
            it.response?.primaryAddress?.let { address ->
                val completeAddress =
                    "${address.address},${address.locality}, ${address.city},${address.state}"
                binding.tvName.text = address.name ?: ""
                binding.tvMobile.text = address.mobile_number ?: ""
                binding.tvAddress.text = completeAddress
            }
            it.response?.paymentDetails?.let {
            } }
        viewModel.placeOrderBuyNowRes.observe(this) {
            buttonClickAble = false
           // showToastMessage(it.message ?: "")
            it.response?.let {
                startActivity(
                    Intent(this, PaymentActivity::class.java)
                        .putExtra(Enums.place_order.toString(), data)
                        .putExtra("orderid", it._id.toString())
                        .putExtra("date", it.expected_delivery_date.toString())
                        .putExtra("amount", it.total_amount.toString())
                        .putExtra("paymentOrderID",it.order_id.toString())
                        .putExtra(Enums.redirected_from.toString(), redirected_from)
                )
            }
        }
        viewModel.placeOrderRes.observe(this) {
            buttonClickAble = false
            //showToastMessage(it.message ?: "")
            it.response?.let {
                startActivity(
                    Intent(this, PaymentActivity::class.java)
                        .putExtra(Enums.place_order.toString(), data)
                        .putExtra("orderid", it._id.toString())
                        .putExtra("date", it.expected_delivery_date.toString())
                        .putExtra("amount", it.total_amount.toString())
                        .putExtra("paymentOrderID",it.order_id.toString())
                )
            }
        }
    }
}