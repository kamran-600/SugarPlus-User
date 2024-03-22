package com.sugerplus.ui.order

import android.app.AlertDialog
import android.app.Dialog
import android.content.Intent
import android.os.Build
import android.view.LayoutInflater
import android.view.View
import android.view.Window
import androidx.annotation.RequiresApi
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import androidx.core.view.isVisible
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.adapter.OrderItemAdapter
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityItemOrderDetailsBinding
import com.sugerplus.databinding.FragmentTrackOrderBinding
import com.sugerplus.response.OrderHistoryData
import com.sugerplus.ui.product.ProductDetailsActivity
import com.sugerplus.ui.product.TrackOrderFragment
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.Status
import com.sugerplus.util.roundOffDecimalWithTwo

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
        if (sharedPreference.language=="ar"){
            binding.tvBack.setCompoundDrawablesWithIntrinsicBounds(null,null,resources.getDrawable(R.drawable.pink_arrow),null)
        }
        CommonUtils.changeStatusBar(this@ItemOrderDetailsActivity)
        val redierected_from = intent.getStringExtra(Enums.redirected_from.toString()).toString()
        val data = intent.getStringExtra(Enums.data.toString()).toString()

        if (redierected_from == Enums.past.toString()) {
            binding.orderTxt.text = getString(R.string.past_order)
        } else {
            binding.orderTxt.text = getString(R.string.on_going_order)
        }
        if (data != "null") {
            val orderHistoryData = Gson().fromJson(data, OrderHistoryData::class.java)
            if (!orderHistoryData.shipping_company_data?.service_name.isNullOrEmpty()) {
                binding.tvShippingCom.visibility = View.VISIBLE
                binding.tvShippingCom.text = orderHistoryData.shipping_company_data?.vendor_name
            }
            binding.tvShippingAmt.text="+SAR "+orderHistoryData?.shipping_price.toString()
            orderId = orderHistoryData._id ?: ""
            binding.orderId.text = orderHistoryData.order_id.toString()
            binding.totalAmount.text = "SAR ${orderHistoryData.total_amount?.roundOffDecimalWithTwo()}"

            binding.tvItemTotalNum.text = "SAR ${orderHistoryData.total_mrp?.roundOffDecimalWithTwo()}"
            binding.tvDiscountAmt.text =
                "-SAR ${orderHistoryData.discount_on_mrp?.roundOffDecimalWithTwo()}"
            binding.paymentMethod.text = orderHistoryData.payment_method ?: "Credit Card"
            if (orderHistoryData.order_details?.get(0)?.selling_price != null) {
                binding.tvSubTotalAmt.text =
                    "SAR ${orderHistoryData.order_details?.get(0)?.selling_price}"
            }
            binding.tvRewardAmt.text =
                "-SAR ${orderHistoryData.coupon_discount?.roundOffDecimalWithTwo()}"
            binding.tvDutiesTaxesAmt.text = "+SAR ${orderHistoryData.tax}"
            //binding.tvShippingAmt.text = "$0"

            orderHistoryData.order_details?.let {
                val adapter = OrderItemAdapter(
                    this,
                    it,
                    this,
                    orderHistoryData.expected_delivery_date ?: 0L,
                    orderHistoryData.status ?: -1
                )
                binding.itemDetailRecyclerView.adapter = adapter
                adapter.notifyItemRangeChanged(0, it.size)
            }
            orderHistoryData.wish_quote?.let {
                binding.wishQuoteLayout.isVisible = it.from.isNotEmpty()
                binding.from.text = it.from
                binding.to.text = it.to
                binding.message.text = it.message
            } ?: kotlin.run {
                binding.wishQuoteLayout.visibility = View.GONE
            }
            val typeface = ResourcesCompat.getFont(this, R.font.raleway_semibold)
            binding.apply {
                when (orderHistoryData.status) {
                    Status.PACKED_ORDER.value -> {
                        viewPicked.background = ContextCompat.getDrawable(
                            this@ItemOrderDetailsActivity,
                            R.drawable.bg_circle_green
                        )
                        binding.llCancelButton.visibility = View.VISIBLE
                        //  binding.downloadCancel.visibility = View.VISIBLE
                        binding.downloadBtn.visibility = View.GONE
                        PackedTxt.typeface = typeface
                    }

                    Status.SHIPPED.value -> {
                        viewPicked.background = ContextCompat.getDrawable(
                            this@ItemOrderDetailsActivity,
                            R.drawable.bg_circle_green
                        )
                        viewPickedOnGoing.setBackgroundColor(getColor(R.color.darkGreen))
                        viewShipped.background = ContextCompat.getDrawable(
                            this@ItemOrderDetailsActivity,
                            R.drawable.bg_circle_green
                        )
                        binding.llCancelButton.visibility = View.VISIBLE
                        // binding.downloadCancel.visibility = View.VISIBLE
                        binding.downloadBtn.visibility = View.GONE
                        PackedTxt.typeface = typeface
                        ShippedTxt.typeface = typeface
                    }

                    Status.DELIVERED.value -> {
                        viewPicked.background = ContextCompat.getDrawable(
                            this@ItemOrderDetailsActivity,
                            R.drawable.bg_circle_green
                        )
                        viewPickedOnGoing.setBackgroundColor(getColor(R.color.darkGreen))
                        viewShipped.background = ContextCompat.getDrawable(
                            this@ItemOrderDetailsActivity,
                            R.drawable.bg_circle_green
                        )
                        viewShippedOngoing.setBackgroundColor(getColor(R.color.darkGreen))
                        viewDelivered.background = ContextCompat.getDrawable(
                            this@ItemOrderDetailsActivity,
                            R.drawable.bg_circle_green
                        )
                        binding.llCancelButton.visibility = View.GONE
                        // binding.downloadCancel.visibility = View.GONE
                        binding.downloadBtn.visibility = View.GONE
                        PackedTxt.typeface = typeface
                        ShippedTxt.typeface = typeface
                        DeliveredTxt.typeface = typeface
                    }

                    Status.CANCELLED.value -> {
                        statusLayout.visibility = View.INVISIBLE
                        tvStatus.visibility = View.VISIBLE
                        tvStatus.text = getString(R.string.order_cancelled)
                        tvStatus.setTextColor(getColor(R.color.red))
                        binding.llCancelButton.visibility = View.GONE
                        //     binding.downloadCancel.visibility = View.GONE
                        binding.downloadBtn.visibility = View.GONE
                    }

                    Status.REJECTED_ADMIN.value -> {
                        statusLayout.visibility = View.INVISIBLE
                        tvStatus.visibility = View.VISIBLE
                        tvStatus.text = getString(R.string.order_rejected)
                        tvStatus.setTextColor(getColor(R.color.red))
                        binding.llCancelButton.visibility = View.GONE
                        //   binding.downloadCancel.visibility = View.GONE
                        binding.downloadBtn.visibility = View.GONE
                    }

                    Status.ORDER_FAILED.value -> {
                        statusLayout.visibility = View.INVISIBLE
                        tvStatus.visibility = View.VISIBLE
                        tvStatus.text = getString(R.string.order_failed)
                        tvStatus.setTextColor(getColor(R.color.red))
                        // binding.downloadCancel.visibility = View.GONE
                        binding.llCancelButton.visibility = View.GONE
                        binding.downloadBtn.visibility = View.GONE
                    }

                    else -> {
                        binding.llCancelButton.visibility = View.VISIBLE
                        //    binding.downloadCancel.visibility = View.VISIBLE
                        binding.downloadBtn.visibility = View.GONE
                    }

                }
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
        binding.btTrackOrder.setOnClickListener {
            trackOrder()
        }
    }

    override fun observer() {

    }

    override fun rateOrderClick(id: String, position: Int) {
        dialog = ReteOrderDialog.newInstance(id)
        dialog.setId(id)
        CommonUtils.removeFragment(supportFragmentManager, TAG)
        dialog.show(supportFragmentManager, TAG)

    }

    override fun clickImage(id: String) {
        startActivity(
            Intent(this, ProductDetailsActivity::class.java)
                .putExtra(Enums.id.toString(), id)
        )
    }
    private fun trackOrder(){
        val orderBinding =FragmentTrackOrderBinding.inflate(layoutInflater)
        val dialog = BottomSheetDialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(orderBinding.root)
        orderBinding.tvBackTrack.setOnClickListener {
            dialog.dismiss()
        }
        dialog.show()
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