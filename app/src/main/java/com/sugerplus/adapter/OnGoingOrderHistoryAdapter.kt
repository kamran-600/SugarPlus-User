package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.R
import com.sugerplus.databinding.OnGoingOrderItemLayoutBinding
import com.sugerplus.response.OrderHistoryData
import com.sugerplus.util.Status
import com.sugerplus.util.formatDate
import com.sugerplus.util.roundOffDecimalWithTwo
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale


class OnGoingOrderHistoryAdapter(val context: Context, val list: List<OrderHistoryData>) :
    RecyclerView.Adapter<OnGoingOrderHistoryAdapter.MyViewHolder>() {
    //val list = ArrayList<OrderHistoryData>()
    lateinit var orderHistoryListener: OrderHistoryListener

    inner class MyViewHolder(val binding: OnGoingOrderItemLayoutBinding) :
        RecyclerView.ViewHolder(binding.root)

    /*  fun setData(litt: List<OrderHistoryData>) {
          list.clear()
          list.addAll(litt)
          notifyItemChanged(0, list.size)

      }*/

    fun setListener(liite: OrderHistoryListener) {
        orderHistoryListener = liite
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OnGoingOrderHistoryAdapter.MyViewHolder {
        return MyViewHolder(
            OnGoingOrderItemLayoutBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: OnGoingOrderHistoryAdapter.MyViewHolder, position: Int) {
        val formatter: DateFormat = SimpleDateFormat("dd | MMM | yyyy")
        val calendar: Calendar = Calendar.getInstance()
        holder.binding.apply {
            val history = list[position]

            orderIdTxtNumber.text = "${history.order_id}"
            calendar.setTimeInMillis(list[position].expected_delivery_date ?: 0)
           // deliveryDateNumber.text = "${formatter.format(calendar.getTime())}"
            deliveryDateNumber.text="${formatDate(list[position].createdAt)}"
            paymentMethodNumber.text = history.payment_method ?: "Credit Card"
           // amountNumber.text = "SAR ${history.total_amount?.roundOffDecimalWithTwo() ?: 0}"
            amountNumber.text = "${context.resources.getString(R.string.sarr)+" "}${history.total_amount?.roundOffDecimalWithTwo() ?: 0}"
            mainLayout1222.setOnClickListener {
                orderHistoryListener.onDetails(list[position])
            }
            cancelBtn.setOnClickListener {
                orderHistoryListener.onCancelClick(list[position]._id ?: "")
            }
            trackBtn.setOnClickListener {
                orderHistoryListener.trackOrder(list[position]._id ?: "")
            }
            val typeface = ResourcesCompat.getFont(context, R.font.raleway_semibold)
            when (history.status){
                7,8,9->{
                    trackBtn.visibility=View.VISIBLE
                    cancelBtn.visibility=View.GONE
                }
            }
            when (history.status) {
                Status.PACKED_ORDER.ordinal -> {
                    viewPicked.background =
                        ContextCompat.getDrawable(context, R.drawable.bg_circle_green)
                    PackedTxt.setTypeface(typeface)
                }

                Status.SHIPPED.ordinal -> {
                    viewPicked.background =
                        ContextCompat.getDrawable(context, R.drawable.bg_circle_green)
                    viewPickedOnGoing.setBackgroundColor(context.getColor(R.color.darkGreen))
                    viewShipped.background =
                        ContextCompat.getDrawable(context, R.drawable.bg_circle_green)
                    PackedTxt.setTypeface(typeface)
                    ShippedTxt.setTypeface(typeface)
                }
                Status.ReadyForShipment.ordinal->{
                    viewPicked.background =
                        ContextCompat.getDrawable(context, R.drawable.bg_circle_green)
                    viewPickedOnGoing.setBackgroundColor(context.getColor(R.color.darkGreen))
                    viewShipped.background =
                        ContextCompat.getDrawable(context, R.drawable.bg_circle_green)
                    PackedTxt.setTypeface(typeface)
                    ShippedTxt.setTypeface(typeface)
                }

                Status.DELIVERED.ordinal -> {
                    viewDelivered.background =
                        ContextCompat.getDrawable(context, R.drawable.bg_circle_green)
                    viewShippedOngoing.setBackgroundColor(context.getColor(R.color.darkGreen))
                    cancelBtn.visibility = View.GONE
                    PackedTxt.setTypeface(typeface)
                    ShippedTxt.setTypeface(typeface)
                    DeliveredTxt.setTypeface(typeface)
                }

            }
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    interface OrderHistoryListener {
        fun onCancelClick(orderId: String)
        fun onDetails(data: OrderHistoryData)
        fun onDownLoad()
        fun trackOrder(orderId: String)
    }

}