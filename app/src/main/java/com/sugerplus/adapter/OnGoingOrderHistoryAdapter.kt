package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.databinding.OnGoingOrderItemLayoutBinding
import com.sugerplus.response.OrderHistoryData
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Calendar

class OnGoingOrderHistoryAdapter(val context: Context) :
    RecyclerView.Adapter<OnGoingOrderHistoryAdapter.MyViewHolder>() {
    val list = ArrayList<OrderHistoryData>()
    lateinit var orderHistoryListener: OrderHistoryListener

    inner class MyViewHolder(val binding: OnGoingOrderItemLayoutBinding) :
        RecyclerView.ViewHolder(binding.root)

    fun setData(litt: List<OrderHistoryData>) {
        list.clear()
        list.addAll(litt)
        notifyItemChanged(0, list.size)

    }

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
        val formatter: DateFormat = SimpleDateFormat("dd/MMM/yyyy")
        val calendar: Calendar = Calendar.getInstance()
        holder.binding.apply {
            val history = list[position]
            orderIdTxtNumber.text = "${history.order_id}"
            calendar.setTimeInMillis(list[position].expected_delivery_date ?: 0)
            deliveryDateNumber.text = "${formatter.format(calendar.getTime())}"
            paymentMethodNumber.text = history.payment_method ?: "Credit Card"
            amountNumber.text = "$${history.total_amount ?: 0}"
            mainLayout1222.setOnClickListener {
                orderHistoryListener.onDetails(list[position])
            }
            cancelBtn.setOnClickListener {
                orderHistoryListener.onCancelClick(list[position]._id ?: "")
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
    }

}