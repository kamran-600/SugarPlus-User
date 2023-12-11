package com.sugerplus.ui.order

import android.app.AlertDialog
import android.content.Intent
import android.os.Build
import android.os.Handler
import android.view.LayoutInflater
import android.view.WindowInsetsController
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.appcompat.widget.AppCompatButton
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.adapter.CardAdapter
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityPaymentBinding
import com.sugerplus.model.PlaceOrderModel
import com.sugerplus.request.RequestPayment
import com.sugerplus.response.PlaceOrderRes
import com.sugerplus.response.ResponsePayment
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.util.Enums
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel
import org.w3c.dom.Text
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PaymentActivity : BaseActivity<ActivityPaymentBinding>() {
    lateinit var model: M2ViewModel
    override fun getViewBinding(): ActivityPaymentBinding {
        return ActivityPaymentBinding.inflate(layoutInflater)
    }

    @RequiresApi(Build.VERSION_CODES.R)
    override fun initViews() {
        window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
        )
        model = ViewModelProvider(this)[M2ViewModel::class.java]
        binding.included55.btnAction.text = getString(R.string.pay_now)
        binding.rvCard.adapter = CardAdapter(this, arrayListOf("Rama", "Syam"))


        binding.included55.btnAction.setOnClickListener {
            val data = intent.getStringExtra(Enums.place_order.toString()).toString()
            val place = Gson().fromJson(data, PlaceOrderModel::class.java)
            val params = HashMap<Any?, Any?>()
            /* params[Enums.category.toString()] = arrayListOf<String>("6553af52f398e936da22594a")
             params[Enums.sub_category.toString()] = arrayListOf<String>("655605e534960ec38ae00f5d")*/


            val req =
                RequestPayment("card", "1", intent.getStringExtra("orderid").toString(), "dfghjk","1")
            model.confirmOrder(SharedPreferenceUtil.getInstance(this).accessToken, req)

        }

        val data = intent.getStringExtra(Enums.place_order.toString()).toString()
        if (data.isNotEmpty() && data != "null") {
            val place = Gson().fromJson(data, PlaceOrderModel::class.java)
            binding.totalMrp.text = "$${place.total_mrp}"
            binding.tvDiscount.text = "-$${place.discount_on_mrp}"
            binding.tvCouponDiscount1.text = "-$${place.coupon_discount}"
            binding.tvSelingPrice.text = "$${place.total_amount}"
            binding.totalFinally.text = "$${place.total_amount}"
        }

    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }
    }

    override fun observer() {
        model.confirmOrderRes.observe(this) {
            it.response?.let { it1 -> showDialog(it1) }
        }

    }


    private fun showDialog(data: ResponsePayment.Response) {
        val dialog = AlertDialog.Builder(this).create()
        val v = LayoutInflater.from(this).inflate(R.layout.payment_success, null)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.apply {
            dialog.setView(v)
            setCancelable(false)
            val order = v.findViewById<TextView>(R.id.tvOrderId)
            val date = v.findViewById<TextView>(R.id.tvdeliveryDate)
            val tvamount = v.findViewById<TextView>(R.id.tvAmount)
            val btn = v.findViewById<TextView>(R.id.aa)
            order.text = "# ${data.order_id}"
            getdata(order, tvamount, date)
            btn.setOnClickListener {
                dialog.dismiss()
                startActivity(Intent(this@PaymentActivity, HomeActivity::class.java))
                finishAffinity()
            }
        }.show()

    }

    fun getdata(order: TextView, tvamount: TextView, date: TextView) {

        tvamount.text = "$ ${intent.getStringExtra("amount")}"

        date.text =
            convertTimestampToFormattedDate(intent.getStringExtra("date").toString().toLong())
    }

    fun convertTimestampToFormattedDate(timestamp: Long): String {
        val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        val date = Date(timestamp)
        return dateFormat.format(date)
    }
}